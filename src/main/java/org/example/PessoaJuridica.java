package org.example;

public class PessoaJuridica extends Pessoa {

    public PessoaJuridica(String nome, int idade, String cnpj) throws InvalidNameException, InvalidAgeException, InvalidIDException {
        super(nome, idade, cnpj);
    }

    @Override
    protected void setID(String id) throws InvalidIDException {
        //validação simples de CNPJ (deve conter 14 dígitos numéricos)
        if (id == null || !id.matches("\\d{14}")) {
            throw new InvalidIDException("CNPJ inválido. Deve conter exatamente 14 dígitos numéricos.");
        }
        this.ID = id;
    }
}