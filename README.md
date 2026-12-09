# 🤖 Oficina de Androides — DCC025 (Orientação a Objetos)

Sistema desenvolvido em Java puro (JDK padrão) para o gerenciamento completo de uma oficina de manutenção, treinamento, diagnóstico, competições e controle de estoque de androides, como trabalho prático da disciplina **DCC025 — Orientação a Objetos** (Departamento de Ciência da Computação — UFJF).

---

## 📋 Sobre o Projeto

A aplicação simula a rotina operacional de uma oficina especializada em seis modelos distintos de androides (**Falcão**, **Falcão Orbital**, **Holo**, **Sentinela**, **Nautilus** e **Titã**). O sistema controla atributos dinâmicos (nível, experiência, bateria, lubrificação, estabilidade e integridade), passagem de tempo por turnos, desgaste natural, atualização automática de firmware, habilidades especiais e persistência de dados via arquivos CSV.

### ✨ Principais Funcionalidades
* **Gestão de Frota:** Cadastro manual, listagem detalhada, consulta de estado atual, busca por nome e remoção de androides.
* **Atividades Operacionais:** Treino no circuito, mapeamento de setor, diagnóstico completo, recarga de bateria, lubrificação com insumos específicos e disputa de competições.
* **Habilidades Especiais:** Execução polimórfica de habilidades exclusivas por modelo (`voar`, `projetarHolograma`, `submergir`, `executarAutoReparo` e `aprenderPorReforco` com controle de faixa de nível).
* **Controle de Tempo e Turnos:** Relógio discreto gerenciado pela `Oficina`, onde cada 5 atividades válidas avançam 1 turno e aplicam desgaste natural específico de cada modelo.
* **Almoxarifado e Compatibilidade:** Controle de estoque de 7 tipos de insumos, reposição automática para itens abaixo do limite mínimo e validação estrita de compatibilidade por modelo.
* **Importação e Exportação CSV:** Leitura resiliente de arquivos de entrada (ignorando linhas inválidas sem interromper o sistema) e geração de relatórios históricos na pasta `saida/` sem sobrescrita.
* **Estatísticas Globais:** Indicadores em tempo real sobre a frota ativa/desativada, distribuição por modelo, maior/menor nível e estado do estoque.

---

## 🏗️ Arquitetura e Pacotes

O projeto foi modularizado seguindo os princípios de **Programação Orientada a Objetos** e **S.O.L.I.D.** (SRP, OCP, LSP e ISP):

```text
├── dados/                  # Arquivos CSV iniciais (androides.csv e estoque.csv)
├── docs/
│   ├── adr/                # Architectural Decision Records (ADR 0001 a 0006)
│   └── AUTORIA.md          # Divisão de responsabilidades e autoria da dupla
├── saida/                  # Relatórios CSV exportados pelo sistema
└── src/main/java/br/ufjf/dcc/
    ├── almoxarifado/       # Controle de estoque (Almoxarifado) e catálogo (Insumo)
    ├── androide/           # Classe abstrata Androide e subclasses concretas dos modelos
    ├── enums/              # Enumeradores de estado (Integridade, Bateria, Lubrificação, Estabilidade)
    ├── excecao/            # Hierarquia de exceções de domínio (OficinaException e especializações)
    ├── habilidade/         # Interfaces segregadas de habilidades especiais
    ├── io/                 # Leitura/validação (LeitorCSV) e exportação (EscritorCSV)
    ├── oficina/            # Núcleo de regras de negócio, frota e turnos (Oficina)
    └── ui/                 # Ponto de entrada (Main) e interface interativa de console (MenuConsole)
```

---

## 🚀 Como Executar

### Pré-requisitos
* **Java Development Kit (JDK) 17** ou superior instalado (sem dependências externas).

### Compilação e Execução via Terminal
Na raiz do projeto, execute:

```bash
# 1. Compilar todas as classes
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")

# 2. Executar a aplicação
java -cp out br.ufjf.dcc.ui.Main
```

*(Caso utilize o **NetBeans** ou outra IDE, basta abrir o projeto e executar a classe `br.ufjf.dcc.ui.Main`.)*

---

## 📄 Documentação Complementar

* **Diagrama de Classes UML:** Disponível na raiz do repositório/entrega, detalhando pacotes, visibilidades (`+`, `-`, `#`), herança, realização de interfaces, composição, agregação e dependências.
* **Decisões Arquiteturais (ADRs):** Registradas em `docs/adr/`, justificando as escolhas de modelagem, alternativas descartadas e consequências.

---

## 👥 Autores

* **Murilo de Paiva Cazarim** — Matrícula `202565074AC`
* **Miguel Ríspoli de Oliveira de Freitas** — Matrícula `202565072AC`

*Disciplina: DCC025 — Orientação a Objetos | Prof. Marcelo de Oliveira Costa Machado — UFJF*
