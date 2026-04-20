package org.example;

public class Produtos{
    int  codigo;
    String nome;
    double preco;
    public Produtos(int codigo, String nome, double preco){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }
    @Override
    public String toString() {
        return "Produtos{codigo=" + codigo + ", nome='"+ nome + "', preco='"+ preco +"'}";
    }
}
