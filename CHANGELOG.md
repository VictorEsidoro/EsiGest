# Changelog

Changes in EsiGest ([VictorEsidoro/EsiGest](https://github.com/VictorEsidoro/EsiGest)).

Versões em português logo abaixo de cada versão.

## 1.0.0 (in progress)

The first version of EsiGest: edge gesture navigation for HyperOS that works with any launcher, with no root.

### Added

- Gestures on the screen edges: Back from the left or right edge, Home by swiping up from the bottom, Recents by swiping up and holding, and (optional) switching to the previous or next app by sliding along the bottom edge.
- Circle to Search on a long press of the navigation handle, with no root and no other app, using the system's own touch and hold delay, movement tolerance and handle area.
- A "Recents" card that chooses what swipe and hold opens:
  - **System Recents**.
  - **System Recents, quick switch** (ADB mode): with a third-party launcher as Home, the HyperOS launcher starts the picked app with plain options (its log says "third-party default home, use basic ActivityOptions"), which shows the old app and the new one stacked. While Recents is open, the transition and window animation scales are set at once, as Recents opens, to values chosen on the card (0 to 1) and put back as soon as another app is in front; the originals are saved first and restored after 90 seconds at most or when the service starts again. With the system launcher as Home nothing is touched. The cause is written up in `docs/hyperos-recents.md`, which also notes that the Recents screen sometimes opens empty with a third-party Home, in any System mode.
  - **EsiGest app list**: the apps used in the last 12 hours, as icons, from usage access; the picked app opens directly with the normal launch animation.
  - **EsiGest cards**: the same apps as stacked cards in a horizontal carousel, the newest on the right, over the app that was in front (dimmed and, where the system allows, blurred). Each card is drawn from the app's own icon, with no screenshot: the adaptive icon's background colour, its logo large in the middle and the app's name. A tap opens the app; a card swiped up leaves the list until the app is used again.
- The First steps checklist, ordered and colour-coded, that opens each system screen the setup needs.
- Control Center shortcuts: one that shows whether the gestures run and brings them back, and one that opens HyperOS's "System navigation" screen (Gestures / Buttons picker).
- Optional ADB mode (one `pm grant` of `WRITE_SECURE_SETTINGS`): keeps the button bar hidden, switches the gestures back on by themselves, pauses them for the apps on an exception list, and makes the Control Center shortcut an on/off switch for the gestures.
- The gesture trace is also saved to the app's own storage with clock times, so "Copy log" still shows the last lines after a restart or a system freeze, with no command needed.
- The animation scales for System Recents, quick switch are written off the main thread, in order, and only when a value really changes.
- All running text in the app is justified.
- Edge animations (lens, lens with arrow, dot), side edges with their own length and position, vibration in three strengths with an optional extra click, alerts when the gestures stop, "Keep the gestures alive", a search box over the settings, backup and restore of the settings (AnyGest backups are read too), Diagnostics with a copyable log, and Portuguese and English with a language picker.

### Fixed

- A thin bottom strip no longer covers 52 dp of the app's own bottom bar: it is now the edge width above the gesture zone the system reports, keeping the old floor only when that zone reads 0. The idea of measuring the zone is from HyperGesture (h3nc4, commit 9648299).

### Português

A primeira versão do EsiGest: navegação por gestos nas bordas para o HyperOS, que funciona com qualquer launcher e sem root.

#### Adicionado

- Gestos nas bordas da tela: Voltar pela borda esquerda ou direita, Início deslizando de baixo para cima, Recentes deslizando e segurando, e (opcional) troca para o app anterior ou o próximo deslizando ao longo da borda de baixo.
- Circule para pesquisar com toque longo na alça de navegação, sem root e sem outro app, usando o próprio Atraso ao tocar e pressionar do sistema, a tolerância de movimento e a área da alça.
- Cartão "Recentes", que escolhe o que deslizar e segurar abre:
  - **Recentes do sistema**.
  - **Recentes do sistema, troca rápida** (modo ADB): com um launcher de terceiros como Home, o launcher do HyperOS abre o app escolhido com opções simples (o log dele diz "third-party default home, use basic ActivityOptions"), o que mostra o app antigo e o novo empilhados. Enquanto os Recentes estão abertos, as escalas de animação de transição e de janela vão, assim que os Recentes abrem, para os valores escolhidos no cartão (de 0 a 1) e voltam assim que outro app aparece; os originais são salvos antes e restaurados após no máximo 90 segundos ou quando o serviço volta a iniciar. Com o launcher do sistema como Home nada é alterado. A causa está descrita em `docs/hyperos-recents.md`, que também registra que a tela de Recentes às vezes abre vazia com um launcher de terceiros, em qualquer modo do sistema.
  - **Lista de apps do EsiGest**: os apps usados nas últimas 12 horas, em ícones, a partir do acesso de uso; o app escolhido abre direto, com a animação normal de abertura.
  - **Cartões do EsiGest**: os mesmos apps em cartões empilhados num carrossel horizontal, o mais novo à direita, por cima do app que estava na frente (escurecido e, onde o sistema permite, desfocado). Cada cartão é feito a partir do ícone do próprio app, sem screenshot: a cor de fundo do ícone adaptativo, o logo grande no centro e o nome do app. Um toque abre o app; um cartão deslizado para cima sai da lista até o app ser usado de novo.
- Lista de Primeiros passos, em ordem e com cores, que abre cada tela do sistema que a configuração pede.
- Atalhos no Centro de controle: um que mostra se os gestos estão rodando e os traz de volta, e outro que abre a tela "Navegação do sistema" do HyperOS (Gestos / Botões).
- Modo ADB opcional (um `pm grant` de `WRITE_SECURE_SETTINGS`): mantém a barra de botões escondida, religa os gestos sozinho, pausa os gestos nos apps de uma lista de exceções e transforma o atalho do Centro de controle num liga/desliga dos gestos.
- O trace dos gestos também é salvo no armazenamento do próprio app, com a hora, para o "Copiar log" mostrar as últimas linhas depois de um reinício ou de um travamento do sistema, sem precisar de comando.
- As escalas de animação dos Recentes do sistema, troca rápida são gravadas fora da thread principal, em ordem, e só quando um valor realmente muda.
- Todo o texto corrido do app é justificado.
- Animações nas bordas (lente, lente com seta, ponto), bordas laterais com comprimento e posição próprios, vibração em três intensidades com clique extra opcional, alertas quando os gestos param, "Manter os gestos vivos", caixa de busca nas configurações, backup e restauração das configurações (lê também backups do AnyGest), Diagnóstico com log para copiar, e português e inglês com seletor de idioma.

#### Corrigido

- A faixa de baixo fina não cobre mais 52 dp da barra inferior dos apps: agora ela é a largura da borda acima da zona de gesto que o sistema informa, e o piso antigo só vale quando essa zona vem zerada. A ideia de medir a zona é do HyperGesture (h3nc4, commit 9648299).
