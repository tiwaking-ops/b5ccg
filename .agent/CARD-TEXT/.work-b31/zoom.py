import json, os, sys, base64, io, urllib.request, urllib.error
from PIL import Image
BASE="http://localhost:20128/v1"; KEY=os.environ["OMNIROUTE_API_KEY"]
IMG=r"C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images"
def datauri(path, box=None, maxw=1600):
    im=Image.open(path).convert("RGB")
    if box: im=im.crop(box)
    if im.width<maxw:
        f=maxw/im.width; im=im.resize((int(im.width*f),int(im.height*f)),Image.LANCZOS)
    buf=io.BytesIO(); im.save(buf,"PNG")
    return "data:image/png;base64,"+base64.b64encode(buf.getvalue()).decode()
def ask(model,prompt,path,box=None):
    body=json.dumps({"model":model,"messages":[{"role":"user","content":[
        {"type":"text","text":prompt},{"type":"image_url","image_url":{"url":datauri(path,box)}}]}],"max_tokens":2000}).encode()
    req=urllib.request.Request(BASE+"/chat/completions",data=body,headers={"Content-Type":"application/json","Authorization":"Bearer "+KEY})
    try:
        with urllib.request.urlopen(req,timeout=300) as r: return json.load(r)["choices"][0]["message"]["content"]
    except urllib.error.HTTPError as e: return "HTTPERROR %s %s"%(e.code,e.read()[:400].decode("utf-8","replace"))
    except Exception as e: return "ERR %r"%(e,)
if __name__=="__main__":
    model=sys.argv[1]; f=sys.argv[2]; box=None
    if len(sys.argv)>3: box=tuple(int(x) for x in sys.argv[3].split(","))
    p=os.path.join(IMG,f)
    print(ask(model,sys.argv[4] if len(sys.argv)>4 else "Transcribe all text on this card image verbatim, region by region.",p,box))
