/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Catalogo.CatalogoPedido;

/**
 *
 * @author eidiyoshi
 */
public class ControladorPedido {
    CatalogoPedido catPed;

    public ControladorPedido() {
        catPed = new CatalogoPedido();
    }
    
    
    public void atualizarStatusPedido(String codigoPedido, String novoStatus){
        catPed.alterarStatus(codigoPedido, novoStatus);
    }
    
}
