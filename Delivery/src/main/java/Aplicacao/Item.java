/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aplicacao;

import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author eidiyoshi
 */
public class Item {
    private String nome;
    private double valor;
    private ArrayList<String> ingredientes;
    private ArrayList<Adicionavel> adicionaveis;

    public Item(String nome, double valor, ArrayList<String> ingredientes, ArrayList<Adicionavel> adicionaveis){
        this.nome = nome;
        this.valor = valor;
        this.ingredientes = ingredientes;
        this.adicionaveis = adicionaveis;
    }
    
    public void adicionarAdicionaveis(String nome, Image imagem, double valor){
        adicionaveis.add( new Adicionavel(nome, imagem, valor) );
    }
    
    public ArrayList<String> obterDetalhes(){
        ArrayList<String> detalhes = new ArrayList<String>();
        String nome = this.nome;
        String valor = String.valueOf(this.valor);
        detalhes.add(nome);
        detalhes.add(valor);
        for(int i = 0; i < ingredientes.size(); i++ ){
            detalhes.add(ingredientes.get(i));
        }
        for(int i = 0; i < adicionaveis.size(); i++ ){
            detalhes.add(adicionaveis.get(i).getNome());
            detalhes.add( String.valueOf(adicionaveis.get(i).getValor()) );
        }
        return detalhes;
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

    public ArrayList<Adicionavel> getAdicionaveis() {
        return adicionaveis;
    }

    public void setAdicionaveis(ArrayList<Adicionavel> adicionaveis) {
        this.adicionaveis = adicionaveis;
    }
    
    
}
