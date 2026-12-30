<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Esta página foi traduzida automaticamente e pode conter erros. A página em inglês é a referência: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Cria um único arquivo de ruído longo (marrom, rosa, branco e outros) que faz loop sem lacunas ou cliques, no Windows, Linux e Android. Coloque-o em uma chave USB e deixe seus alto-falantes tocá-lo em repetição.

Gratuito e de código aberto. Os downloads são gerados a partir do código deste repositório pelo GitHub, e você pode verificar isso por conta própria (veja [Verificando por conta própria](#checking-it-yourself)).

> [!WARNING]
> **Usado da maneira errada, isso pode danificar seus alto-falantes.** Horas de ruído, especialmente ruído marrom com graves profundos, volume alto ou um corte de graves definido abaixo do que seus alto-falantes podem reproduzir, sobrecarregam o woofer e o amplificador. Eles podem superaquecer, estalar ou ser danificados permanentemente. Para se manter seguro: adicione seus alto-falantes em **Meus alto-falantes** e ative *Manter Randomize e Nudge dentro do que é seguro para os alto-falantes em uso* (desativado inicialmente) ou, sem alto-falantes adicionados, ative *Manter os graves seguros quando nenhum alto-falante é adicionado* (Configurações → Alto-falantes, desativado inicialmente), comece com um volume baixo e pare se ouvir estalos, trepidações ou distorção (deixe-os esfriar antes de tocar novamente). Alto-falantes deixados tocando por horas devem estar em um local aberto e arejado. Você é responsável pelo volume e pelas configurações que escolher.

## Idiomas

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Todos, exceto o English, foram traduzidos com um modelo de IA local e depois
verificados: algumas linhas podem permanecer em English ou soar um pouco rígidas. Correções são bem-vindas (abra uma issue).

O app abre no idioma do seu dispositivo, se disponível, ou em inglês caso contrário. **Configurações → Idioma** altera isso a qualquer momento: um menu que pode ser recolhido, com uma caixa de pesquisa, cada idioma escrito em seu próprio nome. Todo o texto está no próprio app (`web/lang/`): nada é traduzido online e nada é baixado.

## Agradecimentos especiais

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cérebro humano, testes e ideias
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cérebro humano, testes e ideias
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cérebro humano, testes e ideias
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cérebro humano, testes e ideias

## Pré-visualização

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Criar um som"></a><br><b>Criar um som</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Tema claro"></a><br><b>Tema claro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Configurações"></a><br><b>Configurações</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="No Android (AMOLED)"></a><br><b>No Android (AMOLED)</b></td></tr>
</table>

<sub>As capturas de tela são a própria interface do aplicativo criada a partir deste código (o pequeno rótulo *Web* / *Android* ao lado do nome é o modo de pré-visualização em que foram tiradas).</sub>

## Primeira inicialização

Na primeira vez que você abrir o aplicativo (e uma vez após uma atualização), um breve **Iniciar configuração** percorre cada configuração, uma tela de cada vez. Nada muda a menos que você mude; **Pular a configuração inicial** deixa tudo como está, e Configurações → Iniciar configuração → **Executar a configuração inicial novamente** exibe novamente. **Perguntar antes de sair** (Configurações, desativado) faz com que o X e Sair perguntem primeiro.

## O que ele faz

- **Sete sons:** Profundo, Marrom, Rosa, Cinza, Branco, Azul e Violeta, com um controle deslizante de *Cor* (dB por oitava).
- **Textura e forma:** Suave, Plano, Veludo ou Estalo com *Densidade*; inclinação e caráter do filtro.
- **🎲 Aleatorizar, 〰 Ajustar, Restaurar:** e bloquear qualquer configuração (clique com o botão direito / toque longo) para que o Aleatorizar não a altere; **▶ Ouvir** uma prévia.
- **Códigos de som:** cada som tem um código como `AGN1-…`: copie-o para guardar ou compartilhar, cole um para recuperar suas configurações. O arquivo de um som personalizado é nomeado com base em seu código.
- **Histórico:** com favoritos ★.
- **▶ Reproduzir a partir do app:** a aba Reproduzir toca o som atual sem arquivo e continua tocando na bandeja do sistema: volume, ⛶ Tela cheia e um temporizador de sono que faz o fade out. **Reproduzir em um horário, todos os dias** (desligado): de um horário a outro; o app precisa estar em execução (a bandeja conta), nada é instalado no Windows para acordá-lo. **Nota de resfriamento** (desligado): após 3 a 5 horas sem uma pausa, sugere uma pausa de 15 minutos e nunca para o som por conta própria.
- **Misture um segundo som** com seu nível, e **🔁 Ouça a emenda do loop** (os últimos 3 segundos direto para os primeiros 3) antes de criar um arquivo.
- **💾 Salvar em USB:** escolha sua pen drive uma vez; depois disso, o arquivo vai direto para ela, sem seletor de arquivo (o app avisa quando ela não está conectada).
- **Qualquer duração, sem emendas:** 1, 8, 10, 12 ou 24 horas ou sua própria duração, como MP3, MP3 de alta qualidade ou WAV.
- **Meus alto-falantes (opcional):** adicione os seus manualmente ou verifique suas especificações (✨ Verificar especificações: uma IA que pode pesquisar na web, Claude com sua própria chave); *Tornar seguro* mantém o Aleatorizar e o Ajustar dentro do que é seguro para eles.
- **✨ IA (opcional, desligado: Configurações → IA/Internet começa em Desligado).** ✨ Verificar especificações precisa de uma que possa pesquisar na web (Claude). Quem responde é sua escolha: **Claude** (sua própria chave, `api.anthropic.com`), **OpenRouter** (sua própria chave, `openrouter.ai`; modelos gratuitos são executados por provedores que podem reter o que você envia, e o cartão diz isso), **Outro serviço** (qualquer endereço e chave compatíveis com OpenAI que você digitar) ou **Neste PC** (Ollama em `127.0.0.1:11434`: nada sai do seu computador). Cada cartão diz para onde vai e o que é enviado.
- **A IA fica fora de vista até você querer.** Configurações → **Mostrar recursos de IA** começa desligado: até você ativá-lo, nada sobre IA aparece em lugar nenhum no app, todas as configurações de IA estão desligadas e nada é enviado para uma IA.
- **Mantenha os graves seguros quando nenhum alto-falante é adicionado (opcional, desligado):** Configurações → Alto-falantes. Enquanto estiver ligado e nenhum alto-falante estiver em uso, a prévia e o arquivo cortam o grave mais profundo abaixo de 40 Hz (uma linha sob **Criar o arquivo** diz isso); sua própria configuração de Corte baixo não é alterada. Abaixo do que os alto-falantes podem reproduzir, o grave mais profundo não faz som e apenas move e aquece o woofer.
- **Backup (opcional, desligado):** cópias das configurações deste app nos lugares que você escolher: uma pasta (pastas do OneDrive, Google Drive e Dropbox também funcionam), uma pen drive, ou WebDAV / Nextcloud (um endereço que você digita). Suas chaves vão para uma cópia apenas quando você a bloqueia com uma senha (AES-256-GCM).
- **Configurações → Logs:** o app mantém uma lista curta de seus próprios erros apenas neste computador (`Settings\logs\errors.txt`, no máximo 512 KB); nada é enviado. **Exportar meus logs** salva uma cópia com seu nome de usuário, o nome deste computador, sua pasta inicial, e com e-mails e endereços de internet e chaves removidos, e mostra antes de você salvar.
- **Atualizações:** *Verificar atualizações* (Configurações → Atualizações; Android: puxe para baixo). *Verificar atualizações ao abrir o app* é opcional. *Instalar imediatamente quando eu pressionar Verificar atualizações* (Configurações → Atualizações, desligado) instala uma versão que uma verificação iniciada por você encontra.
- **Seu visual:** temas Claro, Escuro e AMOLED, tamanho do texto, movimento, opções da bandeja e *Iniciar com o Windows* (Linux: *Iniciar quando eu fizer login*), todos desligados. No Linux, o ícone da bandeja precisa de suporte a AppIndicator (no GNOME, uma extensão).

**Tudo começa desligado.** Todas as chaves em Configurações estão desligadas na primeira vez que você abre o app, e o app não vai para a internet até você pressionar algo. O tema segue a configuração de claro / escuro do seu dispositivo até você escolher um.
Os limites do alto-falante (*Manter Randomize e Nudge dentro do que é seguro para os alto-falantes em uso*), *Manter os graves seguros quando nenhum alto-falante é adicionado* e todos os bloqueios por alto-falante também começam desligados.

## Baixar e executar

### Windows 10 / 11 (64-bit)
1. Baixe **`aGoldenNoise.exe`** do [último lançamento](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Execute-o. Nada a instalar.
3. O arquivo não possui assinatura de código (isso custa dinheiro todos os anos), então o Windows pode exibir *"O Windows protegeu seu PC"*: clique em **Mais informações → Executar assim mesmo**. Para ter certeza de que o arquivo foi realmente compilado a partir deste código, veja [Verificando por conta própria](#checking-it-yourself).

### Linux (64-bit)
1. Baixe **`aGoldenNoise.AppImage`** da [última versão](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Torne-o executável: clique com o botão direito → Propriedades → *Permitir executar arquivo como programa*, ou `chmod +x aGoldenNoise.AppImage`.
3. Abra-o. Nada para instalar, sem privilégios de administrador. Se não abrir, inicie-o a partir de um terminal para ver o motivo; alguns sistemas precisam do FUSE 2 para AppImages (Ubuntu 24.04 ou mais novo: `sudo apt install libfuse2t64`).

### Android 8 ou mais novo
1. Baixe **`aGoldenNoise.apk`** da [última versão](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) no seu celular.
2. Abra-o e permita que seu navegador instale aplicativos quando o Android solicitar.
3. Instale. As atualizações vêm apenas deste repositório.

Ou instale-o pelo [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala e atualiza todos os aplicativos aGolden.

O .exe e o AppImage são executados a partir de qualquer pasta em que você os coloque, e você pode movê-los a qualquer momento: o que o aplicativo mantém está em
sua própria pasta (veja [Onde ele guarda as coisas](#where-it-keeps-things)), nunca ao lado dela.

## Onde ele guarda as coisas

- **Windows:** tudo o que o app guarda fica em uma única pasta da sua conta do Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (suas configurações, histórico, favoritos, seus alto-falantes, suas chaves de IA, se você adicionar alguma, a chave USB para a qual o Save to USB grava (`usb.json`), sua lista de erros (`logs`) e cópias de backup mantidas neste computador) e, se o app precisar de um programa auxiliar, `bin` (verificado contra seu
  SHA-256 antes de cada inicialização; nada é executado a partir de uma pasta temporária). Apenas sua conta pode abri-la, então cada conta
  em um PC compartilhado tem a sua própria.
- **Linux:** o mesmo, em `~/aGolden/aGoldenNoise`.
- **Android:** configurações e chaves ficam dentro do app; um arquivo de ruído vai para onde você o salvar.
- **O .exe (ou AppImage) pode ficar em qualquer pasta** e você pode movê-lo a qualquer momento: nada depende de onde ele está. Ele nunca
  se move sozinho.
- **Vindo de uma versão anterior:** suas configurações são movidas para cá uma vez a partir de `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  a pasta antiga é removida apenas após a cópia ser verificada. Uma pasta de arquivos usada por uma versão anterior que ainda contém
  arquivos continua sendo usada (nada se move sozinho).
- **Chaves (suas chaves de IA) são mantidas criptografadas:** no Windows com a própria proteção do Windows para sua conta (DPAPI), no Linux no
  cofre de chaves do sistema (sem cofre de chaves: apenas enquanto o app está em execução, então você insere novamente na próxima vez), no Android no Android Keystore.
  Uma chave mantida em texto simples por uma versão anterior é criptografada na primeira vez que é lida.
- **Arquivos de Ruído** vão para onde você os salva (ele sugere sua pasta Música).

## O que ele acessa no seu PC

### Windows
| | |
|---|---|
| **Reads** | Nada fora de suas próprias configurações. |
| **Notes from aGoldenHub** | Enquanto o app está em execução, ele verifica cerca de duas vezes por segundo dois pequenos arquivos de nota na própria pasta `Configurações`: `quit.txt`, deixado pelo [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de atualizar, desinstalar ou fechar o app, ou por uma segunda cópia deste app quando você escolhe seu **Force close** (a cópia aberta então sai da maneira normal), e `raise.txt`, deixado pelo aGoldenHub quando você clica no app lá enquanto ele já está aberto (ele vem para a frente). O app exclui a nota e não lê nada dela; ele também exclui uma nota restante quando inicia. Nada vai para a internet. |
| **Writes** | O arquivo de ruído onde você o salva (o Windows sugere sua pasta Música) e `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (configurações, histórico, favoritos, seus alto-falantes, sua chave Claude se você adicionar uma, criptografada). |
| **Entrada no menu Iniciar** | O Windows recebe uma para o aplicativo na primeira vez que ele mostra um aviso. A cada início, o aplicativo verifica se essa entrada (e uma cópia fixada na barra de tarefas) abre o `.exe` que você guarda, para que o ícone e a entrada continuem funcionando depois de uma atualização. Nada mais no menu Iniciar é alterado. |
| **Changes to Windows** | Apenas se você ativar *Start with Windows*: uma entrada na lista de inicialização do seu usuário (Gerenciador de Tarefas → Aplicativos de inicialização), removida quando você desativa. |
| **Administrator rights** | Nunca solicitadas. |

### Linux
| | |
|---|---|
| **Reads** | Nada fora de suas próprias Configurações. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (configurações, histórico, favoritos, seus alto-falantes, sua chave Claude se você adicionar uma, criptografada) e o arquivo de ruído onde você o salva (ele sugere sua pasta Música). Durante uma atualização que você escolhe instalar: o novo `.AppImage` é baixado ao lado do que você executa e renomeado por cima dele. |
| **Changes to your system** | Apenas se você ativar *Start when I sign in*: um arquivo em `~/.config/autostart`, removido quando você o desativa. |
| **Administrator rights** | Nunca solicitadas. |

### Android
| | |
|---|---|
| **Leituras** | Nada fora de suas próprias configurações. |
| **Escritas** | O arquivo de ruído onde você o salva e seu próprio armazenamento privado. Somente com o Backup ativado: cópias das configurações na pasta que você escolher. |
| **Permissões** | Internet (verificações de atualização e consulta do alto-falante); instalação de suas próprias atualizações (o Android solicita). |

## O que ele envia pela internet

**Por si só:** nada. Ele apenas verifica atualizações quando você pressiona *Verificar atualizações* (Windows e Linux) ou puxa para baixo (Android), ou a cada vez que abre se você ativar *Verificar atualizações ao abrir o app*. Ele nunca instala por conta própria: você pressiona Atualizar, a menos que ative *Instalar imediatamente quando eu pressionar Verificar atualizações* (então uma verificação que você inicia instala o que encontrar).

- **No Windows,** o verificador de ortografia embutido está desativado, então nenhum dicionário de ortografia é baixado quando o app abre.

Tudo o mais acontece apenas quando você usa o recurso:

- **Verificações de atualização:** `github.com`: onde o endereço de "última liberação" deste repositório aponta (que é a versão mais recente), e o link de download simples do arquivo quando você atualiza. O GitHub não conta nenhum dos dois contra seu limite horário; se ele disser "muitas requisições", o app informa a hora para tentar novamente.
- **Verificar especificações (opcional):** a marca/modelo do alto-falante que você digitou para `api.anthropic.com` (com a busca web da Claude) e sua própria chave de API da Claude.
- **✨ IA, quando você usa:** o que o botão ✨ diz que envia vai para a IA que você escolheu: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), o endereço que você digitou (Outro serviço) ou para fora deste computador (Neste PC, `127.0.0.1:11434`). **Testar** e **Atualizar** pedem a esse serviço sua lista de modelos.
- **Backup para WebDAV / Nextcloud (apenas se você adicionar esse local):** a cópia das configurações vai para o endereço que você digitou, com o nome de usuário e a senha do app que você forneceu.

- **O cartão e a barra do aGoldenHub** (Configurações → aGoldenHub): o cartão mostra um dos outros apps públicos da aGolden, com um link para
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar a barra do aGoldenHub na parte inferior do app** (desativada inicialmente) adiciona uma barra que percorre esses apps. Ambos são
  links simples: nada é carregado ou enviado até você clicar em um.

Essa é a lista completa de endereços no código, incluindo os que você digita você mesmo. Não há conta, anúncios, análise ou servidor de logs. Uma chave de IA, se você adicionar uma, permanece no seu dispositivo e vai apenas para o serviço ao qual pertence (uma resposta da Claude custa alguns centavos na sua própria conta da Claude Console).

## Pop-ups and command windows

Cada pergunta e mensagem é um pop-up próprio do aplicativo, com sua própria aparência. Uma janela de comando aparece apenas em dois casos, e um pop-up interno do aplicativo avisa antes, explicando o que ela faz: durante a instalação de uma atualização (**Update to v…**, **Force update**, ou **Install right away when I press Check for updates**: o próprio prompt de comando do Windows aguarda o fechamento do aplicativo, substitui o antigo .exe pela nova versão, reabre o aplicativo e fecha-se automaticamente) e para **Reset the app** / **Uninstall** na Danger zone (ele conclui a tarefa após o fechamento do aplicativo).

**Force close** (oferecido quando você abre uma segunda cópia enquanto uma já está aberta): se a cópia aberta estiver executando como administrador e o Windows se recusar a fechá-la, um pop-up informa isso e pergunta primeiro. Somente após **Yes** o aplicativo inicia o Windows PowerShell uma vez, sem janela, para solicitar ao Windows permissões de administrador (o Windows exibe sua própria pergunta) e fechar aquela cópia; nada mais é executado. **No** mantém tudo como está.

A pergunta **Quit …?** (exibida quando **Ask before quitting** está ativado) possui uma caixa **Don't ask again**: marcá-la e pressionar **Quit** desativa **Ask before quitting**, e as Configurações a reativam. Nenhum outro pop-up possui tal caixa; a Danger zone e qualquer ação que mova ou exclua arquivos perguntam sempre.

## Verifique você mesmo

- **O código:** tudo o que o app executa está neste repositório (`desktop/` e `web/` para Windows e Linux, `android/` para Android).
- **Construído pelo GitHub:** cada release é gerada pelo GitHub Actions a partir deste código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), nas próprias máquinas do GitHub; nada é enviado manualmente. Cada release indica o commit e faz link para o build exato.
- **Atestações assinadas:** o GitHub assina um registro de qual build gerou cada arquivo. Com o [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal:** cada release lista o SHA-256 de cada arquivo e faz link para a varredura no VirusTotal (cerca de 70 motores de antivírus).
- **Sem servidor de logs:** o aplicativo não possui nenhum endereço para enviar logs ou relatórios.
- **A chave de assinatura do Android** pertence apenas às edições públicas do aGolden; seu certificado não nomeia nenhuma pessoa (`CN=aGolden public edition`).
- **Compile você mesmo:** faça um fork do repositório e execute o workflow *Build apps*, ou no seu PC:

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```

  Linux (Node.js 22):

  ```
  cd desktop
  cp -r ../web web
  npm install
  npm run dist:linux
  ```

  Android (JDK 17, Android SDK, Gradle 8.9):

  ```
  cd android
  gradle :app:assembleRelease
  ```

## Removendo-o

> ⚠️ **Restaurar** e **Desinstalar** não podem ser desfeitos: eles apagam seu histórico, favoritos, falantes salvos, sua chave do Claude e suas configurações. **Os arquivos que você salvou permanecem**, a menos que você marque a caixa abaixo.

**Pelo aplicativo:** Configurações → **Zona de perigo** (vermelho escuro, recolhida até você abri-la). Pressione um botão 3 vezes, então o aplicativo
pergunta mais uma vez e mostra exatamente o que vai e o que fica; nada acontece a menos que você diga Sim.

- **Restaurar** esvazia sua pasta `Settings` e a abre novamente.
- **Desinstalar** remove suas pastas `Settings` e `bin`, seus atalhos e o início com o Windows (Linux: ao fazer login), então informa
  onde o .exe está (ele também é excluído apenas quando está dentro da pasta do aplicativo; caso contrário, exclua-o você mesmo).
  **Os arquivos de Ruído que você criou permanecem**, a menos que você marque **Também excluir meus arquivos salvos (N arquivos, X MB)** (desmarcado inicialmente). Uma pasta que
  você escolheu você mesmo sempre permanece. A pasta do aplicativo é removida apenas se nada ficar nela.

**Manualmente:**

**Windows:** Feche-o (também da bandeja) e exclua `aGoldenNoise.exe` onde você o colocou, depois `C:\Users\<you>\aGolden\aGoldenNoise`
(sua pasta `Files` contém o que você salvou: mantenha-a se quiser). Se você ativou *Iniciar com o Windows*, desative-o primeiro.

**Linux:** Feche-o (também da bandeja) e exclua `aGoldenNoise.AppImage`, depois `~/aGolden/aGoldenNoise`. Se você ativou *Iniciar quando eu fizer login*,
desative-o primeiro (ou exclua seu arquivo em `~/.config/autostart`). Uma chave mantida em seu cofre de chaves do sistema permanece lá até você removê-la
com o aplicativo de cofre de chaves do seu desktop.

**Android:** Configurações → Zona de perigo → **Desinstalar** (com a mesma caixa: quando marcada, seus arquivos salvos em
`Documents/aGoldenApps/aGoldenNoise` são excluídos imediatamente, mesmo que você cancele a desinstalação própria do Android depois), ou desinstale-o
como qualquer aplicativo (pressione e segure seu ícone → Desinstalar): suas configurações e chaves vão com ele; os arquivos que você salvou em
`Documents/aGoldenApps/aGoldenNoise` permanecem.

## Observações

- Windows 10 / 11 (64 bits), Linux (64 bits) e Android 8 ou mais recente.
- Arquivos WAV longos são muito grandes (centenas de MB por hora); MP3 é muito menor.
- A codificação MP3 usa lamejs (LGPL, veja `web/lamejs-LICENSE.txt`).
- Um projeto de hobby, fornecido como está, sem garantia.
- Encontrou um bug? [Abra uma issue](../../issues/new/choose) (mantenha detalhes pessoais fora dela). Um problema de segurança? Veja [SECURITY.md](.github/SECURITY.md). No app: **Configurações → Sugerir uma ideia ou relatar um bug** (abre esta página; o app em si não envia nada).

## O que mudou

Veja [CHANGELOG.md](CHANGELOG.md). Cada lançamento também lista os arquivos alterados desde o anterior, com um link para a comparação linha a linha.

## Licença

[MIT](LICENSE).

## Sobre

Gera um único arquivo longo de ruído marrom, rosa ou branco que faz loop sem lacunas ou estalos, no Windows, Linux e Android. Sem conta, sem rastreamento.
