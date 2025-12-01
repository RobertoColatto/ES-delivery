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
public class Pedido {
    private String codigo;
    private ArrayList<ItemPedido> itens;
    private String formaPagamento;
    private String restaurante;
    private String cliente;
    private Avaliacao avalicao;
    private String status;
    
    public Pedido(String codigo, String formaPagamento, String restaurante, String cliente) {
        this.codigo = codigo;
        this.formaPagamento = formaPagamento;
        this.restaurante = restaurante;
        this.cliente = cliente;
        status = "em preparo";
    }
    
    public boolean existeItem(String nomeItem, String nomeRestaurante){
        if(this.restaurante.equals(nomeRestaurante)){
            for(int i = 0; i < itens.size(); i++){
                if(nomeItem.equals(itens.get(i).getNome())){
                    return true;
                }
            }
        }
        return false;
    }
    
    public void adicionarItem(ItemPedido item){
        itens.add(item);
    }
    
    public ItemPedido obterItemPorPosicao(int posicaoItem){
        return itens.get(posicaoItem);
    }
    
    public void alterarQuantidadeItem(int posicaoItem, int quantidade){
       ItemPedido item = obterItemPorPosicao(posicaoItem);
       item.setQuantidade(quantidade);
    }
    
    public boolean removerItem(int posicaoLista){
        itens.remove(posicaoLista);
        return true;
    }
    
    public double obterValorTotal(){
        double total = 0;
        for(int i = 0; i < itens.size(); i++){
            total = total + itens.get(i).getQuantidade() * itens.get(i).getProduto().getValor();
        }
        return total;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(String restaurante) {
        this.restaurante = restaurante;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
