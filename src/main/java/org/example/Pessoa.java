package org.example;

public abstract class Pessoa {
    protected String nome;
    protected int idade;
    protected String ID;

    //o construtor chama os setters, propagando as exceções para quem o invocou.
    public Pessoa(String nome, int idade, String ID) throws InvalidNameException, InvalidAgeException, InvalidIDException {
        setNome(nome);
        setIdade(idade);
        setID(ID); // Chama o método abstrato que será implementado pelas subclasses
    }

    //métodos setters concretos com validação
    public final void setNome(String nome) throws InvalidNameException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new InvalidNameException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome;
    }

    public final void setIdade(int idade) throws InvalidAgeException {
        if (idade < 0 || idade > 130) {
            throw new InvalidAgeException("A idade deve ser um valor entre 0 e 130.");
        }
        this.idade = idade;
    }

    //método Setter abstrato para o ID
    //força as subclasses a implementarem sua própria lógica de validação de ID.
    protected abstract void setID(String id) throws InvalidIDException;

    @Override
    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade + ", ID: " + ID;
    }
}