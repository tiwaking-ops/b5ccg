#!/usr/bin/env node
// Infisical secrets bootstrap for the b5ccg Node tooling layer (card scans,
// llama-cloud helpers). Authenticates as an Infisical machine identity, then
// loads every secret in the configured project/environment into process.env
// at startup, so tooling reads API keys and DB credentials from Infisical
// instead of committed .env files or credential files on disk.
//
// Required environment (see .env.example):
//   INFISICAL_CLIENT_ID      machine identity client id
//   INFISICAL_CLIENT_SECRET  machine identity client secret
//   INFISICAL_PROJECT_ID     project the identity may read
// Optional:
//   INFISICAL_ENVIRONMENT    defaults to "dev"
//   INFISICAL_SECRET_PATH    defaults to "/"
//   INFISICAL_SITE_URL       defaults to "https://app.infisical.com"
//
// Secret values are never logged. Run directly to load the config once:
//   node infisical-config.mjs

import { pathToFileURL } from "node:url";
import { InfisicalSDK } from "@infisical/sdk";

const DEFAULTS = {
  environment: "dev",
  secretPath: "/",
  siteUrl: "https://app.infisical.com",
};

const REQUIRED = ["INFISICAL_CLIENT_ID", "INFISICAL_CLIENT_SECRET", "INFISICAL_PROJECT_ID"];

export class InfisicalConfigError extends Error {
  constructor(message, options) {
    super(message, options);
    this.name = "InfisicalConfigError";
  }
}

function readSettings(env) {
  const missing = REQUIRED.filter((name) => !env[name]);
  if (missing.length > 0) {
    throw new InfisicalConfigError(
      `missing required environment: ${missing.join(", ")} (declare it in .env, never in the repo)`,
    );
  }
  return {
    clientId: env.INFISICAL_CLIENT_ID,
    clientSecret: env.INFISICAL_CLIENT_SECRET,
    projectId: env.INFISICAL_PROJECT_ID,
    environment: env.INFISICAL_ENVIRONMENT || DEFAULTS.environment,
    secretPath: env.INFISICAL_SECRET_PATH || DEFAULTS.secretPath,
    siteUrl: env.INFISICAL_SITE_URL || DEFAULTS.siteUrl,
  };
}

/**
 * Authenticate with the machine identity, fetch the project's secrets and
 * export them into process.env. Returns the loaded values and their names.
 */
export async function loadInfisicalConfig({ env = process.env } = {}) {
  const settings = readSettings(env);
  const client = new InfisicalSDK({ siteUrl: settings.siteUrl });

  try {
    await client.auth().universalAuth.login({
      clientId: settings.clientId,
      clientSecret: settings.clientSecret,
    });
  } catch (cause) {
    throw new InfisicalConfigError(
      `Infisical authentication failed for identity ${settings.clientId}: ${cause.message}`,
      { cause },
    );
  }

  let secrets;
  try {
    ({ secrets } = await client.secrets().listSecrets({
      projectId: settings.projectId,
      environment: settings.environment,
      secretPath: settings.secretPath,
    }));
  } catch (cause) {
    throw new InfisicalConfigError(
      `Infisical secret fetch failed for project ${settings.projectId} (${settings.environment}${settings.secretPath}): ${cause.message}`,
      { cause },
    );
  }

  const values = {};
  for (const secret of secrets) {
    values[secret.secretKey] = secret.secretValue;
    env[secret.secretKey] = secret.secretValue;
  }

  return Object.freeze({
    environment: settings.environment,
    secretPath: settings.secretPath,
    projectId: settings.projectId,
    keys: Object.keys(values).sort(),
    secrets: Object.freeze(values),
  });
}

const isEntryPoint =
  process.argv[1] !== undefined &&
  import.meta.url === pathToFileURL(process.argv[1]).href;

if (isEntryPoint) {
  try {
    const config = await loadInfisicalConfig();
    console.log(
      `Infisical answered: loaded ${config.keys.length} secret(s) from project ${config.projectId} (${config.environment}${config.secretPath}).`,
    );
    for (const key of config.keys) console.log(`  - ${key}`);
  } catch (err) {
    console.error(`infisical-config: ${err.message}`);
    process.exitCode = 1;
  }
}
