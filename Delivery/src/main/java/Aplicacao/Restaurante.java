/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aplicacao;

import java.util.ArrayList;

/**
 *
 * @author eidiyoshi
 */
public class Restaurante {
    private String nome;
    //private String nomeDono;
    //private String senha;
    //private int cpf;
    //private String email;
    private int cnpj;
    //private String descricao;
    private Cardapio cardapio;
    private String endereco;
    private String telefone;
    private ArrayList<String> dadosPagamento;

    public Restaurante(String nome, int cnpj , String endereco, String telefone) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.telefone = telefone;
        dadosPagamento = new ArrayList<String>();
    }

    public ArrayList<String> obterInformacoes(){
        ArrayList<String> detalhes = new ArrayList<String>();
        String cnpj = String.valueOf(this.cnpj);

        detalhes.add(nome);
        detalhes.add(cnpj);
        detalhes.add(endereco);
        detalhes.add(telefone);

        return detalhes;
    }
    
    public void adicionarItem(String nome, double valor, ArrayList<String> ingrediente, ArrayList<Adicionavel> adicionaveis){
        cardapio.adicionarItem( new Item(nome, valor, ingrediente, adicionaveis));
    }
    
    public void removerItem(String nome){
        cardapio.removerItem(nome);
    }
    
    public Cardapio obterCardapio(){
        return cardapio;
    }
    
    public ArrayList<String> obterOpcoesPagamento(){
        return dadosPagamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCnpj() {
        return cnpj;
    }

    public void setCnpj(int cnpj) {
        this.cnpj = cnpj;
    }

    public Cardapio getCardapio() {
        return cardapio;
    }

    public void setCardapio(Cardapio cardapio) {
        this.cardapio = cardapio;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public ArrayList<String> getDadosPagamento() {
        return dadosPagamento;
    }

    public void setDadosPagamento(ArrayList<String> dadosPagamento) {
        this.dadosPagamento = dadosPagamento;
    }
    
    
}
