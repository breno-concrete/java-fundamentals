"""Envia os cards de um ou mais .txt da pasta flashcards/ para o Anki, via AnkiConnect.

Uso:
    python anki_sync.py flashcards/2026-12-16-generics-e-melhor-ate-aqui.txt
    python anki_sync.py --dry-run flashcards/*.txt

Precisa do Anki aberto com o AnkiConnect (complemento 2055492159) em localhost:8765.

Cada card é identificado pela tag `repo-id::<guid>` (o guid é a 1ª coluna do .txt).
Para cada linha:
  1. procura a nota com essa tag;
  2. se não acha, procura entre as notas do repo (tag semana*) uma com a mesma frente
     (cards importados antes deste script) e passa a usar ela;
  3. achou: atualiza frente, verso, baralho e tags; não achou: cria.
Assim rodar de novo não duplica nada, e corrigir um card no .txt e rodar de novo corrige no Anki.
"""

import html
import json
import re
import sys
import urllib.request

URL = "http://127.0.0.1:8765"  # 127.0.0.1, não localhost: no Windows o localhost tenta IPv6 antes e perde ~2 s por chamada


def ac(action, **params):
    body = json.dumps({"action": action, "version": 6, "params": params}).encode()
    try:
        resp = json.load(urllib.request.urlopen(urllib.request.Request(URL, body), timeout=30))
    except OSError:
        sys.exit("AnkiConnect não respondeu em localhost:8765. O Anki está aberto?")
    if resp["error"]:
        sys.exit(f"{action}: {resp['error']}")
    return resp["result"]


def norm(text):
    text = re.sub(r"<[^>]+>", "", text)
    text = html.unescape(text).replace("\xa0", " ")
    return re.sub(r"\s+", " ", text).strip().lower()


def read_cards(path):
    cards = []
    with open(path, encoding="utf-8") as f:
        for n, line in enumerate(f, 1):
            line = line.rstrip("\n")
            if not line.strip() or line.startswith("#"):
                continue
            cols = line.split("\t")
            if len(cols) != 5:
                sys.exit(f"{path}:{n} tem {len(cols)} colunas (esperado 5)")
            guid, deck, front, back, tags = cols
            cards.append({"guid": guid, "deck": deck, "front": front, "back": back,
                          "tags": tags.split() + [f"repo-id::{guid}"]})
    return cards


def basic_model():
    names = ac("modelNames")
    for candidate in ("Basic", "Básico"):
        if candidate in names:
            return candidate, ac("modelFieldNames", modelName=candidate)[:2]
    sys.exit(f"Tipo de nota básico não encontrado. Tipos: {names}")


def main(argv):
    dry = "--dry-run" in argv
    paths = [a for a in argv if a != "--dry-run"]
    if not paths:
        sys.exit(__doc__)
    cards = [c for p in paths for c in read_cards(p)]
    model, (f_front, f_back) = basic_model()

    repo_notes = ac("notesInfo", notes=ac("findNotes", query="tag:semana*"))
    by_front = {norm(next(iter(n["fields"].values()))["value"]): n for n in repo_notes}

    added = updated = same = 0
    decks = set(ac("deckNames"))
    for c in cards:
        ids = ac("findNotes", query=f'"tag:repo-id::{c["guid"]}"')
        note = ac("notesInfo", notes=ids[:1])[0] if ids else by_front.get(norm(c["front"]))
        if dry:
            print(("atualiza " if note else "cria     ") + c["guid"])
            continue
        if c["deck"] not in decks:
            ac("createDeck", deck=c["deck"])
            decks.add(c["deck"])
        if note:
            # só chama o Anki para o que mudou: cada escrita é lenta
            changed = False
            fields = note["fields"]
            if (fields[f_front]["value"], fields[f_back]["value"]) != (c["front"], c["back"]):
                ac("updateNoteFields", note={"id": note["noteId"],
                                              "fields": {f_front: c["front"], f_back: c["back"]}})
                changed = True
            if {ci["deckName"] for ci in ac("cardsInfo", cards=note["cards"])} != {c["deck"]}:
                ac("changeDeck", cards=note["cards"], deck=c["deck"])
                changed = True
            if not set(c["tags"]) <= set(note["tags"]):
                ac("addTags", notes=[note["noteId"]], tags=" ".join(c["tags"]))
                changed = True
            if changed:
                updated += 1
            else:
                same += 1
        else:
            ac("addNote", note={"deckName": c["deck"], "modelName": model,
                                "fields": {f_front: c["front"], f_back: c["back"]},
                                "tags": c["tags"],
                                "options": {"allowDuplicate": False}})
            added += 1
    if not dry:
        print(f"{len(cards)} cards: {added} criados, {updated} atualizados, {same} sem mudança")


if __name__ == "__main__":
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8")
    main(sys.argv[1:])
