#!/usr/bin/env python3
"""Generate docs/class-mapping.md from the pipeline outputs plus a curated, evidence-backed role table.
Run from the project root: python3 -I tools/docs/gen-class-mapping.py
"""
import collections
import csv
import os

R = "analysis/normalize-report"

# original name -> (suggested name, confidence, evidence). Only roles backed by strings/API/structure are listed.
ROLES = {
    "vn/lapro/GameMidlet": ("GameMidlet", "Verified", "extends MIDlet; manifest MIDlet-1 entry point; reads /provider.txt, /agent.txt; server list URLs"),
    "vs": ("BaseCanvas", "Verified", "extends javax.microedition.lcdui.Canvas; superclass of vo"),
    "vo": ("GameCanvas", "Verified", "extends vs, implements Runnable + CommandListener; main loop (repaint/serviceRepaints/wait), socket:// URL, /main.av"),
    "t6": ("JSONObject", "Verified", "strings \"JSONObject[...] is not a number\", \"Null key.\"; Hashtable-backed key/value API"),
    "qk": ("JSONArray", "Verified", "strings \"A JSONArray text must start with '['\", \"JSONArray[...] not found.\""),
    "lb": ("JSONTokener", "Verified", "strings \"Missing value.\", \" at character \", \"Unclosed comment.\""),
    "kd": ("JSONException", "Verified", "extends Exception; thrown by t6/qk/lb with JSON error messages"),
    "ml": ("JSONString", "Probable", "interface with one String-returning method used by t6 when serialising values"),
    "sh": ("JSONObject.Null", "Probable", "only string \"null\"; used as JSON null sentinel by t6"),
    "e5": ("AESEngine", "Verified", "strings \"AES engine not initialised\", \"Key length not 128/192/256 bits.\" (BouncyCastle-style)"),
    "sz": ("GeneralDigest", "Probable", "abstract update/finish/reset message-digest skeleton, superclass of sp"),
    "sp": ("MD5Digest", "Verified", "MD5 initial chaining values 0x67452301.. and round constant 0xd76aa478"),
    "ka": ("HttpJsonTask", "Verified", "Runnable; HttpConnection POST, \"application/json; charset=utf-8\", \"HTTP Error: \""),
    "to": ("ModConfigLoader", "Verified", "fetches getDefaultData from http://upxu.net via ka; reads headNoti/updateNoti/listNPC...; on failure \"auto không thể dùng được\""),
    "ew": ("SmsSender", "Verified", "Runnable; javax.wireless.messaging MessageConnection + TextMessage"),
    "kj": ("SoundPlayer", "Verified", "MMAPI Manager/Player, \"audio/midi\", VolumeControl"),
    "qm": ("RmsStore", "Verified", "RecordStore open/get/set/add/close helpers"),
    "k9": ("AvatarDataStore", "Probable", "RMS + strings avatarPart/avatarImgData/avatarMapItemType/readMapItem"),
    "tn": ("Util", "Probable", "getResourceAsStream wrapper J(String), Random, integer trig tables used for drawing"),
    "cs": ("ResourcePack", "Probable", "opens a resource as DataInputStream (e.g. new cs(\"/a.clazz\") in m9); builds \"<name>.png\" paths"),
    "hj": ("Message", "Verified", "command byte + ByteArray/Data input-output streams; passed to every network handler"),
    "v0": ("ISession", "Probable", "interface C(hj): send a message; implemented by w9"),
    "tt": ("IMessageHandler", "Probable", "interface C(hj): handle an incoming message"),
    "w9": ("Session", "Verified", "implements v0; writes cmd byte + short length + payload on the socket DataOutputStream"),
    "qf": ("ConnectThread", "Verified", "Runnable; Connector.open(socket), opens data streams, starts reader/sender threads"),
    "w5": ("MessageReader", "Verified", "Runnable; reads cmd byte, unsigned short length, payload from the socket"),
    "u0": ("ConnectionWatchdog", "Probable", "Runnable; sleeps then closes the SocketConnection"),
    "el": ("Service", "Probable", "base of request senders; string \"sendcmd=\""),
    "sa": ("GlobalService", "Probable", "extends el; logs doCommunicate/requestShop/doUpgradeInventory/setProviderAndClientType"),
    "sr": ("ParkService", "Probable", "extends el; logs doJoinPark/doGiftGiving/bossId"),
    "s9": ("MessageHandler", "Probable", "extends el; huge q(hj) reading server messages (friendlist, money, fishing...)"),
    "hm": ("IAction", "Verified", "interface with one void method; 209 implementers (flattened anonymous/inner classes used as callbacks)"),
    "li": ("Command", "Probable", "constructor (String caption, hm action); 45 subclasses; used to build menus"),
    "_9": ("Screen", "Probable", "root of the screen hierarchy (_j, _u, d1 and their subclasses)"),
    "_j": ("AbstractScreen", "Probable", "abstract, extends _9; also holds the ZKM flow-obfuscation flag h (R()/c()/B(), proven constant and folded)"),
    "_u": ("MiniGameScreen", "Unknown", "abstract, extends _j; loads /on/owner.on, /on/ready.on (table/lobby UI) - role not confirmed"),
    "_t": ("LoginScreen", "Probable", "extends _j; strings \"Username: \", account-link messages"),
    "_0": ("LoadingScreen", "Probable", "extends _j; \"Đang chờ lấy dữ liệu hệ thống\", /lg.png"),
    "mb": ("Actor", "Unknown", "abstract base of m8/mf (drawable entities with position) - name is a guess"),
    "m6": ("MyAvatar", "Probable", "extends m8; money fields (\"xu\", \"luong\", updateMoney); GameMidlet.a_m6 is the local player"),
    "cx": ("Texts", "Probable", "~290 static String fields holding UI captions (Vietnamese)"),
    "mp": ("MacroSettings", "Probable", "LAPRO mod: hot-key / macro / speed settings texts"),
    "d5": ("TaiXiuAutoConfig", "Verified", "LAPRO mod: Tài/Xỉu betting strategies (Gấp thếp x2, Fibonacci, D'Alembert, Paroli, Labouchere, Oscar's Grind)"),
    "ks": ("TaiXiuAuto", "Verified", "LAPRO mod: parses \"Thắng cuộc:\", \"Tổng:\", \"Đang mở cược\" chat lines and places bets"),
    "tb": ("AccountManagerForm", "Probable", "Form/List/TextField UI with \"Thêm tài khoản\", \"Xóa tài khoản\" (saved accounts)"),
}


