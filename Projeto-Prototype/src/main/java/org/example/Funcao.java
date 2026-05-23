package org.example;

public class Funcao implements Cloneable{

    private String nome;
    private String nivel;

    public Funcao(String nome, String nivel) {
        super();
        this.nome = nome;
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Função{" +
                "nome: '" + nome + '\'' +
                ", nível de senioridade: '" + nivel + '\'' +
                '}';
    }
}
