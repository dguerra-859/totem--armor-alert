# Totem & Armor Alert

Mod client-side per Minecraft che mostra avvisi nell'HUD quando l'armatura è quasi rotta o quando è necessario controllare i Totem dell'Immortalità.

## Funzionalità

- Segnala il pezzo di armatura con la durabilità residua più bassa quando scende al 15% o meno.
- Segnala quando hai al massimo un Totem dell'Immortalità oppure quando ne hai nell'inventario ma non nella mano secondaria.
- Mostra gli avvisi nella parte bassa dello schermo e riproduce un suono mentre un avviso è attivo.
- Sospende gli avvisi in modalità creativa e spettatore.

Le soglie e il suono sono impostati nel codice (`AlertScanner.java`); al momento non è disponibile una schermata di configurazione.

## Requisiti

- Minecraft 26.3
- Java 25 o superiore
- Fabric Loader 0.20.1 o superiore
- Fabric API per Minecraft 26.3

È un mod esclusivamente client-side: installalo sul client, non è necessario installarlo sul server.

## Installazione

1. Installa Fabric Loader per Minecraft 26.3 e avvia il gioco una volta.
2. Scarica o compila il file JAR del mod.
3. Copia il JAR nella cartella `mods` del profilo Minecraft Fabric, insieme alla versione compatibile di Fabric API.
4. Avvia il gioco con il profilo Fabric.

## Compilazione dai sorgenti

Assicurati di avere Java 25 o superiore, quindi esegui dalla cartella principale del progetto:

```powershell
.\gradlew.bat build
```

Su macOS o Linux usa `./gradlew build`. Il JAR compilato viene generato in `build/libs/`.

## Licenza

Questo progetto è distribuito con licenza [CC0 1.0 Universal](LICENSE).
