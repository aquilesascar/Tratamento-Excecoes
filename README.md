# Tratamento de Exceções: Validação de Pessoa Física e Jurídica

Atividade de Programação Orientada a Objetos II (POO II) em Java sobre exceções personalizadas, classes abstratas e herança, aplicada à validação de dados de pessoas físicas e jurídicas.

## O que foi implementado

- `Pessoa` (classe abstrata): guarda nome, idade e ID. O construtor chama os setters de validação e propaga as exceções para quem o invocou.
  - `setNome`: lança `InvalidNameException` se o nome for nulo ou vazio.
  - `setIdade`: lança `InvalidAgeException` se a idade estiver fora do intervalo de 0 a 130.
  - `setID`: método abstrato, implementado por cada subclasse.
- `PessoaFisica`: valida o CPF (exatamente 11 dígitos numéricos).
- `PessoaJuridica`: valida o CNPJ (exatamente 14 dígitos numéricos).
- `InvalidNameException`, `InvalidAgeException` e `InvalidIDException`: exceções personalizadas que estendem `Exception`.
- `TestaPessoa`: cria objetos válidos e testa cada caso de erro (nome vazio, idade negativa, CPF e CNPJ inválidos), capturando a exceção específica de cada um.

A validação de CPF e CNPJ verifica apenas a quantidade de dígitos, não os dígitos verificadores.

## Tecnologias

- Java 22 (definido no `pom.xml`)
- Maven

## Estrutura

```
src/main/java/org/example/
├── Pessoa.java
├── PessoaFisica.java
├── PessoaJuridica.java
├── InvalidNameException.java
├── InvalidAgeException.java
├── InvalidIDException.java
└── TestaPessoa.java     # ponto de entrada
```

## Como executar

Com JDK 22 ou superior, na raiz do repositório:

```bash
javac -d out src/main/java/org/example/*.java
java -cp out org.example.TestaPessoa
```

Ou abra o projeto como projeto Maven no IntelliJ IDEA e execute a classe `org.example.TestaPessoa`.

## Autor

Aquiles Ascar
