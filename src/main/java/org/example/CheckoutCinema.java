package org.example;

import java.util.ArrayList;
import java.util.List;

public class CheckoutCinema {

    List<DescontoIngresso> descontoIngressos = new ArrayList<DescontoIngresso>();

    public void adicionarTipo (DescontoIngresso tipo){
        descontoIngressos.add(tipo);
    }

    public void finalizarVenda(double precoBase){
        for (DescontoIngresso tipo : descontoIngressos){
            System.out.println("O ingresso varia dependendo da sua modalidade, sendo ela: "+tipo.getClass().getSimpleName());
            System.out.println("O valor do seu ingresso seria R$" + tipo.aplicar(precoBase));
        }
    }
}
