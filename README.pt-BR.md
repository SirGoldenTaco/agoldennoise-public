<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Esta página foi traduzida automaticamente e pode conter erros. A página em inglês é a referência: [README.md](README.md).

# aGoldenNoise

Cria um único arquivo de ruído longo (marrom, rosa, branco e mais) que entra em loop sem interrupção ou clique, em Windows, Linux e Android. Coloque-o em um pen drive e deixe seus alto-falantes tocá-lo em repetição.

Gratuito e de código aberto. Os downloads são construídos a partir do código neste repositório pelo GitHub, e você pode verificar isso por conta própria (veja [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Se usado incorretamente, isso pode danificar seus alto-falantes.** Horas de ruído, especialmente ruído marrom com graves profundos, volume alto ou um corte grave definido abaixo do que seus alto-falantes podem reproduzir, forçam o woofer e o amplificador. Eles podem superaquecer, estalar ou serem danificados permanentemente. Para se manter seguro: adicione seus alto-falantes em **My speakers** e ative *Keep Randomize and Nudge inside what's safe for the speakers in use* (desativado por padrão), ou, sem alto-falantes adicionados, ative *Keep the bass safe when no speakers are added* (Configurações → Speakers, desativado por padrão), comece com um volume baixo e pare se ouvir estalos, ruídos ou distorção (deixe-os esfriar antes de tocar novamente). Alto-falantes deixados tocando por horas devem estar em um local aberto e arejado. Você é responsável pelo volume e pelas configurações que escolher.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 e 繁體中文. Todos exceto o English foram traduzidos com um modelo de IA local e então
verificados: algumas linhas podem permanecer em English ou soar um pouco rígidas. Correções são bem-vindas (abra uma issue).

O app abre no idioma do seu dispositivo quando disponível, em English caso contrário. **Configurações → Idioma** permite alterá-lo a
qualquer momento: um menu que pode ser recolhido, com uma caixa de pesquisa, cada idioma escrito em seu próprio nome. Todo o texto está dentro do app (`web/lang/`): nada é traduzido online e nada é baixado.

## Agradecimentos especiais

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): cérebro humano, testes e ideias
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cérebro humano, testes e ideias
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cérebro humano, testes e ideias
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cérebro humano, testes e ideias

## Prévia

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Make a sound"></a><br><b>Criar um som</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Light theme"></a><br><b>Tema claro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Settings"></a><br><b>Configurações</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>No Android (AMOLED)</b></td></tr>
</table>

<sub>As capturas de tela são a própria interface do aplicativo criada a partir deste código (o pequeno rótulo *Web* / *Android* ao lado do seu nome é o modo de visualização em que foram tiradas).</sub>

## Primeira inicialização

Na primeira vez que você abrir o aplicativo (e uma vez após uma atualização), um breve **Assistente de Configuração Inicial** percorre cada configuração, uma tela por vez. Nada muda a menos que você altere; **Pular o assistente de configuração inicial** deixa tudo como está, e Configurações → Assistente de Configuração Inicial → **Executar o assistente de configuração inicial novamente** o exibe novamente. **Perguntar antes de sair** (Configurações, desativado) faz com que o botão X e Sair perguntem primeiro.

## O que ele faz

- **Sete sons:** Profundo, Marrom, Rosa, Cinza, Branco, Azul e Violeta, com um controle deslizante de *Cor* (dB por oitava).
- **Textura e forma:** Suave, Plano, Veludo ou Crepitação com *Densidade*; inclinação e caráter do filtro.
- **🎲 Randomizar, 〰 Ajustar, Resetar:** e bloquear qualquer configuração (clique com o botão direito / toque longo) para que Randomizar a deixe em paz; **▶ Ouvir** uma prévia.
- **Códigos de som:** cada som tem um código como `AGN1-…`: copie-o para manter ou compartilhar, cole um para recuperar suas configurações. O arquivo de um som personalizado é nomeado com seu código.
- **Histórico:** com ★ favoritos.
- **Qualquer duração, contínuo:** 1, 8, 10, 12 ou 24 horas ou sua própria duração, como MP3, MP3 de alta qualidade ou WAV.
- **Meus alto-falantes (opcional):** adicione os seus manualmente ou procure suas especificações (com sua própria chave de API Claude); *Tornar seguro* mantém Randomizar e Ajustar dentro do que é seguro para eles.
- **A IA permanece fora de vista até que você queira.** Configurações → **Mostrar recursos de IA** começa desativado: até que você o ative, nada sobre IA aparece em lugar nenhum no aplicativo, todas as configurações de IA estão desativadas e nada é enviado para uma IA.
- **Mantenha os graves seguros quando nenhum alto-falante for adicionado (opcional, desativado):** Configurações → Alto-falantes. Enquanto estiver ligado e nenhum alto-falante estiver em uso, a prévia e o arquivo cortam os graves mais profundos abaixo de 40 Hz (uma linha abaixo de **Criar o arquivo** diz isso); sua configuração de Corte de graves não é alterada. Abaixo do que os alto-falantes podem reproduzir, os graves mais profundos não produzem som e apenas movem e aquecem o woofer.
- **Atualizações:** *Verificar atualizações* (Configurações → Atualizações; Android: arraste para baixo). *Verificar atualizações quando o aplicativo abrir* é opcional. *Instalar imediatamente quando eu pressionar Verificar atualizações* (Configurações → Atualizações, desativado) instala uma versão que uma verificação iniciada por você encontra.
- **Sua aparência:** Temas Claro, Escuro e AMOLED, tamanho do texto, opções da bandeja e *Iniciar com o Windows* (Linux: *Iniciar quando eu fizer login*), tudo desativado. No Linux, o ícone da bandeja precisa de suporte AppIndicator (no GNOME, uma extensão).

**Tudo começa desativado.** Cada interruptor em Configurações está desativado na primeira vez que você o abre, e o aplicativo não entra online até que você pressione algo. O tema segue a configuração clara/escura do seu dispositivo até que você escolha um.
Os limites do alto-falante (*Manter Randomizar e Ajustar dentro do que é seguro para os alto-falantes em uso*), *Manter os graves seguros quando nenhum alto-falante for adicionado* e cada bloqueio por alto-falante também começam desativados.

## Baixar e executar

### Windows 10 / 11 (64-bit)
1. Baixe **`aGoldenNoise.exe`** da [última versão](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Execute-o. Nada para instalar.
3. O arquivo não é assinado digitalmente (isso custa dinheiro a cada ano), então o Windows pode exibir *"O Windows protegeu seu computador"*: clique em **Mais informações → Executar de qualquer forma**. Para ter certeza de que o arquivo foi realmente construído a partir deste código, veja [Verificando por conta própria](#checking-it-yourself).

### Linux (64-bit)
1. Baixe **`aGoldenNoise.AppImage`** da [última versão](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Torne-o executável: clique com o botão direito → Propriedades → *Permitir executar o arquivo como programa*, ou `chmod +x aGoldenNoise.AppImage`.
3. Abra-o. Nada para instalar, sem necessidade de direitos de administrador. Se não abrir, inicie-o a partir de um terminal para ver o motivo; alguns sistemas precisam do FUSE 2 para AppImages (Ubuntu 24.04 ou mais recente: `sudo apt install libfuse2t64`).

### Android 8 ou mais recente
1. Baixe **`aGoldenNoise.apk`** da [última versão](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) no seu telefone.
2. Abra-o e permita que seu navegador instale aplicativos quando o Android solicitar.
3. Instale. As atualizações vêm apenas deste repositório.

Ou instale a partir do [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala e atualiza todos os aplicativos aGolden.

O .exe e o AppImage são executados de qualquer pasta que você os colocar, e você pode movê-los a qualquer momento: o que o aplicativo mantém está em
sua própria pasta (veja [Onde ele guarda as coisas](#where-it-keeps-things)), nunca ao lado dele.

## Onde ele guarda as coisas

- **Windows:** tudo que o app guarda fica em uma pasta da sua conta Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (suas configurações, histórico, favoritos, seus alto-falantes, sua chave Claude se você adicionar uma) e, se o app precisar de um programa auxiliar, `bin` (verificado com seu
  SHA-256 antes de cada inicialização; nada é executado de uma pasta temporária). Somente sua conta pode abri-la, então cada conta
  em um PC compartilhado tem a sua própria.
- **Linux:** o mesmo, em `~/aGolden/aGoldenNoise`.
- **Android:** configurações e chaves ficam dentro do app; um arquivo de ruído vai para onde você o salva.
- **O .exe (ou AppImage) pode ficar em qualquer pasta** e você pode movê-lo a qualquer momento: nada depende de onde ele está. Ele nunca
  se move sozinho.
- **Vindo de uma versão anterior:** suas configurações são movidas para cá uma vez de `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  a pasta antiga é removida somente após a cópia ser verificada. Uma pasta de arquivos que uma versão anterior usava e que ainda contém
  arquivos continua sendo usada (nada se move sozinho).
- **Chaves (sua chave Claude API) são mantidas criptografadas:** no Windows com a própria proteção do Windows para sua conta (DPAPI), no Linux no
  keyring do sistema (sem um keyring: apenas enquanto o app está em execução, então você a insere novamente na próxima vez), no Android no Android Keystore.
  Uma chave de uma versão anterior mantida em texto simples é criptografada na primeira vez que é lida.
- **Arquivos de ruído** vão para onde você os salva (ele sugere sua pasta Música).

## O que ele afeta no seu PC

### Windows
| | |
|---|---|
| **Reads** | Nada fora de suas próprias configurações. |
| **Notes from aGoldenHub** | Enquanto o app está rodando, ele verifica a cada dois segundos dois pequenos arquivos de anotação em sua própria pasta `Settings`: `quit.txt`, deixado por [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de atualizar, desinstalar ou fechar o app, ou por uma segunda cópia deste app quando você escolhe **Forçar fechamento** (a cópia aberta então fecha da maneira normal), e `raise.txt`, deixado por aGoldenHub quando você clica no app lá enquanto ele já está aberto (ele vem para a frente). O app exclui a anotação e não lê nada dela; ele também exclui uma anotação restante quando inicia. Nada é enviado online. |
| **Writes** | O arquivo de ruído onde você o salva (o Windows sugere sua pasta Música), e `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (configurações, histórico, favoritos, seus alto-falantes, sua chave Claude se você adicionar uma, criptografada). |
| **Changes to Windows** | Apenas se você ativar *Iniciar com o Windows*: uma entrada na lista de inicialização do seu usuário (Gerenciador de Tarefas → Aplicativos de inicialização), removida quando você desativá-lo. |
| **Administrator rights** | Nunca solicitado. |

### Linux
| | |
|---|---|
| **Reads** | Nada fora de suas próprias configurações. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (configurações, histórico, favoritos, seus alto-falantes, sua chave Claude se você adicionar uma, criptografado) e o arquivo de ruído onde você o salva (sugere sua pasta Música). Durante uma atualização que você escolheu instalar: o novo `.AppImage` é baixado ao lado do que você está executando e o substitui. |
| **Changes to your system** | Apenas se você ativar *Iniciar quando eu fizer login*: um arquivo em `~/.config/autostart`, removido quando você desativar. |
| **Administrator rights** | Nunca solicitado. |

### Android
| | |
|---|---|
| **Lê** | Nada fora de suas próprias configurações. |
| **Escreve** | O arquivo de ruído onde você o salva e seu próprio armazenamento privado. |
| **Permissões** | Internet (verificações de atualização e pesquisa do alto-falante); instalar suas próprias atualizações (o Android pergunta). |

## O que ele envia pela internet

**Por si só:** nada. Ele só verifica se há atualizações quando você pressiona *Verificar atualizações* (Windows e Linux) ou arrasta para baixo (Android), ou toda vez que ele abre se você ativar *Verificar atualizações quando o aplicativo abrir*. Ele nunca instala sozinho: você pressiona Atualizar, a menos que ative *Instalar imediatamente quando eu pressionar Verificar atualizações* (então uma verificação que você inicia instala o que encontra).

- **No Windows,** o corretor ortográfico integrado está desativado, então nenhum dicionário de ortografia é baixado quando o aplicativo abre.

Tudo o mais acontece apenas quando você usa o recurso:

- **Verificações de atualização:** `github.com`: onde o endereço de "lançamento mais recente" deste repositório aponta (ou seja, a versão mais recente) e o link de download simples do arquivo quando você atualiza. O GitHub não conta nenhum dos dois para seu limite de hora em hora; se algum dia disser "muitos", o aplicativo informa a você o horário para tentar novamente.
- **Pesquisar especificações (opcional):** a marca / modelo do alto-falante que você digitou para `api.anthropic.com` (com a pesquisa na web do Claude) e sua própria chave de API do Claude.

- **O cartão e a barra aGoldenHub** (Configurações → aGoldenHub): o cartão mostra um dos outros aplicativos aGolden públicos, com um link para [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar a barra aGoldenHub na parte inferior do aplicativo** (desativado por padrão) adiciona uma barra que percorre eles. Ambos são links simples: nada é carregado ou enviado até que você clique em um.

Esta é a lista completa de endereços no código. Não há conta, sem anúncios, sem análises e sem servidor de registro. Uma chave de API do Claude, se você adicionar uma, permanece em seu dispositivo e vai apenas para `api.anthropic.com` (cada resposta custa alguns centavos em sua própria conta do Console Claude).

## Pop-ups e janelas de comando

Toda pergunta e mensagem é uma pop-up própria do app, com sua própria aparência. Uma janela de comando aparece apenas em dois casos, e uma pop-up interna avisa antes, explicando o que faz: durante a instalação de uma atualização (**Atualizar para v…**, **Forçar atualização** ou **Instalar agora ao pressionar Verificar atualizações**: o prompt de comando do Windows aguarda o fechamento do app, coloca a nova versão no lugar do .exe antigo, abre o app novamente e fecha a si mesmo) e para **Restaurar o app** / **Desinstalar** na Zona de Perigo (ele finaliza o trabalho assim que o app for fechado).

**Forçar fechamento** (oferecido ao abrir uma segunda cópia enquanto uma já está aberta): se a cópia aberta estiver rodando como administrador e o Windows se recusar a fechá-la, uma pop-up informa isso e pergunta primeiro. Somente após **Sim** o app inicia o Windows PowerShell uma vez, sem janela, para pedir ao Windows direitos de administrador (o Windows exibe sua própria pergunta) e fecha essa cópia; nada mais é executado. **Não** deixa tudo como está.

A pergunta **Sair…?** (exibida quando **Perguntar antes de sair** está ativada) tem uma caixa **Não perguntar novamente**: marcar essa caixa e pressionar **Sair** desativa **Perguntar antes de sair**, e as Configurações a reativam. Nenhuma outra pop-up tem essa caixa; a Zona de Perigo e qualquer coisa que mova ou exclua arquivos perguntam a cada vez.

## Verificando por si mesmo

- **O código:** tudo que o app executa está neste repositório (`desktop/` e `web/` para Windows e Linux, `android/` para Android).
- **Construído pelo GitHub:** cada lançamento é feito pelo GitHub Actions a partir deste código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), nas próprias máquinas do GitHub; nada é enviado manualmente. Cada lançamento nomeia o commit e vincula ao build exato.
- **Atestações assinadas:** o GitHub assina um registro de qual build gerou cada arquivo. Com o [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 e VirusTotal:** cada lançamento lista o SHA-256 de cada arquivo e vincula a sua análise no VirusTotal (aproximadamente 70 mecanismos antivírus).
- **Sem servidor de logs:** o aplicativo não possui endereço para enviar logs ou relatórios.
- **A chave de assinatura do Android** pertence apenas às edições públicas do aGolden; o nome do seu certificado não identifica nenhuma pessoa (`CN=aGolden public edition`).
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

## Removing it

> ⚠️ **Reset the app** e **Uninstall** não podem ser desfeitos: eles excluem seu histórico, favoritos, alto-falantes salvos, sua chave Claude e suas configurações. **Arquivos que você salvou permanecem** a menos que você marque a caixa abaixo.

**No app:** Configurações → **Zona de Perigo** (vermelho escuro, recolhido até que você o abra). Pressione um botão 3 vezes, então o app
pergunta mais uma vez e mostra exatamente o que vai e o que permanece; nada acontece a menos que você diga Sim.

- **Reset the app** esvazia sua pasta `Settings` e a abre novamente.
- **Uninstall** remove suas pastas `Settings` e `bin`, seus atalhos e ao iniciar com Windows (Linux: ao fazer login), então informa
  onde o .exe está (ele também é excluído apenas quando estiver dentro da pasta do app; caso contrário, exclua-o você mesmo).
  **Arquivos de ruído que você criou permanecem**, a menos que você marque **Também excluir meus arquivos salvos (N arquivos, X MB)** (desmarcado por padrão). Uma pasta que
  você escolheu permanece sempre. A pasta do app só é excluída se não houver nada nela.

**Manualmente:**

**Windows:** Feche-o (também da bandeja) e exclua `aGoldenNoise.exe` onde quer que você o tenha colocado, então `C:\Users\<you>\aGolden\aGoldenNoise`
(sua pasta `Files` contém o que você salvou: mantenha-a se quiser). Se você ativou *Iniciar com Windows*, desative-o primeiro.

**Linux:** Feche-o (também da bandeja) e exclua `aGoldenNoise.AppImage`, então `~/aGolden/aGoldenNoise`. Se você ativou *Iniciar ao fazer login*,
desative-o primeiro (ou exclua seu arquivo em `~/.config/autostart`). Uma chave mantida no seu gerenciador de chaves do sistema permanece lá até que você a remova
com o app de gerenciamento de chaves da sua área de trabalho.

**Android:** Configurações → Zona de Perigo → **Uninstall** (com a mesma caixa: quando marcada, seus arquivos salvos em
`Documents/aGoldenApps/aGoldenNoise` são excluídos imediatamente, mesmo que você então cancele a desinstalação do próprio Android), ou desinstale-o
como qualquer app (pressione e segure seu ícone → Desinstalar): suas configurações e chaves são excluídas com ele; arquivos que você salvou em
`Documents/aGoldenApps/aGoldenNoise` permanecem.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 8 ou mais recente.
- Arquivos WAV longos são muito grandes (centenas de MB por hora); MP3 é muito menor.
- A codificação MP3 usa lamejs (LGPL, veja `web/lamejs-LICENSE.txt`).
- Um projeto hobby, fornecido como está, sem garantia.
- Encontrou um bug? [Abrir uma issue](../../issues/new/choose) (mantenha detalhes pessoais fora dele). Um problema de segurança? Veja [SECURITY.md](.github/SECURITY.md).

## O que mudou

Veja [CHANGELOG.md](CHANGELOG.md). Cada lançamento também lista os arquivos alterados desde o anterior, com um link para a comparação linha a linha.

## Licence

[MIT](LICENSE).

## About

Cria um único arquivo longo de ruído marrom, rosa ou branco que entra em loop sem interrupção ou clique, no Windows, Linux e Android. Sem conta, sem rastreamento.
