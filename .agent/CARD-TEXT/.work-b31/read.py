import json, os, sys, base64, io, urllib.request, urllib.error
from PIL import Image

BASE = "http://localhost:20128/v1"
KEY = os.environ["OMNIROUTE_API_KEY"]
WORK = os.path.dirname(os.path.abspath(__file__))
IMG = r"C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images"

PROMPT = """You are transcribing a physical trading card. Read ONLY what is printed on the card image. Do not guess and do not infer from any other card. If a region is not legible, write ILLEGIBLE for that region.

Report, in this exact structure:

TITLE: <printed title, exactly as printed>
TYPE LINE: <the small type line printed under the art, e.g. AFTERMATH, or ILLEGIBLE>
PRINTED NUMBERS: <every digit printed anywhere on the card: cost, influence, ability ratings, thresholds in the rules text; list them with what they attach to; write NONE if there are no numbers>
PRINTED TRAITS: <every word printed as a trait or qualifier (e.g. Limited, Unique, Multiple, Species Ambassador, Homeworld, Kha'Ri, Ranger, ISA, Psi Corps); write NONE if none>
RULES TEXT: <the rules text box, transcribed verbatim, line by line, exactly as printed, including any parenthetical and any bracketed condition>
FLAVOUR TEXT: <the smaller flavour block, transcribed verbatim, line by line>
QUALIFIERS: <any other printed qualifier such as "Centauri only." or "Multiple."; write NONE if none>
ILLEGIBLE REGIONS: <region name and what was unreadable; write NONE if everything was legible>

Do not describe the artwork. Do not summarise. Transcribe."""

def png_datauri(path, maxw=1600):
    im = Image.open(path).convert("RGB")
    if im.width < maxw:
        f = maxw / im.width
        im = im.resize((int(im.width*f), int(im.height*f)), Image.LANCZOS)
    buf = io.BytesIO(); im.save(buf, "PNG")
    return "data:image/png;base64," + base64.b64encode(buf.getvalue()).decode()

def ask(model, prompt, path, timeout=300):
    body = json.dumps({"model": model, "messages": [{"role": "user", "content": [
        {"type": "text", "text": prompt},
        {"type": "image_url", "image_url": {"url": png_datauri(path)}}]}],
        "max_tokens": 2500}).encode()
    req = urllib.request.Request(BASE + "/chat/completions", data=body,
        headers={"Content-Type": "application/json", "Authorization": "Bearer " + KEY})
    try:
        with urllib.request.urlopen(req, timeout=timeout) as r:
            return json.load(r)["choices"][0]["message"]["content"]
    except urllib.error.HTTPError as e:
        return "HTTPERROR %s %s" % (e.code, e.read()[:500].decode("utf-8", "replace"))
    except Exception as e:
        return "ERR %r" % (e,)

if __name__ == "__main__":
    model = sys.argv[1]; cardfile = sys.argv[2]
    path = os.path.join(IMG, cardfile)
    out = ask(model, PROMPT, path)
    print(out)
    tag = model.replace("/", "_")
    with open(os.path.join(WORK, cardfile.replace(".jpg.gif", "") + "." + tag + ".txt"), "w", encoding="utf-8") as f:
        f.write(out)
