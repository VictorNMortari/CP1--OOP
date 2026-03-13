package br.com.fiapride.main;

import br.com.fiapride.model.Carro;

public class principal {
    public static void main(String[] args) {

        Carro v1 = new Carro();

        v1.setIndividuo("Victor");
        v1.setPlaca("EVV-6645");
        v1.setGas(0);
        v1.adicionar(50);
        v1.gastar(30);

        System.out.println("Dono: " + v1.getIndividuo());
        System.out.println("Placa: " + v1.getPlaca());
        System.out.println("Combustível Atual: " + v1.getGas() + "L");
    }
}