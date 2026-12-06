# ADR 0004 Arquivos CSV

Status: Aceita
Data: 2026-12-05
Autor principal: Miguel Ríspoli de Oliveira de Freitas (202565072AC)
Revisor: Murilo de Paiva Cazarim (202565074AC)

## Contexto
O sistema exige carregar a frota inicial e o almoxarifado a partir de arquivos CSV
(dados/androides.csv e dados/estoque.csv), além de exportar relatórios e dados da frota para a pasta saida/.
Além disso, não podemos utilizar bibliotecas exteriores, é preciso que o programa não seja derrubado ao ler
dados inválidos e imprima relatórios baseados no erro.

## Decisão
Implementei a camada de persistência no pacote br.ufjf.dcc.io por meio das classes utilitárias LeitorCSV e EscritorCSV:
Leitura e Tratamento de Erros (LeitorCSV): Utilização das classes nativas java.nio.file.Files, Path e BufferedReader.
Leitura linha a linha com .split(";"). Erros de conversão disparam exceções capturadas dentro do loop de leitura,
exibindo uma mensagem explicativa no console e prosseguindo para a próxima linha sem interromper o programa.
Leitor Genérico: Não foi adotado um leitor 100% genérico devido à necessidade de instanciar subclasses concretas
de Androide como Falcao, Holo, etc. Optamos por métodos estáticos especializados de parsing, ou seja, que conseguem
ler um texto e transformá-lo em tipos primitivos que conseguimos trabalhar.
Escrita e Nomenclatura Dinâmica (EscritorCSV):
Uso de BufferedWriter e DateTimeFormatter no padrão yyyyMMdd_HHmmss.
Verificação e criação automática do diretório saida/ caso não exista.
Checagem via Files.exists(): em caso de nomes iguais lidos no mesmo segundo, 
o sistema adiciona um sufixo (_2, _3, etc.) antes da extensão .csv.

## Alternativas consideradas
- Utilizar bibliotecas de terceiros (ex: OpenCSV ou Apache Commons CSV):
  Descartada: Iria violar a restrição obrigatória de utilizar apenas o JDK padrão.
- Implementar um Leitor Genérico:
  Descartada: Adicionaria complexidade demais para o código e tornaria a instanciação de enums e
  construtores mais frágil.

## Consequências
+ Zero Dependências: Utilizamos apenas a biblioteca padrão do Java (JDK).
+ Tolerância a Erros: O sistema não é interrompido com qualquer erro identificado. 
+ Proteção de Saída: Garantimos que nenhum arquivo exportado anteriormente seja sobrescrito.
- Acoplamento de Parsing: A ausência de um leitor genérico exige adaptar o LeitorCSV se novos modelos forem adicionados.

## Classes e pacotes afetados
br.ufjf.dcc.io.LeitorCSV, br.ufjf.dcc.io.EscritorCSV, br.ufjf.dcc.oficina.Oficina.