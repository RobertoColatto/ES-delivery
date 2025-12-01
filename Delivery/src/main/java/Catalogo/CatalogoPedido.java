/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Catalogo;

import Aplicacao.Cliente;
import Aplicacao.Pedido;
import Aplicacao.Restaurante;
import java.util.ArrayList;

/**
 *
 * @author eidiyoshi
 */
public class CatalogoPedido {
    private ArrayList<Pedido> pedidos;

    public CatalogoPedido() {
        pedidos = new ArrayList<Pedido>();
    }
    
    public Pedido buscarPorCodigo(String codigo){
        for(int i = 0; i < pedidos.size(); i++){
            if( pedidos.get(i).getCodigo().equals(codigo) ){
                return pedidos.get(i);
            }
        }
        return null;
    }
    
    public ArrayList<Pedido> buscarPedidosRestaurante(Cliente cliente){
        return null;
    }
    
    public void alterarStatus(String codigoPedido, String status){
        for(int i = 0; i < pedidos.size(); i++){
            if( pedidos.get(i).getCodigo().equals(codigoPedido) ){
                pedidos.get(i).setStatus(status);
            }
        }
    }
    
    /*
    public void atualizarPedido(Pedido pedido, Pedido pedidoNovo){
        for(int i = 0; i < pedidos.size(); i++){
            if( pedidos.get(i).equals(pedido) ){
                pedidos.set(i, pedidoNovo);
            }
        }
    }
    
    public void cancelaPedido(int codigo){
        for(int i = 0; i < pedidos.size(); i++){
            if( pedidos.get(i).getCodigo() == codigo ){
                pedidos.get(i).setStatus("cancelado");
            }
        }
    }
    
    public boolean confirmarEntrega(int codigo){
        for(int i = 0; i < pedidos.size(); i++){
            if( pedidos.get(i).getCodigo() == codigo ){
                pedidos.get(i).setStatus("entregue");
                return true;
            }
        }
        return false;
    }
    
    
    public void confirmarCancelamento(int codigo){
        
    }
    */
}
