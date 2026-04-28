package org.example;

import javafx.scene.image.ImageView;

public class Fruta {
    private String nome = "Maçã";
    private String cor = "vermelha";
    private Double preco;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCor() {
        return cor;
    }
    public void setCor(String genero) {
        this.cor = cor;
    }
    public Double getPreco() {
        return preco;
    }
    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public String comer(){
        return "O cliente comeu a maçã.";
    }
    public String descascar(){
        return "A pera foi descascada.";
    }
    public String comprar(){
        return "O cliente comprou maçã.";
    }
}
