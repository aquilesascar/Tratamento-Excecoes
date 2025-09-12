package org.example;

public class PessoaFisica extends Pessoa {

    public PessoaFisica(String nome, int idade, String cpf) throws InvalidNameException, InvalidAgeException, InvalidIDException {
        super(nome, idade, cpf);
    }

    @Override
    protected void setID(String id) throws InvalidIDException {
        //validação simples de CPF (deve conter 11 dígitos numéricos)
        if (id == null || !id.matches("\\d{11}")) {
            throw new InvalidIDException("CPF inválido. Deve conter exatamente 11 dígitos numéricos.");
        }
        this.ID = id;
    }
}