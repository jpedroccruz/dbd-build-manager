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
* [Como os Dados São Armazenados](#-como-os-dados-s%C3%A3o-armazenados)
* [Contribuição](#-contribuicao)
* [Licença](#-licen%C3%A7a)

---

## 📖 Sobre o Projeto

No **Dead by Daylight**, a combinação certa de *Perks* (Vantagens), itens e complementos define o estilo de jogo e aumenta as chances de sobrevivência ou de sacrifício. Como o jogo possui centenas de opções e espaços limitados de predefinições (*presets*), o **DBD Build Manager** nasce para resolver esse problema, permitindo salvar infinitas combinações personalizadas, categorizá-las por personagem ou estilo de jogo (ex: *Gen Rush*, *Stealth*, *Anti-Loop*, *Aura Reading*) e acessá-las rapidamente.

O aplicativo foi construído como um desktop Java Swing, usando arquivos de texto como banco de dados local, o que torna a aplicação leve e não depende de serviços externos ou bancos de dados configurados.

---

## ✨ Funcionalidades

* **Criação de Builds Personalizadas:** Monte combinações completas (4 Perks, Item/Poder, 2 Add-ons e 1 Oferenda) para Killers e Survivors.
* **Separação por Papel:** Suporte dedicado para **Sobreviventes** (*Survivors*) e **Assassinos** (*Killers*).
* **Sistema de Busca e Filtros:** Encontre rapidamente *perks*, *killers* ou *survivors* por nome, categoria ou palavras-chave na descrição.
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
* **Camada de Model:** Entidades (`Killer`, `Survivor`, `Perk`, `Item`, `Power`) com validações de negócio (ex: máximo de 3 perks por Killer).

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
# Compilar (o main.java referencia as demais classes via sourcepath)
javac -sourcepath src -d bin src/main.java

# Executar
java -cp bin main
```

**Opção B: Usando um IDE (IntelliJ IDEA, Eclipse, VS Code)**

1. Abra o projeto na sua IDE favorita.
2. Execute a classe `src/main.java` (ou `main.MainView`).
3. A aplicação será aberta em uma janela desktop.

---

## 📂 Estrutura do Projeto

```text
dbd-build-manager/
├── data/                      # Arquivos de banco de dados em texto
│   ├── killer.txt
│   ├── killer_build.txt
│   ├── survivor.txt
│   └── ... (outros arquivos de texto)
├── docs/                      # Documentação adicional
│   ├── dbd.png
│   ├── uml/
│   │   ├── dbd_build_manager-classes_diagram.png
│   │   └── dbd_build_manager-use_case_diagram.png
│   └── db/
│       └── dbd.png
├── src/                       # Código-fonte Java
│   ├── dao/                   # Data Access Objects
│   │   ├── txtfile/           # Implementações específicas de TxtFileDao
│   │   └── ...
│   ├── model/                 # Classes de domínio (entidades)
│   │   ├── base/              # Classe base Character
│   │   ├── enums/             # Enums (Difficulty, etc.)
│   │   ├── Item.java
│   │   ├── Killer.java
│   │   ├── KillerBuild.java
│   │   ├── KillerPerk.java
│   │   ├── Power.java
│   │   ├── PowerAddon.java
│   │   ├── Survivor.java
│   │   ├── SurvivorBuild.java
│   │   ├── SurvivorPerk.java
│   │   └── ...
│   ├── service/               # Lógica de negócio
│   ├── view/                  # Componentes da interface Swing
│   └── util/                  # Classes auxiliares (ErrorHandler, TxtFileUtil, etc.)
├── .project                   # Configuração do Eclipse/IDE
├── .gitignore
└── README.md                  # Este arquivo
```

---

## 🗄 Como os Dados São Armazenados

O projeto usa **arquivos de texto** como banco de dados local. Cada linha representa um registro com campos separados por `|` (pipe). Os arquivos estão localizados em `data/` e seguem este padrão:

| Arquivo | Descrição |
|---------|-----------|
| `killer.txt` | Dados de Killers (id, nome, descrição, capítulo, dificuldade, velocidade, etc.) |
| `survivor.txt` | Dados de Survivors |
| `perk.txt` | Perks (Killer e Survivor) |
| `item.txt` | Itens |
| `power.txt` | Powers dos Killers |
| `killer_build.txt` | Builds de Killers (relação entre killers e perks/addons) |
| `survivor_build.txt` | Builds de Survivors |
| `killer_build-perk.txt` | Relação Killer ↔ Perk |
| `killer_build-addon.txt` | Relação Killer ↔ Addon |
| `survivor_build-perk.txt` | Relação Survivor ↔ Perk |
| `survivor_build-addon.txt` | Relação Survivor ↔ Addon |
| `item-addon.txt` | Addons de Items |
| `power-addon.txt` | Addons de Powers |

### Formato dos Arquivos

Cada linha segue o padrão `campo1|campo2|campo3|...`. Exemplo de `killer.txt`:

```text
id|name|description|lore|chapter|isDLCCharacter|difficulty|speed|powerId|
1|The Knight|Nightmare with a longsword...|Tarhos Kovacs joined the Guardia Compagnia...|Forged in Fog|false|MODERATE|4.6|1|
```

Os scripts de geração estão em `data/generateTxtFiles.sh`.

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
