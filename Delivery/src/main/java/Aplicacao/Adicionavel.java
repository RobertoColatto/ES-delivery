/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aplicacao;

import java.awt.Image;

/**
 *
 * @author eidiyoshi
 */
public class Adicionavel {
    private String nome;
    private Image imagem;
    private double valor;

    public Adicionavel(String nome, Image imagem, double valor) {
        this.nome = nome;
        this.imagem = imagem;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    
    
}
