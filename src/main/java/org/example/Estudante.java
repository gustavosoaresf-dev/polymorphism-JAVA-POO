package org.example;

public class Estudante implements DescontoIngresso {
    double descontoEstudante;
    @Override
     public double aplicar(double precoBase){
        descontoEstudante = precoBase *0.5;
        return descontoEstudante;
    }
}
