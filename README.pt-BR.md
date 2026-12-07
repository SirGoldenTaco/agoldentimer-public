<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Esta página foi traduzida automaticamente e pode conter erros. A página em inglês é a referência: [README.md](README.md).

# aGoldenTimer

Temporizadores, alarmes, um temporizador aleatório, lançamentos de moeda e dados, para Windows, Linux e Android. Tudo permanece no seu dispositivo.

Gratuito e de código aberto. Os downloads são construídos a partir do código deste repositório pelo GitHub, e você pode verificar isso por conta própria (veja [Verificar você mesmo](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 e 繁體中文. Todos exceto o inglês foram traduzidos com um modelo de IA local e depois
verificados: algumas linhas podem permanecer em inglês ou soar um pouco rígidas. Correções são bem-vindas (abra uma issue).

O app abre no idioma do seu dispositivo quando disponível, em inglês caso contrário. **Configurações → Idioma** permite alterá-lo a
qualquer momento: um menu que pode ser recolhido, com uma caixa de pesquisa, cada idioma escrito em sua própria língua. Todo o texto está dentro do app (`app/src/main/assets/lang/`): nada é traduzido online e nada é baixado.

## Agradecimentos especiais

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): cérebro humano, testes e ideias
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cérebro humano, testes e ideias
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cérebro humano, testes e ideias
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cérebro humano, testes e ideias

## Prévia

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Moeda, dados e temporizador aleatório"></a><br><b>Moeda, dados e temporizador aleatório</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Temporizadores e registro"></a><br><b>Temporizadores e registro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Configurações (todas as opções)"></a><br><b>Configurações (todas as opções)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="No Android (AMOLED)"></a><br><b>No Android (AMOLED)</b></td></tr>
</table>

<sub>As capturas de tela são a própria interface do app criada a partir deste código (o pequeno rótulo *Web* / *Android* ao lado do nome indica o modo de visualização em que foram tiradas).</sub>

## Primeiro início

Na primeira vez que você abrir o app (e uma vez após uma atualização), uma breve **Configuração inicial** percorre cada configuração, uma tela por vez. Nada muda a menos que você altere; **Pular a configuração inicial** deixa tudo como está, e Configurações → Configuração inicial → **Executar a configuração inicial novamente** a exibe novamente. **Perguntar antes de sair** (Configurações, desativado) faz com que o X e Sair perguntem primeiro.

## O que ele faz

- **Lançamento de moeda e dados:** d3 a d20: chame cara ou coroa, *Melhor de 3*, um som de moeda embutido ou o seu próprio, estatísticas e os últimos 10 lançamentos e rolagens.
- **Temporizador aleatório:** dispara em algum lugar entre um tempo mais curto e um tempo mais longo (intervalos rápidos: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opcional: mantenha o tempo em segredo, repetição automática, inicie-o quando você ganhar um lançamento ou rolagem.
- **Temporizadores:** vários ao mesmo tempo, predefinições (pausas, almoço, aleatório, personalizado), categorias e notas; *Salvar como predefinição* para os seus próprios.
- **Alarmes:** por hora e dia da semana; tocam mesmo quando o app está fechado.
- **Registro de temporizadores:** tudo o que você cronometrou, agrupado por dia, com pesquisa, categorias, um arquivo, *Copiar como CSV* e um gráfico de *tempo por categoria*.
- **Quando o tempo acabar:** pisque a tela, apareça no topo, vibre apenas, seus próprios sons de alarme (em ordem ou aleatoriamente), volume do alarme.
- **Enquanto um temporizador está em execução:** mantenha a tela acordada, opções da bandeja (Windows e Linux); reabra o app se ele estiver fechado, uma bolha flutuante e um widget na tela inicial (Android apenas: em um PC, essas opções não aparecem).
- **Teclado:** **Space** lança ou rola, **Enter** inicia / para o temporizador.
- **Atualizações:** *Verificar atualizações* (Windows) ou puxar para baixo (Android). Quando uma for encontrada: **Instalar agora** ou **Mais tarde**; nada é baixado sem um clique. *Verificar atualizações quando o app abrir* e *Instalar atualizações automaticamente* são opcionais (desativados): com ambos ativados, uma atualização encontrada quando o app abrir é instalada sem pressionar nada. *Instalar imediatamente quando eu pressionar Verificar atualizações* (Configurações → Atualizações, desativado) instala uma versão que uma verificação iniciada por você encontra.
- **Iniciar com o Windows** (Linux: *Iniciar quando eu fizer login*, opcional, desativado): abre oculto quando você faz login.
- **Sua aparência:** Temas Claro, Escuro e AMOLED, tamanho do texto.
- **O som da moeda:** "Coin Flip" por EricsSoundschmiede em [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (domínio público); veja [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Embutido no app.

**Tudo começa desligado.** Cada opção em Configurações está desligada na primeira vez que você o abre, e o app não se conecta à internet até que você pressione algo. O tema segue a configuração clara/escura do seu dispositivo até que você escolha um.

## Baixar e executar

### Windows 10 / 11 (64-bit)
1. Baixe **`aGoldenTimer.exe`** da [última versão](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Execute-o. Nada para instalar.
3. O arquivo não é assinado digitalmente (isso custa dinheiro a cada ano), então o Windows pode exibir *"O Windows protegeu seu computador"*: clique em **Mais informações → Executar de qualquer forma**. Para ter certeza de que o arquivo foi realmente construído a partir deste código, veja [Verificando por conta própria](#checking-it-yourself).

### Linux (64-bit)
1. Baixe **`aGoldenTimer.AppImage`** da [última versão](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Torne-o executável: clique com o botão direito → Propriedades → *Permitir executar arquivo como programa*, ou `chmod +x aGoldenTimer.AppImage`.
3. Abra-o. Nada para instalar, sem necessidade de direitos de administrador. Se não abrir, inicie-o a partir do terminal para ver o motivo; alguns sistemas precisam do FUSE 2 para AppImages (Ubuntu 24.04 ou mais recente: `sudo apt install libfuse2t64`).

### Android 7 ou mais recente
1. Baixe o **`aGoldenTimer.apk`** da [última versão](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) no seu telefone.
2. Abra-o e permita que seu navegador instale aplicativos quando o Android solicitar.
3. Instale. As atualizações vêm apenas deste repositório.

Ou instale a partir do [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala e atualiza todos os aplicativos aGolden.

O .exe e o AppImage são executados de qualquer pasta que você os colocar, e você pode movê-los a qualquer momento: o que o aplicativo mantém está em
sua própria pasta (veja [Onde ele guarda as coisas](#where-it-keeps-things)), nunca ao lado dele.

## Onde ele guarda as coisas

- **Windows:** tudo que o app guarda fica em uma pasta da sua conta Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (seus timers, alarmes, log e configurações), `Files` (o que você salva) e, se o app precisar de um programa auxiliar, `bin` (verificado pelo SHA-256 antes de cada inicialização; nada é executado de uma pasta temporária). Somente sua conta pode acessá-la, então cada conta em um PC compartilhado tem a sua própria.
- **Linux:** o mesmo, em `~/aGolden/aGoldenTimer`.
- **Android:** timers e configurações ficam dentro do app; arquivos que você salva vão para `Documents/aGoldenApps/aGoldenTimer`.
- **O .exe (ou AppImage) pode ficar em qualquer pasta** e você pode movê-lo a qualquer momento: nada depende de onde ele está. Ele nunca se move sozinho.

### Vindo de uma versão anterior (1.3 ou mais antiga) em um computador

A versão anterior mantinha seus dados em outro local. Na primeira vez que esta versão abrir, ela copiará seus temporizadores, registro e
configurações de lá, e deixará a pasta antiga exatamente como está:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (digite isso na barra de endereço do Explorador de Arquivos).
- **Linux:** `~/.local/share/aGoldenTimer`.

Assim que a nova versão mostrar seus temporizadores e registro, essa pasta antiga não será mais usada e poderá ser excluída. O download é
maior do que antes (o app agora é executado no mesmo shell que os outros apps aGolden).

## O que ele afeta no seu PC

### Windows
| | |
|---|---|
| **Lê** | Apenas seus próprios dados e os arquivos de som que você escolher para os alarmes. |
| **Observações do aGoldenHub** | Enquanto o aplicativo está em execução, ele verifica cerca de duas vezes por segundo dois pequenos arquivos de anotação em sua própria pasta `Settings`: `quit.txt`, deixado por [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de atualizar, desinstalar ou fechar o aplicativo, ou por uma segunda cópia deste aplicativo quando você escolher **Forçar fechamento** (a cópia aberta então fecha normalmente), e `raise.txt`, deixado por aGoldenHub quando você clica no aplicativo lá enquanto ele já está aberto (ele vem para a frente). O aplicativo exclui a anotação e não lê nada dela; ele também exclui uma anotação restante quando inicia. Nada é enviado online. |
| **Escreve** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (temporizadores, alarmes, log, configurações) e `Files` ao lado (o que você salva). Enquanto uma atualização que você escolher instala: o novo `.exe` ao lado do antigo, trocado no lugar pelo próprio prompt de comando do Windows (veja [Pop-ups e janelas de comando](#pop-ups-and-command-windows)). |
| **Alterações no Windows** | Apenas se você ativar *Iniciar com o Windows*: uma entrada na lista de inicialização do seu usuário (Gerenciador de Tarefas → Aplicativos de inicialização), removida quando você desativar. |
| **Direitos de administrador** | Nunca solicitado. |

### Linux
| | |
|---|---|
| **Reads** | Apenas seus próprios dados e os arquivos de som que você escolher para os alarmes. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (timers, alarmes, log, configurações) e `Files` ao lado. Durante uma atualização que você escolher: o novo `.AppImage` é instalado ao lado do antigo, substituindo-o. |
| **Changes to your system** | Apenas se você ativar *Iniciar quando eu fizer login*: um arquivo em `~/.config/autostart`, removido quando você desativar. |
| **Administrator rights** | Nunca solicitado. |

### Android
| | |
|---|---|
| **Lê** | Apenas seus próprios dados e os arquivos de som que você selecionar. |
| **Escreve** | Seu próprio armazenamento privado; arquivos que você salva em `Documents/aGoldenApps/aGoldenTimer`. |
| **Permissões** | Internet; um serviço em primeiro plano e notificações (executando temporizadores e alarmes); alarmes exatos; o alarme em tela cheia; exibir sobre outros aplicativos (bolha flutuante, *Exibir por cima*); vibrar; executar na inicialização (traga seus alarmes de volta após uma reinicialização); instalar suas próprias atualizações (o Android pergunta). |
| **Root (opcional)** | Somente se você permitir: reabre o aplicativo após a reinicialização do telefone ou se ele foi fechado enquanto um temporizador estava em execução (`am start`). |

## O que ele envia pela internet

**Por si só:** nada. Ele só verifica se há atualizações quando você pressiona *Verificar atualizações* (Windows e Linux) ou puxa para baixo (Android), ou toda vez que ele abre se você ativar *Verificar atualizações quando o aplicativo abrir*. Uma atualização é baixada somente quando você pressiona **Instalar agora**, ou por si só se você ativar *Instalar atualizações automaticamente* (para a verificação quando ele abre) ou *Instalar imediatamente quando eu pressionar Verificar atualizações* (para uma verificação que você inicia).

Tudo o mais acontece somente quando você usa o recurso:

- **Verificações de atualização:** `github.com`: onde o endereço de "última versão" deste repositório aponta (ou seja, a versão mais recente) e o link de download direto do arquivo quando você pressiona **Instalar agora**. O GitHub não conta nenhum dos dois para seu limite de hora em hora; se algum dia disser "muitos", o aplicativo informa a você o horário para tentar novamente.
- **Fontes:** nenhuma. Alfa Slab One, Barlow e JetBrains Mono estão integrados ao aplicativo (SIL Open Font License, veja [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **O cartão e a barra aGoldenHub** (Configurações → aGoldenHub): o cartão mostra um dos outros aplicativos públicos aGolden, com um link para [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar a barra aGoldenHub na parte inferior do aplicativo** (desativado por padrão) adiciona uma barra que passa por eles. Ambos são links simples: nada é carregado ou enviado até que você clique em um.

Essa é a lista completa de endereços no código. Não há conta, sem anúncios, sem análise e sem servidor de registro.

## Pop-ups e janelas de comando

Toda pergunta e mensagem é uma pop-up própria do app, com sua própria aparência. Uma janela de comando aparece apenas em dois casos, e uma pop-up interna avisa antes, explicando o que faz: durante a instalação de uma atualização (**Atualizar para v…**, **Forçar atualização** ou **Instalar agora ao pressionar Verificar atualizações**: o prompt de comando do Windows aguarda o fechamento do app, coloca a nova versão no lugar do .exe antigo, abre o app novamente e fecha a si mesmo) e para **Restaurar o app** / **Desinstalar** na Zona de Perigo (ele finaliza o trabalho assim que o app for fechado).

**Forçar fechamento** (oferecido ao abrir uma segunda cópia enquanto uma já está aberta): se a cópia aberta estiver rodando como administrador e o Windows se recusar a fechá-la, uma pop-up informa e pergunta primeiro. Somente após **Sim** o app inicia o Windows PowerShell uma vez, sem janela, para pedir ao Windows direitos de administrador (o Windows exibe sua própria pergunta) e fecha essa cópia; nada mais é executado. **Não** deixa tudo como está.

A pergunta **Sair…?** (exibida quando **Perguntar antes de sair** está ativada) tem uma caixa **Não perguntar novamente**: marcar e pressionar **Sair** desativa **Perguntar antes de sair**, e as Configurações a reativam. Nenhuma outra pop-up tem essa caixa; a Zona de Perigo e qualquer coisa que mova ou exclua arquivos perguntam a cada vez.

## Verificando por si mesmo

- **O código:** tudo que o app executa está neste repositório (`desktop/` para Windows e Linux, `app/` para Android).
- **Construído pelo GitHub:** cada lançamento é feito pelo GitHub Actions a partir deste código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), nas próprias máquinas do GitHub; nada é enviado manualmente. Cada lançamento nomeia o commit e vincula ao build exato.
- **Atestados assinados:** o GitHub assina um registro de qual build gerou cada arquivo. Com o [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 e VirusTotal:** cada lançamento lista o SHA-256 de cada arquivo e vincula a análise do VirusTotal (cerca de 70 mecanismos antivírus).
- **Sem servidor de logs:** o aplicativo não possui endereço para enviar logs ou relatórios.
- **A chave de assinatura do Android** pertence apenas às edições públicas do aGolden; seus nomes de certificado não identificam nenhuma pessoa (`CN=aGolden public edition`).
- **Compile você mesmo:** faça um fork do repositório e execute o workflow *Build apps*, ou no seu PC:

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

## Removing it

> ⚠️ **Resetar o app** e **Desinstalar** não podem ser desfeitos: eles excluem seus temporizadores, alarmes, seu log e suas configurações. **Arquivos que você salvou permanecem** a menos que você marque a caixa abaixo.

**No app:** Configurações → **Zona de Perigo** (vermelho escuro, recolhido até que você o abra). Pressione um botão 3 vezes, então o app
pergunta mais uma vez e mostra exatamente o que vai e o que permanece; nada acontece a menos que você diga Sim.

- **Resetar o app** esvazia sua pasta `Settings` e a abre novamente.
- **Desinstalar** remove suas pastas `Settings` e `bin`, seus atalhos e ao iniciar com o Windows (Linux: ao fazer login), então informa
  onde o .exe está (ele também é excluído apenas quando estiver dentro da pasta do app; caso contrário, exclua-o você mesmo).
  **Arquivos que você salvou permanecem**, a menos que você marque **Também excluir meus arquivos salvos (N arquivos, X MB)** (desmarcada por padrão). Uma pasta que
  você escolheu sempre permanece. A pasta do app só é excluída se não houver nada nela.

**Manualmente:**

**Windows:** Feche-o (também da bandeja) e exclua `aGoldenTimer.exe` onde quer que você o coloque, então `C:\Users\<you>\aGolden\aGoldenTimer`
(sua pasta `Files` contém o que você salvou: mantenha-a se quiser). Se você ativou *Iniciar com o Windows*, desative-o primeiro. A pasta da versão anterior `%APPDATA%\aGoldenTimer.exe` também pode ser excluída, se ainda estiver lá.

**Linux:** Feche-o (também da bandeja) e exclua `aGoldenTimer.AppImage`, então `~/aGolden/aGoldenTimer` (e a pasta da versão anterior `~/.local/share/aGoldenTimer`, se ainda estiver lá). Se você ativou *Iniciar ao fazer login*,
desative-o primeiro (ou exclua seu arquivo em `~/.config/autostart`).

**Android:** Configurações → Zona de Perigo → **Desinstalar** (com a mesma caixa: quando marcada, seus arquivos salvos em
`Documents/aGoldenApps/aGoldenTimer` são excluídos imediatamente, mesmo que você cancele a desinstalação própria do Android), ou desinstale-o
como qualquer app (pressione e segure seu ícone → Desinstalar): suas configurações e chaves são excluídas com ele; arquivos que você salvou em
`Documents/aGoldenApps/aGoldenTimer` permanecem.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 7 ou mais recente.
- Alarmes tocam quando o app está fechado no Android; no Windows e Linux o app precisa estar rodando (na bandeja é suficiente).
- Um projeto pessoal, fornecido como está, sem garantia.
- Encontrou um bug? [Abrir uma issue](../../issues/new/choose) (mantenha detalhes pessoais fora). Um problema de segurança? Veja [SECURITY.md](.github/SECURITY.md).

## O que mudou

Veja [CHANGELOG.md](CHANGELOG.md). Cada lançamento também lista os arquivos alterados desde o anterior, com um link para a comparação linha a linha.

## Licence

[MIT](LICENSE).

## About

Temporizadores, alarmes, um temporizador aleatório, lançamentos de moeda e dados, para Windows, Linux e Android. Tudo permanece no seu dispositivo. Sem conta, sem rastreamento. ⏰✨
