<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Esta página foi traduzida automaticamente e pode conter erros. A página em inglês é a referência: [README.md](README.md).

# aGoldenTimer

Cronômetros, um cronômetro, alarmes, um cronômetro aleatório, lançamentos de moeda, dados e listas para escolher, no Windows, Linux e Android. Tudo fica no seu dispositivo.

Gratuito e de código aberto. Os downloads são gerados a partir do código deste repositório pelo GitHub, e você pode verificar isso por conta própria (veja [Verificando por conta própria](#checking-it-yourself)).

## Idiomas

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 e 繁體中文. Todos, exceto o inglês, foram traduzidos com um modelo de IA local e depois
verificados: algumas linhas podem permanecer em inglês ou soar um pouco rígidas. Correções são bem-vindas (abra uma issue).

O app abre no idioma do seu dispositivo, se disponível, ou em inglês caso contrário. **Configurações → Idioma** altera isso a qualquer momento: um menu que você pode recolher, com uma caixa de pesquisa, cada idioma escrito em seu próprio nome. Todo o texto está no próprio app (`app/src/main/assets/lang/`): nada é traduzido online e nada é baixado.

## Agradecimentos especiais

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cérebro humano, testes e ideias
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cérebro humano, testes e ideias
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cérebro humano, testes e ideias
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cérebro humano, testes e ideias

## Prévia

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Moeda, dado e temporizador aleatório"></a><br><b>Moeda, dado e temporizador aleatório</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Temporizadores e registro"></a><br><b>Temporizadores e registro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Configurações (todas as opções)"></a><br><b>Configurações (todas as opções)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="No Android (AMOLED)"></a><br><b>No Android (AMOLED)</b></td></tr>
</table>

<sub>As capturas de tela são da própria interface do aplicativo, criada a partir deste código (o pequeno rótulo *Web* / *Android* ao lado do nome indica o modo de pré-visualização em que foram capturadas).</sub>

## Primeiro início

Na primeira vez que você abrir (e uma vez após uma atualização), um breve **Iniciar configuração** percorre todas as configurações: um caminho de etapas pelas quais você pode pular, com as configurações de cada etapa em cartões grandes mostrando o que você alterou e **Desfazer**, Voltar e Avançar sempre visíveis. Nada muda a menos que você mude; **Pular a configuração inicial** deixa tudo como está, e Configurações → Iniciar configuração → **Executar a configuração inicial novamente** mostra novamente. **Perguntar antes de sair** (Configurações, desativado) faz com que o X e Sair perguntem primeiro.

No Windows e Linux, quando outro aplicativo aGolden neste computador salvou suas escolhas, a configuração inicial oferece **Trazer configurações de outro aplicativo aGolden** (desativado): ele pega o tema, o idioma, a barra aGoldenHub e as alternâncias de janela daquele aplicativo. Apenas os pequenos arquivos `look.json` desses aplicativos são lidos, e nada sai do computador.

## O que ele faz

- **Cara ou coroa, dados e listas:** d3 a d20, vários dados de uma vez e um número para adicionar ou subtrair; chame cara ou coroa, *Melhor de 3, 5 ou 7*, suas próprias palavras para os dois lados da moeda (Configurações → Moeda), um som de moeda embutido ou o seu. **Lista**: suas próprias listas para escolher uma, com *Não escolher a mesma opção duas vezes* (até a lista acabar) e *Colocar tudo de volta*. Estatísticas (com suas chamadas vencidas e suas escolhas) e os últimos 10 jogadas e rolagens.
- **Cronômetro aleatório:** toca em algum lugar entre um tempo mínimo e um tempo máximo (intervalos rápidos: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opcional: manter o tempo em segredo, repetir automaticamente, iniciar quando você vencer uma jogada ou rolagem.
- **Cronômetros:** vários ao mesmo tempo, predefinições (pausas, almoço, aleatório, personalizado), categorias e notas; *Salvar como predefinição* para as suas, cada uma com seu próprio som de alarme, se quiser. Tipos: uma duração, uma duração aleatória em um intervalo, **Até um horário** (toca em um horário do dia), **Cronômetro** (conta para cima; *Volta* anota o tempo até agora, e as voltas vão para a nota do histórico) e **Sequência** (etapas uma por linha, minutos e depois um nome, quantas vezes seguidas você quiser). **Quando terminar:** apenas tocar, tocar e iniciar novamente, ou tocar e depois iniciar uma das suas predefinições.
- **⛶ Tela cheia:** um cronômetro em execução ou o cronômetro aleatório ocupa toda a tela (Esc sai).
- **Alarmes:** por horário e dia da semana; tocam mesmo quando o app está fechado (Android). O próximo alarme aparece abaixo de Alarmes.
- **Histórico do timer:** tudo o que você cronometrou, agrupado por dia, com busca, categorias, um arquivo, *Copiar como CSV*, um gráfico de *tempo por categoria*, *Tempo por dia* (7 dias, 30 dias ou visão mensal) e uma **meta diária** em minutos para cada categoria (vazio: nenhuma).
- **Quando o tempo acabar:** grandes cartas de virada às 00:00 brilhando em vermelho, com **Adiar 5 min** e **Iniciar novamente** (Espaço ou Esc dispensa, S adia). Piscar a tela, aparecer no topo, apenas vibrar, seus próprios sons de alarme (em ordem ou aleatoriamente), volume do alarme.
- **Enquanto o cronômetro estiver rodando:** manter a tela acordada. Windows e Linux: opções da bandeja, **▣ Janela pequena** (um cronômetro em uma janela pequena que fica acima das suas outras janelas, um jogo em uma janela sem bordas também) e *Mostrar o cronômetro mais próximo no ícone da barra de tarefas, no título da janela e na bandeja* (desligado). Android: reabrir o app se estiver fechado, uma bolha flutuante (um toque abre o app, pressionar e segurar para parar o cronômetro que ele mostra) e um widget na tela inicial (em um PC, essas alternativas não aparecem).
- **Teclado:** **Espaço** joga ou rola, **Enter** inicia / para o cronômetro. Windows e Linux: **Atalhos de teclado** (Configurações) que funcionam de qualquer lugar, mesmo enquanto um jogo está na frente: *Jogar, rolar ou escolher*, *Iniciar minha última predefinição* e *Pausar ou retomar tudo*. Nenhum é definido até você definir um. Eles são entregues ao próprio serviço de teclas de atalho do sistema: o app é informado apenas quando exatamente essa combinação é pressionada, e nenhuma outra tecla é monitorada.
- **Atualizações:** *Verificar atualizações* (Windows e Linux) ou puxar para baixo (Android); uma tela mostra cada etapa, com o que está acontecendo agora no topo. Quando uma for encontrada: **Instalar agora** ou **Depois**; nada é baixado sem um clique. Uma atualização espera enquanto uma contagem regressiva roda ou um alarme toca (instalar reinicia o app), e um download que é interrompido, não é um programa, ou não cabe em um disco cheio é recusado e diz por quê. *Verificar atualizações ao abrir o app* e *Instalar atualizações automaticamente* são opcionais (desligados): com ambos ligados, uma atualização encontrada quando o app abre é instalada sem um toque. *Instalar imediatamente quando eu pressionar Verificar atualizações* (Configurações → Atualizações, desligado) instala uma versão que uma verificação iniciada por você encontra.
- **Iniciar com o Windows** (Linux: *Iniciar quando eu fizer login*, opcional, desligado): abre oculto quando você faz login.
- **Seu visual:** o mesmo dos outros apps aGolden. Temas Claro, Escuro e AMOLED, tamanho do texto (o zoom real da janela: com texto grande, o app se organiza como uma janela menor, e a linha do topo permanece uma linha). Em um computador, cada aba fica em colunas com a altura da janela; em um celular ou tablet, as abas são uma barra na parte inferior com ícones, e cada aba é mostrada em tamanho completo e rola. Deslize para a esquerda ou para a direita para mudar de aba em uma tela de toque. Na bandeja ou minimizado, o trabalho apenas de desenho descansa (cronômetros e alarmes mantêm a velocidade total).
- **Configurações:** em uma janela larga, cada grupo é um cartão, em 2 ou 3 colunas, com uma busca no topo (ela também encontra correspondências próximas), e Atualizações e a Zona de Perigo atravessando a parte inferior. **Onde o app está** (Windows e Linux) mostra o .exe (AppImage) com **Mostrar** e **Mover…** (Iniciar com o Windows e seus atalhos o seguem).
- **Configurações → AI/Internet:** primeiro em Configurações. **Internet** começa desligado: enquanto estiver desligado, nada no app vai para a internet, exceto verificações de atualização (elas têm suas próprias alternativas), e as cópias WebDAV do Backup esperam. As escolhas de **Quem responde ✨** abaixo são as mesmas em todos os apps aGolden e começam em **Desligado**; este app não tem botão ✨, então nunca pergunta nada a uma IA.
- **Backup (Windows e Linux, opcional, desligado):** o ícone de salvar ao lado de Configurações. Uma cópia das configurações do app, com seus cronômetros, predefinições e histórico (suas chaves apenas em uma cópia bloqueada com senha), vai para os lugares que você escolher: **uma pasta** (pastas do OneDrive, Google Drive ou Dropbox também funcionam), **uma chave USB** (copiada quando é conectada) ou **WebDAV / Nextcloud** (apenas enquanto Internet estiver ligado), cada alteração, uma vez por dia ou apenas quando você pressionar. **Bloquear com uma senha** criptografa a cópia (AES-256-GCM, chave da sua senha com scrypt); **Comparar** mostra o que uma cópia mudaria e **Restaurar** a restaura (apenas as configurações do próprio app, após uma cópia de como as coisas estão agora).
- **Logs (Windows e Linux):** o app mantém uma lista curta dos próprios erros apenas neste computador (`Settings\logs\errors.txt`, no máximo 512 KB, um arquivo mais antigo mantido; Reset esvazia). Nada é enviado. **Exportar meus logs** salva uma cópia com detalhes pessoais removidos primeiro (seu nome de usuário, o nome deste computador, sua pasta inicial, endereços de e-mail e internet, chaves) e mostra antes de você salvar.
- **O som da moeda:** "Coin Flip" por EricsSoundschmiede no [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (domínio público); veja [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Embutido no app.

**Tudo começa desligado.** Cada interruptor em Configurações está desligado na primeira vez que você abre o app, e o app não vai online até você pressionar algo. **Internet** (Configurações → AI/Internet) começa desligado, **Who answers ✨** começa em **Desligado**, **Backup** está desligado, nenhum atalho de teclado é definido e os logs são mantidos apenas neste computador. O tema segue a configuração de claro / escuro do seu dispositivo até você escolher um.

## Baixar e executar

### Windows 10 / 11 (64-bit)
1. Baixe **`aGoldenTimer.exe`** do [último lançamento](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Execute-o. Nada a instalar.
3. O arquivo não é assinado digitalmente (isso custa dinheiro todo ano), então o Windows pode exibir *"O Windows protegeu seu PC"*: clique em **Mais informações → Executar assim mesmo**. Para ter certeza de que o arquivo foi realmente compilado a partir deste código, veja [Verificando por conta própria](#checking-it-yourself).

### Linux (64-bit)
> **O arquivo para Linux está fora do ar por enquanto.** O da versão 1.10 foi retirado em 22 de dezembro de 2026 porque um de cerca de 70 antivírus o sinalizou. Parece um alarme falso, mas ele continua fora do ar até a causa ser encontrada e corrigida. Os passos abaixo voltam a funcionar quando ele retornar. [Detalhes](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Baixe **`aGoldenTimer.AppImage`** da [última versão](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Torne-o executável: clique com o botão direito → Propriedades → *Permitir executar arquivo como programa*, ou `chmod +x aGoldenTimer.AppImage`.
3. Abra-o. Nada para instalar, sem privilégios de administrador. Se não abrir, inicie-o a partir de um terminal para ver o motivo; alguns sistemas precisam do FUSE 2 para AppImages (Ubuntu 24.04 ou mais novo: `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Baixe **`aGoldenTimer.apk`** da [última versão](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) no seu celular.
2. Abra-o e permita que seu navegador instale aplicativos quando o Android solicitar.
3. Instale. As atualizações vêm apenas deste repositório.

Ou instale-o a partir do [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala e atualiza todos os aplicativos aGolden.

O .exe e o AppImage são executados a partir de qualquer pasta em que você os coloque, e você pode movê-los a qualquer momento: o que o aplicativo mantém está em
sua própria pasta (veja [Onde ele guarda as coisas](#where-it-keeps-things)), nunca ao lado dela.

## Onde ele guarda as coisas

- **Windows:** tudo o que o app mantém está em uma única pasta da sua própria conta do Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (seus timers, alarmes, log e configurações, chaves e senhas, se você adicionar alguma, criptografadas, e `logs` com seus próprios erros), `Files` (o que você salva), `Backups` (apenas se você usar Backup) e, se o app precisar de um programa auxiliar, `bin` (verificado contra seu
  SHA-256 antes de cada inicialização; nada é executado de uma pasta temporária). Apenas a sua conta pode abri-la, então cada conta
  em um PC compartilhado tem a sua.
- **Linux:** o mesmo, em `~/aGolden/aGoldenTimer`.
- **Android:** timers e configurações permanecem dentro do app; os arquivos que você salva vão para `Documents/aGoldenApps/aGoldenTimer`.
- **O .exe (ou AppImage) pode ficar em qualquer pasta** e você pode movê-lo a qualquer momento: nada depende de onde ele está. Ele nunca
  se move sozinho. Configurações → **Onde o app está** → **Mover…** faz isso por você: ele copia o arquivo para uma pasta que você escolher,
  aponta *Iniciar com o Windows* e seus atalhos (Área de Trabalho, menu Iniciar, barra de tarefas) para o novo arquivo, inicia a partir dele e
  exclui o arquivo antigo. Seus timers, log e configurações permanecem onde estão.
- **Chaves e senhas (as senhas do WebDAV e do Backup, e uma chave de IA, se você adicionar uma) são mantidas criptografadas:** no Windows com a proteção própria do Windows para a sua conta (DPAPI), no Linux no
  cofre de chaves do sistema (sem um cofre de chaves: apenas enquanto o app está em execução, então você insere novamente na próxima vez).

### Vindo de uma versão anterior (1.3 ou mais antiga) em um computador

A versão anterior mantinha seus dados em outro local. Na primeira vez que esta versão for aberta, ela copia seus cronômetros, registro e configurações de lá, e deixa a pasta antiga exatamente como está:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (digite isso na barra de endereço do Explorador de Arquivos).
- **Linux:** `~/.local/share/aGoldenTimer`.

Assim que a nova versão exibir seus cronômetros e registro, aquela pasta antiga não será mais usada e pode ser excluída. O download é maior do que antes (o app agora roda no mesmo shell que os outros apps aGolden).

## No que ele mexe no seu PC

### Windows
| | |
|---|---|
| **Reads** | Apenas seus próprios dados e os arquivos de som que você escolher para os alarmes. Quando a configuração inicial abrir: o `Settings\look.json` dos outros apps aGolden (seu tema, idioma, barra aGoldenHub e alternadores de janela), para oferecer **Trazer configurações de outro app aGolden**; nada mais deles. |
| **Notes from aGoldenHub** | Enquanto o app está em execução, ele verifica aproximadamente duas vezes por segundo dois pequenos arquivos de nota na própria pasta `Settings`: `quit.txt`, deixado pelo [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de atualizar, desinstalar ou fechar o app, ou por uma segunda cópia deste app quando você escolher seu **Forçar fechamento** (a cópia aberta então sai da maneira normal), e `raise.txt`, deixado pelo aGoldenHub quando você clica no app lá enquanto ele já está aberto (ele vem para a frente). O app exclui a nota e não lê nada dela; ele também exclui uma nota restante quando inicia. Nada vai para a internet. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (temporizadores, alarmes, log, configurações, `look.json` com o tema, idioma e alternadores de janela deste app, `logs` com seus próprios erros) e `Files` ao lado (o que você salva). Com Backup ativado: `Backups` ao lado deles, e os locais que você escolheu. Enquanto uma atualização que você escolheu instala: o novo `.exe` ao lado do antigo, trocado no lugar pelo próprio prompt de comando do Windows (veja [Pop-ups and command windows](#pop-ups-and-command-windows)). Com **Move…**: o .exe na pasta que você escolheu (o antigo é então excluído). |
| **Changes to Windows** | Apenas se você ativar *Iniciar com o Windows*: uma entrada na lista de inicialização do seu usuário (Gerenciador de Tarefas → Aplicativos de inicialização), removida quando você desativa. **Move…** aponta essa entrada e seus próprios atalhos para o app (Área de Trabalho, menu Iniciar, barra de tarefas) para o arquivo movido. Atalhos de teclado que você definir são registrados com o próprio serviço de teclas de atalho do Windows enquanto o app está em execução, e liberados quando ele sai. |
| **Administrator rights** | Nunca solicitadas. |

### Linux
| | |
|---|---|
| **Leituras** | Apenas seus próprios dados e os arquivos de som que você escolher para os alarmes. Quando a configuração inicial é aberta: o `Settings/look.json` dos outros apps aGolden, para oferecer **Trazer configurações de outro app aGolden**; nada mais deles. |
| **Escritas** | `~/aGolden/aGoldenTimer/Settings` (temporizadores, alarmes, log, configurações, `look.json`, `logs`) e `Files` ao lado. Com Backup ativado: `Backups` ao lado deles, e os locais que você escolheu. Enquanto uma atualização que você escolheu é instalada: o novo `.AppImage` ao lado do antigo, substituído no local. Com **Mover…**: o AppImage na pasta que você escolheu (o antigo é então excluído). |
| **Alterações no seu sistema** | Apenas se você ativar *Iniciar quando eu fizer login*: um arquivo em `~/.config/autostart`, removido quando você desativa (**Mover…** aponta para o arquivo movido). Os atalhos de teclado que você define são registrados com o serviço de teclas de atalho próprio do ambiente gráfico enquanto o app está em execução. |
| **Permissões de administrador** | Nunca solicitadas. |

### Android
| | |
|---|---|
| **Leituras** | Apenas seus próprios dados e os arquivos de som que você selecionar. |
| **Escritas** | Seu armazenamento privado; arquivos salvos em `Documents/aGoldenApps/aGoldenTimer`. |
| **Permissões** | Internet; serviço em primeiro plano e notificações (cronômetros e alarmes em execução); alarmes exatos; alarme em tela cheia; exibir sobre outros apps (bolha flutuante, *Pop up on top*); vibração; executar na inicialização (restaurar seus alarmes após uma reinicialização); instalar suas próprias atualizações (o Android solicita). |
| **Root (opcional)** | Apenas se você permitir: reabre o app após a reinicialização do telefone, ou se ele foi fechado enquanto um cronômetro estava em execução (`am start`). |

## O que ele envia pela internet

**Por conta própria:** nada. Ele só verifica atualizações quando você pressiona *Verificar atualizações* (Windows e Linux) ou desliza para baixo (Android), ou a cada vez que abre se você ativar *Verificar atualizações ao abrir o app*. Uma atualização é baixada apenas quando você pressiona **Instalar agora**, ou por conta própria se você ativar *Instalar atualizações automaticamente* (para a verificação ao abrir) ou *Instalar imediatamente quando eu pressionar Verificar atualizações* (para uma verificação iniciada por você).

Tudo o mais acontece apenas quando você usa o recurso:

- **Verificações de atualização:** Windows e Linux: `github.com`: para onde o endereço de "última liberação" deste repositório aponta (que é a versão mais recente), e o link de download simples do arquivo quando você pressiona **Instalar agora**. O GitHub não conta nenhum dos dois contra seu limite horário; se ele disser "muitas requisições", o app informa a hora para tentar novamente. Android: a última liberação deste repositório em `api.github.com`, e o link de download do arquivo em `github.com` quando você pressiona **Instalar agora**.
- **Fontes:** nenhuma. Alfa Slab One, Barlow e JetBrains Mono estão embutidas no app (Licença de Fonte Aberta SIL, veja [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows e Linux), apenas se você ativou Backup com um local WebDAV e a Internet está ligada: a cópia de backup, para o endereço que você digitou (deve começar com `https://`).
- **Um serviço de IA** (Configurações → IA/Internet, começa em Desligado). Este app não tem botão ✨ e nunca pergunta nada a uma IA. Se você escolher um lá mesmo assim, o cartão só pede a ela sua lista de modelos (OpenRouter, Outro serviço, Neste PC) e, quando você pressiona *Testar a conexão*, envia um teste curto com sua chave. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Outro serviço:** o endereço que você digitou; **Neste PC (Ollama):** `127.0.0.1:11434`, que nunca sai do seu computador.

- **O cartão e a barra do aGoldenHub** (Configurações → aGoldenHub): o cartão mostra um dos outros apps públicos aGolden, com um link para
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar a barra do aGoldenHub na parte inferior do app** (desligada no início) adiciona uma barra que percorre esses apps. Ambos são
  links simples: nada é carregado ou enviado até você clicar em um.

Essa é a lista completa de endereços no código. Não há conta, anúncios, análise de dados nem servidor de logs. Com **Internet** desligada (Configurações → IA/Internet, desligada no início), apenas as verificações de atualização podem ir online, e apenas conforme descrito acima.

## Janelas pop-up e janelas de comando

Cada pergunta e mensagem é um pop-up próprio do aplicativo, com seu próprio visual. Uma janela de comando aparece apenas em dois casos, e um pop-up interno do aplicativo informa isso primeiro, explicando o que ela faz: durante a instalação de uma atualização (**Atualizar para v…**, **Forçar atualização** ou **Instalar imediatamente quando eu pressionar Verificar atualizações**: o prompt de comando próprio do Windows aguarda o fechamento do aplicativo, substitui o .exe antigo pela nova versão, abre o aplicativo novamente e fecha-se automaticamente) e para **Redefinir o aplicativo** / **Desinstalar** na Zona de Perigo (ela conclui a tarefa depois que o aplicativo foi fechado).

**Forçar fechamento** (oferecido quando você abre uma segunda cópia enquanto uma já está aberta): se a cópia aberta estiver executando como administrador e o Windows se recusar a fechá-la, um pop-up informa isso e pergunta primeiro. Somente após **Sim**, o aplicativo inicia o Windows PowerShell uma vez, sem janela, para solicitar permissões de administrador ao Windows (o Windows exibe sua própria pergunta) e fechar aquela cópia; nada mais é executado. **Não** mantém tudo como está.

A pergunta **Sair …?** (exibida quando **Perguntar antes de sair** está ativado) tem uma caixa **Não perguntar novamente**: marcá-la e pressionar **Sair** desativa **Perguntar antes de sair**, e as Configurações a reativam. Nenhum outro pop-up possui essa caixa; a Zona de Perigo e qualquer ação que mova ou exclua arquivos perguntam sempre.

## Verifique você mesmo

- **O código:** tudo o que o app executa está neste repositório (`desktop/` para Windows e Linux, `app/` para Android).
- **Construído pelo GitHub:** cada release é feita pelo GitHub Actions a partir deste código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), nas próprias máquinas do GitHub; nada é enviado manualmente. Cada release nomeia o commit e faz link para o build exato.
- **Atestações assinadas:** o GitHub assina um registro de qual build gerou cada arquivo. Com o [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** cada release lista o SHA-256 de cada arquivo e vincula seu scan no VirusTotal (cerca de 70 motores de antivírus).
- **Sem servidor de logs:** o app não possui endereço para enviar logs ou relatórios.
- **A chave de assinatura do Android** pertence apenas às edições públicas do aGolden; seu certificado não nomeia nenhuma pessoa (`CN=aGolden public edition`).
- **Compile você mesmo:** faça o fork do repositório e execute o workflow *Build apps*, ou no seu PC:

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```

  Linux (Node.js 22):

  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```

  Android (JDK 17, Android SDK, Gradle 8.9):

  ```
  gradle :app:assembleRelease
  ```

## Removendo-o

> ⚠️ **Reset the app** and **Uninstall** não podem ser desfeitos: eles apagam seus timers, alarmes, seu log e suas configurações, com suas chaves e seu log de erro. **Arquivos que você salvou permanecem**, a menos que você marque a caixa abaixo, e assim como as cópias do Backup (`Backups`, e os locais que você escolheu): exclua-os você mesmo se quiser que desapareçam.

**Do app:** Configurações → **Danger zone** (vermelho escuro, recolhido até você abrir). Pressione um botão 3 vezes, então o app
pergunta mais uma vez e mostra exatamente o que vai e o que fica; nada acontece a menos que você diga Sim.

- **Reset the app** esvazia sua pasta `Settings` e abre-a novamente.
- **Uninstall** remove suas `Settings` e `bin`, seus atalhos e iniciar com Windows (Linux: ao fazer login), então informa
  onde o .exe está (ele também é excluído apenas quando está dentro da pasta do app; caso contrário, exclua-o você mesmo).
  **Arquivos que você salvou permanecem**, a menos que você marque **Also delete my saved files (N files, X MB)** (desmarcado inicialmente). Uma pasta que
  você escolheu você mesmo sempre permanece, e assim como `Backups` quando contém cópias (a janela pop-up lista-a sob *These stay*). A pasta do app vai apenas se nada restar nela.

**Manualmente:**

**Windows:** Feche-o (também da bandeja) e exclua `aGoldenTimer.exe` onde quer que você o tenha colocado, então `C:\Users\<you>\aGolden\aGoldenTimer`
(sua pasta `Files` contém o que você salvou e `Backups` as cópias do Backup: mantenha-os se quiser). Se você ativou *Start with Windows*, desative-o primeiro. A pasta `%APPDATA%\aGoldenTimer.exe` da versão anterior também pode ir, se ainda estiver lá.

**Linux:** Feche-o (também da bandeja) e exclua `aGoldenTimer.AppImage`, então `~/aGolden/aGoldenTimer` (e a `~/.local/share/aGoldenTimer` da versão anterior, se ainda estiver lá). Se você ativou *Start when I sign in*,
desative-o primeiro (ou exclua seu arquivo em `~/.config/autostart`).

**Android:** Configurações → Danger zone → **Uninstall** (com a mesma caixa: quando marcada, seus arquivos salvos em
`Documents/aGoldenApps/aGoldenTimer` são excluídos imediatamente, mesmo que você depois cancele a desinstalação própria do Android), ou desinstale-o
como qualquer app (pressione longamente seu ícone → Uninstall): suas configurações e chaves vão com ele; arquivos que você salvou em
`Documents/aGoldenApps/aGoldenTimer` permanecem.

## Notas

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 7 ou mais novo.
- Alarmes tocam quando o app está fechado no Android; no Windows e no Linux, o app precisa estar em execução (ficar na bandeja é suficiente).
- Backup, Logs, **Onde o app está**, a pequena janela, o timer na barra de tarefas e os atalhos de teclado estão disponíveis apenas no Windows e no Linux.
- Um projeto de hobby, fornecido como está, sem garantia.
- Encontrou um bug? [Abra uma issue](../../issues/new/choose) (não inclua detalhes pessoais). Um problema de segurança? Veja [SECURITY.md](.github/SECURITY.md).

## O que mudou

Veja [CHANGELOG.md](CHANGELOG.md). Cada lançamento também lista os arquivos alterados desde o anterior, com um link para a comparação linha a linha.

## Licença

[MIT](LICENSE).

## Sobre

Cronômetros, um cronômetro, alarmes, um cronômetro aleatório, lançamentos de moeda, dados e listas para escolher, no Windows, Linux e Android. Tudo fica no seu dispositivo. Sem conta, sem rastreamento.
