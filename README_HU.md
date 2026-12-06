# Karácsonyi fényfűzér – Minecraft 26.3 (Fabric)

5 színű, falra tehető, villogó fényfűzér: lila, világoskék, világoszöld, piros, citromsárga.
A darabok szélről szélre ugyanolyan magasan futnak, ezért bármilyen színsorrendben egymás mellé
téve a fal mentén folytonos fényfűzért adnak.

Kreatív menü: "Funkcionális blokkok" fül, vagy keresd: "fényfűzér".
Craft (mind a 5 színhez): 2 fonal + 1 izzókő-por + 1 festék (lila / világoskék / lime / piros / sárga) = 4 darab.

## Letöltés (a jar elkészítése, parancssor nélkül)

1. Csomagold ki ezt a zip-et.
2. Menj a github.com-ra, jelentkezz be, majd: **New repository** (név pl. `christmaslights`), Create.
3. Az új repóban: **uploading an existing file** -> húzd be a kicsomagolt mappa **teljes tartalmát**
   (a `.github` mappával együtt!) -> **Commit changes**.
   - Ha a `.github/workflows/build.yml` nem látszik a repóban: Add file -> Create new file ->
     a névhez írd be: `.github/workflows/build.yml` és másold bele a fájl tartalmát.
4. Fent kattints az **Actions** fülre. A "build" futás 2-4 perc alatt lefut (zöld pipa).
5. Kattints a futásra, lent az **Artifacts** résznél töltsd le az "Artifacts" zip-et.
   Benne a `christmaslights-1.0.0.jar` kell (NEM a `-sources` végű).

## Telepítés

- Java 25-tel futó Minecraft **26.3**, **Fabric Loader 0.20.1+** és **Fabric API** (26.3-hoz).
- A `christmaslights-1.0.0.jar`-t told a `.minecraft/mods` mappába.

## Ha a build piros (hiba)

Ez a mod nem volt lefordítva/tesztelve a készítés közben (a környezetből nem érhető el a Minecraft/Fabric
szerver). Ha az Actions hibát ír, másold be ide a hiba szövegét, és javítom.
