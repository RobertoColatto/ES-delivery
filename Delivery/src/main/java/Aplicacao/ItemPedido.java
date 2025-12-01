/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aplicacao;

/**
 *
 * @author eidiyoshi
 */
public class ItemPedido {
    private Item produto;
    private int quantidade;

    public ItemPedido(Item produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public String getNome(){
        return produto.getNome();
    }
    public Item getProduto() {
        return produto;
    }

    public void setProduto(Item produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
}
