/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Catalogo;

import Aplicacao.Adicionavel;
import Aplicacao.Restaurante;
import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author eidiyoshi
 */
public class CatalogoRestaurante {
    private ArrayList<Restaurante> restaurantes;

    public CatalogoRestaurante() {
        restaurantes = new ArrayList<Restaurante>();
    }
    
    public void adicionarItem(String nomeRestaurante, String nome, double valor, ArrayList<String> ingredientes, 
            ArrayList<String> nomeAdicionavel, ArrayList<Image> imageAdicionavel, double[] valorAdicionavel){
        ArrayList<Adicionavel> adicionaveis = new ArrayList<Adicionavel>();
        for(int i = 0; i < nomeAdicionavel.size(); i++){
            adicionaveis.add(new Adicionavel(nomeAdicionavel.get(i), imageAdicionavel.get(i), valorAdicionavel[i] ) );
        }
        for(int i = 0; i < restaurantes.size(); i++){
            if(restaurantes.get(i).getNome().equals(nomeRestaurante)){
                restaurantes.get(i).adicionarItem(nome, i, ingredientes, adicionaveis);
            }
        }
    }
    
    public void atualizarRestaurante(Restaurante restaurante, Restaurante restauranteNovo){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).equals(restaurante) ){
                restaurantes.set(i, restauranteNovo);
            }
        }
        
    }
    
    public Restaurante buscarRestauranteCNPJ(int CNPJ){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getCnpj() == CNPJ ){
                return restaurantes.get(i);
            }
        }
        return null;
    }
        
    public boolean buscarRestauranteCNPJBool(int cnpj){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getCnpj() == cnpj ){
                return true;
            }
        }
        return false;
    }
    
    public void adicionarRestaurante(String nome, int cnpj, String endereco, String telefone){
        restaurantes.add(new Restaurante(nome, cnpj, endereco, telefone) );
    }
    
    /*
    public ArrayList<String> buscarItemInfo(int cnpj, String produto){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getCnpj() == cnpj ){
                return restaurantes.get(i).getProdutoInfo(produto);
            }
        }
        return null;
    }
    
    public ArrayList<String> getInfoRest(int cnpj){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getCnpj() == cnpj ){
                return restaurantes.get(i).getInfoRestaurante();
            }
        }
        return null;
    }
    
    public ArrayList<String> getInfoRest(String nomeRest){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getNome().equals(nomeRest) ){
                return restaurantes.get(i).obterInformacoes();
            }
        }
        return null;
    }*/
    
    public void removerProdutoCardapio(String nomeProduto, int cnpj){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getCnpj() == cnpj){
                restaurantes.get(i).removerItem(nomeProduto);
            }
        }
    }
    
    /*
    public ArrayList<Pedido> getPedidos(int cnpj){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getCnpj() == cnpj ){
                return restaurantes.get(i).getPedidos();
            }
        }
        return null;
    }
    
    public ArrayList<Produto> getProdutos(String nomeRest){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getNomeRest().equals(nomeRest) ){
                return restaurantes.get(i).getProdutos();
            }
        }
        return null;
    }
    
    public boolean validaConectar(String email, String senha){
        for(int i = 0; i < restaurantes.size(); i++){
            if( restaurantes.get(i).getEmail().equals(email) ){
                return restaurantes.get(i).validarConectar(senha);
            }
        }
        return false;
    }*/
    
}
