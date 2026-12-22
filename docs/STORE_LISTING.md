# Google Play listing: Tennis

Text to copy and paste into the
[Google Play Console](https://play.google.com/console), in English (the
default language of the listing) and Portuguese (Brazil). The app itself
speaks six languages. The steps are in
[RELEASE_CHECKLIST.md](RELEASE_CHECKLIST.md).

| Field | Value |
|---|---|
| App name | Tennis: Score and Match Stats |
| Package | `io.github.renanleonellocastro.tennis.wear` |
| Category | Sports |
| Form factor | Wear OS only (standalone) |
| Version | 1.0.0 (version code 1) |
| Contact email | renanleonellocastro@gmail.com |
| Website | https://github.com/renanleonellocastro/Tennis-WearOS |
| Privacy policy | https://github.com/renanleonellocastro/Tennis-WearOS#-data-and-privacy |
| Images | `docs/store`: icon 512 px, feature graphic 1024 x 500 per language, Wear OS screenshots per language |

## Rules for every text

* App name: 30 characters at most. Short description: 80 at most. Full
  description: 4000 at most.
* Plain text, no emojis, no dashes, and no claims of being made by Google.
* On screen names (FAULT, MORE, Save) as the watch shows them in each
  language.

## English (default)

**Short description**

```
Keep the tennis score with one tap, note how points end, get a full report
```

**Full description**

```
Tennis keeps the score of your match on your wrist with one tap per point, notes how every point ended, records your heart rate and GPS, and opens a full visual report of the match on your phone.

SCORING
Tap the left half of the screen for your point and the right half for the opponent's. Five formats: best of 3 sets, 2 sets plus a match tie break, 1 set, pro set to 8 games, or a tie break only, with or without advantage. Tie breaks, change of ends and the server are handled for you.

EVERY POINT IN DETAIL
In detailed mode the watch asks how each point ended: ace, winner, net or out, and where the ball went out: long, wide left, wide right or own side. FAULT marks a second serve; a second FAULT is a double fault.

BIG MOMENTS
Break point, set point and match point labels, a notice at each game, set and change of ends, and a different vibration for each kind of entry, so you can keep score without looking.

UNDO AND FIX
Swipe right to undo the last entry. The menu pauses the match, fixes the score by games, or ends it. A match cut short can be resumed.

STATS ON THE WATCH AND ON YOUR PHONE
Right after the match: serve, point endings, pressure, time and body pages for both players. Save, and the full report opens on your paired phone with one tap, or scan its QR code. Share the link with your opponent; it opens in any browser.

PRACTICE MODE
Count hits and misses in blocks, with the success rate of each block.

PRIVATE BY DESIGN
No account, no ads, no tracking and no internet permission. The report lives inside its own link.

Six languages: English, Portuguese, Spanish, French, German and Italian. Open source under the MIT license.
```

**Release notes (1.0.0)**

```
First version: live scoring for five formats, detailed point endings, practice mode, stats on the watch and a shareable report on your phone.
```

## Português (Brasil)

**Nome do app**

```
Tênis: Placar e Estatísticas
```

**Descrição curta**

```
Marque o placar do tênis com um toque, anote como cada ponto terminou
```

**Descrição completa**

```
Tênis marca o placar da sua partida no pulso com um toque por ponto, anota como cada ponto terminou, grava sua frequência cardíaca e o GPS, e abre um relatório visual completo da partida no seu celular.

PLACAR
Toque na metade esquerda da tela para o seu ponto e na metade direita para o ponto do adversário. Cinco formatos: melhor de 3 sets, 2 sets mais um match tie break, 1 set, pro set até 8 games ou só um tie break, com ou sem vantagem. Tie breaks, troca de lado e quem saca ficam por conta do app.

CADA PONTO EM DETALHE
No modo detalhado o relógio pergunta como cada ponto terminou: ace, winner, rede ou fora, e para onde a bola saiu: longa, lado esquerdo, lado direito ou no próprio campo. FALTA marca o segundo saque; a segunda FALTA é dupla falta.

MOMENTOS DECISIVOS
Avisos de break point, set point e match point, um aviso a cada game, set e troca de lado, e uma vibração diferente para cada tipo de registro, para marcar sem olhar.

DESFAZER E CORRIGIR
Deslize para a direita para desfazer o último registro. O menu pausa a partida, corrige o placar por games ou encerra. Uma partida interrompida pode ser retomada.

ESTATÍSTICAS NO RELÓGIO E NO CELULAR
Logo após a partida: saque, finais de ponto, pressão, tempo e corpo para os dois jogadores. Salve, e o relatório completo abre no celular pareado com um toque, ou pelo QR code. Compartilhe o link com o adversário; ele abre em qualquer navegador.

MODO TREINO
Conte acertos e erros em blocos, com o aproveitamento de cada bloco.

PRIVADO POR PRINCÍPIO
Sem conta, sem anúncios, sem rastreamento e sem permissão de internet. O relatório vive dentro do próprio link.

Seis idiomas: inglês, português, espanhol, francês, alemão e italiano. Código aberto sob a licença MIT.
```

**Notas da versão (1.0.0)**

```
Primeira versão: placar ao vivo em cinco formatos, finais de ponto detalhados, modo treino, estatísticas no relógio e um relatório para compartilhar no celular.
```

## Store images

Made by `make store-graphics` from the screenshots of `make screenshots`:

* `docs/store/icon-512.png`: the app icon.
* `docs/store/feature-en.png` and `docs/store/feature-pt.png`: the feature
  graphic of each language.
* `docs/store/screens-en/` and `docs/store/screens-pt/`: six Wear OS
  screenshots per language, 454 x 454, square with no frame, as Play asks.

## Data safety form

* Data collected: none. Data shared: none. The app has no internet
  permission; heart rate, location and activity stay on the watch and in the
  report link the player chooses to open or share.
* Health permissions declaration: body sensors and physical activity are
  used only to show and report the player's own match.
* Health Connect declaration (phone app): write only, no read. Data types:
  exercise, exercise route, heart rate, total calories burned, steps and
  distance. Use: save the player's own tennis match or practice when the
  player taps **Save to Health Connect** on the watch. The privacy policy
  shown in Health Connect is the in app screen of `PrivacyActivity`; the
  same text goes in the policy URL of the listing.
