<!--
 File: README.md
 Author: Magyar Márk
 Copyright: 2026, Magyar Márk
 Group: Szoft II/N
 Date: 2026-12-25
 Github: https://github.com/DexTher22/herba_dolgozat03
 Licenc: MIT
-->

# Herba

JavaFX REST-kliens, amely a gyógynövények ID és név adatait jeleníti meg táblázatban.

## Futtatás

1. A külön klónozott [Herba API](https://github.com/oktat/herba_express_api) mappájában: `npm start`.
2. Ebben a projektben: `mvn javafx:run`.

A kliens a `http://localhost:8000/api/herbs` végpontból olvassa az adatokat. A Frissítés gombbal újra lekérhetők.
