# Semestrální práce D – Silniční síť
Java 21, Maven, Swing. Otevřete složku s pom.xml v NetBeans a spusťte ProgGraf (F6).

Graf je neorientovaný, bez smyček a násobných hran. Hvězda: BVS měst podle názvu, u každého vrcholu tabulka sousedů podle názvu sousedního města nad ArrayList. Jedna hrana je sdílena oběma tabulkami. Číslo komunikace je údaj silnice, může označovat více úseků; hranu jednoznačně identifikuje dvojice měst. BFS používá AbstrFIFO, DFS AbstrLIFO, obě prohlídky navštíví dosažitelnou komponentu ze zadaného města. Tabulka na poli používá sekvenční hledání v nesetříděném stavu a binární hledání v setříděném stavu.

## Demonstrace
Klikněte na Ukázkový graf (nebo Import CSV a vyberte graf.csv). Jako počáteční město zadejte Pardubice. Vyzkoušejte BFS, DFS, Setřiď sousedy, hledání hrany v obou směrech, odebrání vrcholu, export a opětovný import.

Formát UTF-8: `M;název;počet obyvatel` a `K;město A;město B;číslo;třída`. Import nahrazuje graf až po úspěšném načtení. Ukázková data jsou ilustrační, protože konkrétní zadaný graf nebyl dodán.

Test: po kompilaci spusťte třídu SmokeTest s classpath target/classes a target/test-classes. Test nepoužívá externí knihovny.
