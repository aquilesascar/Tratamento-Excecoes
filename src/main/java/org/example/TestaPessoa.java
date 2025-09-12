package org.example;

public class TestaPessoa {
    public static void main(String[] args) {
        System.out.println("--- Testando Criações Válidas ---");
        try {
            PessoaFisica pf = new PessoaFisica("Ana Silva", 30, "12345678901");
            System.out.println("Pessoa Física criada com sucesso: " + pf);

            PessoaJuridica pj = new PessoaJuridica("Empresa XYZ Ltda", 5, "12345678000199");
            System.out.println("Pessoa Jurídica criada com sucesso: " + pj);
        } catch (Exception e) {
            System.err.println("Erro inesperado em um caso válido: " + e.getMessage());
        }

        System.out.println("\n--- Testando Exceções na Criação ---");

        //teste de nome inválido
        try {
            PessoaFisica pfNomeInvalido = new PessoaFisica("", 25, "11122233344");
        } catch (InvalidNameException e) {
            System.out.println("Captura esperada (Nome Inválido): " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }

        //teste de idade inválida
        try {
            PessoaFisica pfIdadeInvalida = new PessoaFisica("Carlos Souza", -10, "11122233344");
        } catch (InvalidAgeException e) {
            System.out.println("Captura esperada (Idade Inválida): " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }

        //teste de ID inválido (CPF)
        try {
            PessoaFisica pfIdInvalido = new PessoaFisica("Mariana Costa", 40, "12345");
        } catch (InvalidIDException e) {
            System.out.println("Captura esperada (CPF Inválido): " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }

        //teste de ID inválido (CNPJ)
        try {
            PessoaJuridica pjIdInvalido = new PessoaJuridica("Mercado ABC", 15, "123456789");
        } catch (InvalidIDException e) {
            System.out.println("Captura esperada (CNPJ Inválido): " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }
}