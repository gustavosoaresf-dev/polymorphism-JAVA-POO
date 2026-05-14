package org.example;

public class ClienteFidalidade implements DescontoIngresso{
    double descontoFidelidade;
    @Override
    public double aplicar(double precoBase) {
        descontoFidelidade = precoBase - 10;
        return descontoFidelidade;
    }
}
