package br.com.fiapride.model;
public class Carro {

    // Privando os atributos para segurança
    private String individuo;
    private String placa;
    private double gas;

    public Carro() {}

    public void adicionar(double quantidade) {
        if (quantidade > 0) {
            this.gas += quantidade;
        } else {
            System.out.println("Erro: Quantidade de abastecimento deve ser positiva.");
        }
    }

    public void gastar(double quantidade) {
        if (quantidade <= this.gas) {
            this.gas -= quantidade;
        } else {
            System.out.println("Erro: Combustível insuficiente para a viagem.");
        }
    }

    // Getters e Setters
    public String getIndividuo() {
        return individuo;
    }

    public void setIndividuo(String individuo) {
        this.individuo = individuo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGas() {
        return gas;
    }

 // Set Gas
    public void setGas(double gas) {
        if (gas >= 0) {
            this.gas = gas;
        }
    }
}