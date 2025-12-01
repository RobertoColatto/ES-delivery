/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Fabrica;

import Aplicacao.Avaliacao;

/**
 *
 * @author eidiyoshi
 */
public class FabricaAvaliacao {

    public FabricaAvaliacao() {
    }
    public Avaliacao fabricar(int nota, String comentario){
        Avaliacao avaliacao = new Avaliacao(comentario,nota);
        return avaliacao;
    }
}
