package br.edu.up.model;

import br.edu.up.strategy.iModelo;

public class AnalizadorDeRiscos {
    private iModelo modelo;
    private final Cliente cliente;

    public AnalizadorDeRiscos(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setModelo(iModelo modelo){
        this.modelo = modelo;
    }

    public double calcular(){
        return this.modelo.calcular(this.cliente);
    }
}
