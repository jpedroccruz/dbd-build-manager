# 🔪 DBD Build Manager

Um gerenciador de *builds* (conjuntos de vantagens, itens, complementos) desenvolvido para jogadores de **Dead by Daylight** organizarem, testarem e compartilharem suas estratégias para Sobreviventes e Assassinos.

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.java.net/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

---

## 📋 Índice

* [Sobre o Projeto](#-sobre-o-projeto)
* [Funcionalidades](#-funcionalidades)
* [Arquitetura](#-arquitetura)
* [Pré-requisitos](#-pr%C3%A9-requisitos)
* [Instalação e Execução](#-instala%C3%A7%C3%A3o-e-execu%C3%A7%C3%A3o)
* [Estrutura do Projeto](#-estrutura-do-projeto)
* [Como os Dados São Armazenados](#-como-os-dados-são-armazenados)
* [Uso de Inteligência Artificial](#-uso-de-inteligência-artificial)
* [Contribuição](#-contribuicao)
* [Licença](#-licen%C3%A7a)

---

## 📖 Sobre o Projeto

No **Dead by Daylight**, a combinação certa de *Perks* (Vantagens), itens e complementos define o estilo de jogo e aumenta as chances de sobrevivência ou de sacrifício. Como o jogo possui centenas de opções e espaços limitados de predefinições (*presets*), o **DBD Build Manager** nasce para resolver esse problema, permitindo salvar infinitas combinações personalizadas, categorizá-las por personagem ou estilo de jogo (ex: *Gen Rush*, *Stealth*, *Anti-Loop*, *Aura Reading*) e acessá-las rapidamente.

O aplicativo foi construído como um desktop Java Swing, usando arquivos de texto como banco de dados local, o que torna a aplicação leve e não depende de serviços externos ou bancos de dados configurados.

---

## ✨ Funcionalidades

* **Criação de Builds Personalizadas:** Monte combinações completas (até 4 Perks, Item/Poder e 2 Add-ons) para Killers e Survivors.
* **Separação por Papel:** Suporte dedicado para **Sobreviventes** (*Survivors*) e **Assassinos** (*Killers*).
* **Filtros por Tipo:** Alterne entre *Killers*/*Survivors* (e seus respectivos *perks*/add-ons) nas telas de listagem.
* **Categorização e Tags:** Organize suas *builds* por foco estratégico (ex: *Chase*, *Altruísmo*, *Controle de Mapa*).
* **Gerenciamento de Personagens:** Cadastro e consulta de Killers e Survivors com atributos (dificuldade, velocidade, capítulo, se é DLC).
* **Gerenciamento de Poderes:** Cadastro de Powers (Poderes dos Killers) com respectivos Addons.
* **Gerenciamento de Itens:** Cadastro de Items com Addons e itens-Addon combinados.
* **Interface Intuitiva:** Navegação por abas laterais para acessar rapidamente cada categoria.

---

## 🏗 Arquitetura

O projeto segue o padrão **DAO (Data Access Object)** com separação de camadas:

| Camada | Descrição |
|--------|-----------|
| **View** | Interface gráfica com Swing (`src/view/`) |
| **Service** | Lógica de negócio (`src/service/`) |
| **DAO** | Acesso a dados em arquivos de texto (`src/dao/`) |
| **Model** | Classes de domínio (`src/model/`) |
| **Util** | Classes auxiliares (`src/util/`) |

### Padrões Utilizados

* **DAO Pattern:** Abstração do acesso a dados, permitindo troca futura de armazenamento (SQL, JSON, etc.).
* **Factory Pattern:** `DaoFactory` cria instâncias de `TxtFileDaoFactory` para leitura/gravação em arquivos de texto.
* **Camada de Model:** Entidades (`Killer`, `Survivor`, `Perk`, `Item`, `Power`) com validações de negócio (ex: máximo de 4 perks por build).
* **Tratamento de Erros:** As operações de I/O das DAOs passam pelo `DbWrapper` (`util/`), que registra a falha e relança como `RuntimeException`; regras de negócio violadas lançam `BusinessException` (`util/exceptions/`), capturada nas views para exibir mensagens ao usuário.

---

## ⚙️ Pré-requisitos

Antes de começar, certifique-se de ter instalado em sua máquina:

* [Java JDK 17+](https://adoptium.net/) — Necessário para compilar e executar o aplicativo.
* [Git](https://git-scm.com/) — Para clonar o repositório.

---

## 🚀 Instalação e Execução

Siga os passos abaixo para rodar o projeto localmente:

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/dbd-build-manager.git
```

### 2. Acesse a pasta do projeto

```bash
cd dbd-build-manager
```

### 3. Compile e execute

Como é um projeto Java Swing puro, não há dependências externas (NPM/Maven). Você pode:

**Opção A: Usando a linha de comando**

```bash
# Compilar (o Main.java referencia as demais classes via sourcepath)
javac -sourcepath src -d bin src/app/Main.java

# Executar (a partir da raiz do projeto, onde fica a pasta data/)
java -cp bin app.Main
```

**Opção B: Usando um IDE (IntelliJ IDEA, Eclipse, VS Code)**

1. Abra o projeto na sua IDE favorita.
2. Execute a classe `src/app/Main.java`.
3. A aplicação será aberta em uma janela desktop.

---

## 📂 Estrutura do Projeto

```text
dbd-build-manager/
├── data/                      # Arquivos de banco de dados em texto (gerados pelo script)
│   ├── killer.txt
│   ├── killer_build.txt
│   ├── survivor.txt
│   └── ... (outros arquivos de texto)
├── docs/                      # Documentação adicional
│   ├── uml/
│   │   ├── dbd_build_manager-classes_diagram.png
│   │   └── dbd_build_manager-use_case_diagram.png
│   └── db/
│       └── dbd.png
├── src/                       # Código-fonte Java
│   ├── app/                   # Ponto de entrada (Main) — monta DAOs, services e abre a MainView
│   ├── dao/                   # Interfaces dos Data Access Objects
│   │   ├── txtfile/           # Implementações de persistência em arquivos de texto
│   │   └── DaoFactory.java    # Factory das DAOs
│   ├── model/                 # Classes de domínio (entidades)
│   │   ├── base/              # Classes base (Character, Perk, Addon, Build)
│   │   ├── enums/             # Enums (Difficulty, Rarity)
│   │   ├── Item.java
│   │   ├── Killer.java
│   │   ├── KillerBuild.java
│   │   ├── KillerPerk.java
│   │   ├── Power.java
│   │   ├── PowerAddon.java
│   │   ├── Survivor.java
│   │   ├── SurvivorBuild.java
│   │   └── SurvivorPerk.java
│   ├── service/               # Lógica de negócio e validações entre entidades
│   ├── view/                  # Componentes da interface Swing
│   └── util/                  # Classes auxiliares
│       ├── exceptions/        # BusinessException
│       ├── DbWrapper.java     # Wrapper de I/O das DAOs
│       └── TxtFileUtil.java   # Escape de texto para o formato |
├── .project                   # Configuração do Eclipse/IDE
├── .gitignore
└── README.md                  # Este arquivo
```

---

## 🗄 Como os Dados São Armazenados

O projeto usa **arquivos de texto** como banco de dados local. Cada arquivo tem uma **linha de cabeçalho** (ignorada na leitura) seguida de um registro por linha, com campos separados por `|` (pipe). Os arquivos ficam em `data/`:

| Arquivo | Descrição |
|---------|-----------|
| `killer.txt` | Killers (id, nome, descrição, lore, capítulo, DLC, dificuldade, velocidade, power) |
| `survivor.txt` | Survivors (id, nome, descrição, lore, capítulo, DLC) |
| `power.txt` | Powers dos Killers (id, nome, descrição, cooldown, killer_id) |
| `power_addon.txt` | Add-ons de Power (id, nome, descrição, raridade, power_id) |
| `item.txt` | Itens (id, nome, descrição, cargas, raridade) |
| `item_addon.txt` | Add-ons de Item (id, nome, descrição, raridade) |
| `item-item_addon.txt` | Relação Item ↔ Add-on de Item |
| `killer_perk.txt` | Perks de Killer (id, nome, descrição, killer_id) |
| `survivor_perk.txt` | Perks de Survivor (id, nome, descrição, survivor_id) |
| `killer_build.txt` | Builds de Killer (id, título, descrição, killer_id) |
| `killer_build-perk.txt` | Relação Build de Killer ↔ Perk |
| `killer_build-addon.txt` | Relação Build de Killer ↔ Add-on de Power |
| `survivor_build.txt` | Builds de Survivor (id, título, descrição, survivor_id, item_id) |
| `survivor_build-perk.txt` | Relação Build de Survivor ↔ Perk |
| `survivor_build-addon.txt` | Relação Build de Survivor ↔ Add-on de Item |

### Formato dos Arquivos

A primeira linha é o cabeçalho e as demais seguem o padrão `campo1|campo2|campo3|...`. Exemplo de `killer.txt`:

```text
id|name|description|lore|chapter|isDLCCharacter|difficulty|speed|powerId|
1|The Knight|Nightmare with a longsword...|Tarhos Kovacs joined the Guardia Compagnia...|Forged in Fog|false|MODERATE|4.6|1|
```

Campos de texto livres (nome, descrição, lore etc.) são "escapados" antes de gravar: quebras de linha viram espaço e `|` é substituído por `/` (ver `util/TxtFileUtil`).

O script `data/generateTxtFiles.sh` recria os arquivos vazios (com cabeçalho) caso você queira começar do zero.

---

## 🤖 Uso de Inteligência Artificial

Este projeto foi desenvolvido com auxílio de ferramentas de IA generativa, de forma **supervisionada e transparente**. O auxílio incluiu:

* **Interface gráfica (Java Swing)** — construção e ajustes das telas (`view/`), tratadas como camada de suporte, pois não são o foco acadêmico do trabalho;
* **Revisão e correção de código** — identificação e correção de inconsistências na camada de persistência (propagação de retorno das operações de I/O e ordem das operações entre arquivos de dados e de relação);
* **Refatorações assistidas** — organização de camadas, extração de classes utilitárias e padronização de exceções;
* **Documentação e infraestrutura** — README, LICENSE e cabeçalhos dos arquivos de banco de dados.

O **foco do trabalho** é de domínio pleno do autor e concentra o aprendizado da disciplina: o padrão **DAO** (interfaces `dao/` que abstraem o acesso a dados e permitem trocar a implementação de armazenamento) e a **criação/abstração das entidades** em POO (herança e classes base em `model/base/`, enums, encapsulamento com validação nos setters e relacionamentos entre entidades nos *services*). A camada de persistência e o modelo de entidades foram revisados, compilados e testados pelo autor.

---

## 🤝 Contribuição

Contribuições são sempre bem-vindas! Se você quiser adicionar novas *perks* de atualizações recentes do jogo, melhorar a interface ou corrigir bugs:

1. Faça um *Fork* do projeto.
2. Crie uma *Branch* para sua modificação (`git checkout -b feature/NovaFuncionalidade`).
3. Faça o *Commit* das suas alterações (`git commit -m 'Adiciona nova funcionalidade'`).
4. Faça o *Push* para a *Branch* (`git push origin feature/NovaFuncionalidade`).
5. Abra um **Pull Request**.

### Tipos de contribuições desejadas:

* Adicionar Killers/Survivors das atualizações mais recentes do jogo.
* Adicionar novos Perks, Itens e Powers.
* Melhorar a interface gráfica.
* Adicionar novos filtros de busca.
* Melhorar a persistência de dados (migração para JSON/SQLite, se desejado).

---

## 📝 Licença

Este projeto está sob a licença MIT. Consulte o arquivo `LICENSE` para mais detalhes.

---

## ⚠️ Aviso Legal

Dead by Daylight é uma marca registrada da Behaviour Interactive Inc. Este projeto é feito de fã para fã e não possui vínculo oficial com a desenvolvedora.

---

*Última atualização: dezembro 2026*
