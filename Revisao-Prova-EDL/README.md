# Revisão para a prova de Estrutura de Dados Lineares

**Aaron Guerra Goldberg — TADS / IFRN — 2026.2**

Resoluções da apostila de árvores binárias e filas de prioridade. O projeto é independente das outras atividades do repositório e segue o padrão Java do professor André Almeida (`edl20262sala-main`): a estrutura fica em uma classe própria, enquanto a aplicação importa seus métodos e resolve a questão no `main`.

## Organização

```text
Revisao-Prova-EDL/
├── pom.xml
├── README.md
├── docs/
│   └── resolucoes.md
├── exemplos/
│   ├── versao.in / versao.out
│   ├── oficina.in / oficina.out
│   ├── impressora.in / impressora.out
│   └── monitoria.in / monitoria.out
├── tests/
│   └── testar.py
└── src/main/java/br/com/edl20262/
    ├── estruturas/
    │   ├── ArvoreBinaria.java
    │   ├── ArvoreCaminhos.java
    │   ├── ArvoreEquipamentos.java
    │   └── Heap.java
    └── aplicacoes/
        ├── versionador/VersionadorAPP.java
        ├── oficina/OficinaAPP.java
        ├── trabalhos/ImpressoraAPP.java e Trabalho.java
        ├── monitoria/MonitoriaAPP.java e Candidato.java
        ├── equipamentos/EquipamentosAPP.java
        ├── caminho/CaminhoAPP.java
        └── revisao/
            ├── ArvoreRevisaoAPP.java
            ├── HeapRevisaoAPP.java
            └── UniaoAPP.java
```

## Questões práticas do AVA

| Questão | Estrutura | Aplicação | Exemplo |
|---|---|---|---|
| Escolha de uma versão compatível | ArvoreBinaria | [VersionadorAPP](src/main/java/br/com/edl20262/aplicacoes/versionador/VersionadorAPP.java) | [Entrada](exemplos/versao.in) / [Saída](exemplos/versao.out) |
| Ajuste de peça de reposição | ArvoreBinaria | [OficinaAPP](src/main/java/br/com/edl20262/aplicacoes/oficina/OficinaAPP.java) | [Entrada](exemplos/oficina.in) / [Saída](exemplos/oficina.out) |
| Impressora de trabalhos rápidos | Heap | [ImpressoraAPP](src/main/java/br/com/edl20262/aplicacoes/trabalhos/ImpressoraAPP.java) | [Entrada](exemplos/impressora.in) / [Saída](exemplos/impressora.out) |
| Seleção de bolsas de monitoria | Heap | [MonitoriaAPP](src/main/java/br/com/edl20262/aplicacoes/monitoria/MonitoriaAPP.java) | [Entrada](exemplos/monitoria.in) / [Saída](exemplos/monitoria.out) |

As explicações, enunciados resumidos e 24 respostas de fixação estão no [gabarito](docs/resolucoes.md).

## Executar no GitHub Codespaces

Requisitos: JDK 11 ou superior; Maven opcional.

```bash
cd Revisao-Prova-EDL
mkdir -p out
javac -d out $(find src/main/java -name '*.java')
java -cp out br.com.edl20262.aplicacoes.versionador.VersionadorAPP < exemplos/versao.in
java -cp out br.com.edl20262.aplicacoes.oficina.OficinaAPP < exemplos/oficina.in
java -cp out br.com.edl20262.aplicacoes.trabalhos.ImpressoraAPP < exemplos/impressora.in
java -cp out br.com.edl20262.aplicacoes.monitoria.MonitoriaAPP < exemplos/monitoria.in
```

Aplicações extras (não precisam de entrada):

```bash
java -cp out br.com.edl20262.aplicacoes.equipamentos.EquipamentosAPP
java -cp out br.com.edl20262.aplicacoes.caminho.CaminhoAPP
java -cp out br.com.edl20262.aplicacoes.revisao.ArvoreRevisaoAPP
java -cp out br.com.edl20262.aplicacoes.revisao.HeapRevisaoAPP
java -cp out br.com.edl20262.aplicacoes.revisao.UniaoAPP
```

### Alternativa Maven

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=br.com.edl20262.aplicacoes.versionador.VersionadorAPP < exemplos/versao.in
```

Substitua o nome completo da classe para executar as demais.

### Windows (PowerShell)

```powershell
cd Revisao-Prova-EDL
$files = Get-ChildItem src/main/java -Recurse -Filter *.java
javac -d out $files.FullName
Get-Content exemplos/oficina.in | java -cp out br.com.edl20262.aplicacoes.oficina.OficinaAPP
```

## Testes

Depois da compilação com javac, execute `python3 tests/testar.py`. Se tiver compilado com Maven, use `python3 tests/testar.py target/classes`. O script compara 15 saídas, incluindo os quatro exemplos do AVA, empates, duplicatas e casos vazios, além das demonstrações extras.

## Origem das estruturas

`Heap.java` foi mantido integralmente como fornecido por André Almeida no projeto de sala. `ArvoreBinaria.java` foi adaptada para corrigir a busca de versões (igualdade e ausência), adicionar teto e selecionar o valor mais próximo. As demais classes são aplicações e extensões didáticas. Licença Apache 2.0 do projeto de origem incluída.