def main():
    inv = {r["class"]: r for r in csv.DictReader(open(f"{R}/inventory.tsv"), delimiter="\t")}
    newname = {}
    for row in csv.reader(open(f"{R}/mapping.tsv"), delimiter="\t"):
        if row and row[0] == "class":
            newname[row[1]] = row[4]
    sel = {}
    for row in csv.reader(open("analysis/decompiler-comparison/selection.tsv"), delimiter="\t"):
        if row[0].endswith(".java"):
            sel[row[0][len("vn/lapro/"):-5]] = row[1]
    splices = collections.defaultdict(list)
    if os.path.exists("analysis/decompiler-comparison/splices.tsv"):
        for row in csv.reader(open("analysis/decompiler-comparison/splices.tsv"), delimiter="\t"):
            if len(row) >= 3:
                splices[row[0][len("vn/lapro/"):-5]].append(f"{row[1]}<-{row[2]}")
    patched = set()
    for line in open("tools/manual-fixes/manual-fixes.patch", encoding="utf-8"):
        if line.startswith("+++ final/vn/lapro/"):
            patched.add(line.split("/")[-1].split(".java")[0].split("\t")[0])
    impl = collections.Counter()
    for r in inv.values():
        for i in filter(None, r["interfaces"].split(",")):
            impl[i] += 1

    out = []
    w = out.append
    w("# Class mapping\n")
    w("Generated by `tools/docs/gen-class-mapping.py`. Every original class keeps its obfuscated simple name; the only")
    w("mechanical change is the package (`(default)` -> `vn.lapro`). *Suggested name* is a documentation aid, **not** applied")
    w("to the code. Confidence: **Verified** = direct evidence (decrypted strings, API calls, constants); **Probable** =")
    w("strong indirect evidence; **Unknown** = no reliable evidence. Member renames (overload resolution) are in")
    w("`analysis/normalize-report/mapping.tsv`.\n")
    w("## Key classes\n")
    w("| Original | Reconstructed (FQN) | Suggested name | Confidence | Evidence |")
    w("|---|---|---|---|---|")
    for k, (name, conf, ev) in sorted(ROLES.items(), key=lambda kv: ({"Verified": 0, "Probable": 1, "Unknown": 2}[kv[1][1]], kv[0])):
        w(f"| `{k.split('/')[-1]}` | `{newname.get(k, k).replace('/', '.')}` | {name} | {conf} | {ev} |")
    w("\n## All classes\n")
    w("Source: decompiler chosen for the file, then members replaced by method-level splicing (`member<-tool`).")
    w("`patched` = touched by a documented manual fix (see docs/decompilation-report.md §4).\n")
    w("| Original | Kind | Super | Interfaces | Bytes | Role | Source | Status |")
    w("|---|---|---|---|---|---|---|---|")
    for k in sorted(inv, key=lambda s: (s.startswith("vn/"), s)):
        r = inv[k]
        simple = k.split("/")[-1]
        role = ROLES.get(k, (None, None, None))
        if role[0]:
            rtxt = f"{role[0]} ({role[1]})"
        elif "hm" in r["interfaces"].split(","):
            rtxt = "IAction callback (Verified: implements hm)"
        elif r["super"] == "li":
            rtxt = "Command subclass (Probable)"
        else:
            rtxt = "Unknown"
        src = sel.get(simple, "?")
        if splices.get(simple):
            src += "; " + ", ".join(splices[simple])
        status = "patched" if simple in patched else "compiled"
        sup = (r["super"] or "").replace("java/lang/", "").replace("javax/microedition/", "")
        itf = ",".join(x.replace("java/lang/", "").replace("javax/microedition/lcdui/", "") for x in r["interfaces"].split(",") if x)
        w(f"| `{simple}` | {r['kind']} | {sup} | {itf} | {r['bytes']} | {rtxt} | {src} | {status} |")
    w(f"\nTotals: {len(inv)} classes, all compiled from source, {len(patched)} patched, "
      f"{len(ROLES)} with a suggested role, {impl['hm']} implementers of `hm`.")
    os.makedirs("docs", exist_ok=True)
    open("docs/class-mapping.md", "w", encoding="utf-8").write("\n".join(out) + "\n")
    print("docs/class-mapping.md written")


if __name__ == "__main__":
    main()
