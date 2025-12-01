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
public class Cardapio {
    private ArrayList<Item> itens;

    public Cardapio() {
        itens = new ArrayList<Item>();
    }
    
    public void adicionarItem(Item produto){
        itens.add(produto);
        System.out.println("Cardapio: adicionarItem sucesso");
    }
    
    public void alterarItem(Item produto, String novoNome, String novaDescricao, double novoValor, String novaCategoria, ArrayList<String> novosIngredientes, String novasCustomizacoes){
        for(int i = 0; i < itens.size(); i++){
            if(produto.equals(itens.get(i))){
                itens.get(i).setNome(novoNome);
                itens.get(i).setValor(novoValor);
                System.out.println("Cardapio: alterarItem sucesso");
            }
        }
    }
    
    public boolean removerItem(String nomeProduto){
        for(int i = 0; i < itens.size(); i++){
            if(nomeProduto.equals(itens.get(i).getNome())){
                itens.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public Item buscarPorNome(String nome){
        for(int i = 0; i < itens.size(); i++){
            if(nome.equals(itens.get(i).getNome())){
                return itens.get(i);
            }
        }
        return null;
    }
    
    public ArrayList<Adicionavel> buscarPorAdicionaveis(ArrayList<String> adicionaveis ,String nome){
        for(int i = 0; i < itens.size(); i++){
            if(nome.equals(itens.get(i).getNome())){
                return itens.get(i).getAdicionaveis();
            }
        }
        return null;
    }

    public ArrayList<String> obterItens() {
        ArrayList<String> infos = new ArrayList<String>();
        for(int i = 0; i < itens.size(); i++){
            infos.add(itens.get(i).getNome());
            infos.add( String.valueOf(itens.get(i).getValor()) );
        }
        return infos;
    }
}
