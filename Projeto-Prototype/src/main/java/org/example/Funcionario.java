package org.example;

public class Funcionario implements Cloneable{

    private int id;
    private String nome;
    private Funcao funcao;
    private String localNascimento;

    public Funcionario(int matricula, String nome, Funcao funcao, String localNascimento) {
        this.id = matricula;
        this.nome = nome;
        this.funcao = funcao;
        this.localNascimento = localNascimento;
    }

    public int getId() {
        return id;
    }

    public void setId(int matricula) {
        this.id = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Funcao getFuncao() {
        return funcao;
    }

    public void setFuncao(Funcao funcao) {
        this.funcao = funcao;
    }

    public String getLocalNascimento() {
        return localNascimento;
    }

    public void setLocalNascimento(String localNascimento) {
        this.localNascimento = localNascimento;
    }

    @Override
    public Funcionario clone() throws CloneNotSupportedException {
        Funcionario funcionarioClone = (Funcionario) super.clone();
        funcionarioClone.funcao = (Funcao) funcionarioClone.funcao.clone();
        return funcionarioClone;
    }

    @Override
    public String toString() {
        return "Funcionário{" +
                "ID: " + id +
                ", nome: '" + nome + '\'' +
                ", função: " + funcao +
                ", local de nascimento: '" + localNascimento + '\'' +
                '}';
    }
}
