#!/usr/bin/env node
import { LlamaParseReader } from "llama-cloud-services";
import { getImages } from "llama-cloud-services";
import { ImageNode } from "llama-cloud-services";
import { createMessageContent } from "llama-cloud-services";

const reader = new LlamaParseReader({ resultType: "markdown" });
const jsonObjs = await reader.loadJson("b5-start1.jpg");
const imagePaths = await getImages(jsonObjs, "images");
const imageNodes = imagePaths.map((p: string) => new ImageNode({ imagePath: p }));
const content = await createMessageContent(imageNodes);
console.log(JSON.stringify(content, null, 2));
