package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println(" ------------- Bem vindo ao cinema -----------");

        CheckoutCinema cinema = new CheckoutCinema();

        cinema.adicionarTipo(new Estudante());
        cinema.adicionarTipo(new ClienteFidalidade());
        cinema.adicionarTipo(new IngressoInteiro());
        double precoBase = 40;
        System.out.println(" Segue as modalidades com seu preco");
        cinema.finalizarVenda(precoBase);
        }
    }
