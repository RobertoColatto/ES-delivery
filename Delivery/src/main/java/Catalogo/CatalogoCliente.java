/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Catalogo;

import Aplicacao.Cliente;
import java.util.ArrayList;

/**
 *
 * @author eidiyoshi
 */
public class CatalogoCliente {
    private ArrayList<Cliente> clientes;

    public CatalogoCliente() {
        clientes = new ArrayList<Cliente>();
    }
    
    public Cliente buscaClienteNome(String nome){
        for(int i = 0; i < clientes.size(); i++){
            if( clientes.get(i).getNome().equals(nome)){
                return clientes.get(i);
            }
        }
        return null;
    }
    
    public Cliente buscaClienteCPF(int cpf){
        for(int i = 0; i < clientes.size(); i++){
            if( clientes.get(i).getCpf() == cpf){
                return clientes.get(i);
            }
        }
        return null;
    }
    
    public boolean buscaClienteCPFBool(int cpf){
        for(int i = 0; i < clientes.size(); i++){
            if( clientes.get(i).getCpf() == cpf){
                return true;
            }
        }
        return false;
    }
    
    public void atualizarCliente(int cpf, Cliente clienteAtualizado){
        for(int i = 0; i < clientes.size(); i++){
            if( clientes.get(i).getCpf() == cpf ){
                clientes.set(i, clienteAtualizado);
            }
        }
    }
    
    
}
