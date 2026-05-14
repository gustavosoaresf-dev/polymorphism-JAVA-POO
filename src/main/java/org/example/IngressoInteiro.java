package org.example;

public class IngressoInteiro implements DescontoIngresso{

    @Override
    public double aplicar(double precoBase) {
        return precoBase;
    }
}
