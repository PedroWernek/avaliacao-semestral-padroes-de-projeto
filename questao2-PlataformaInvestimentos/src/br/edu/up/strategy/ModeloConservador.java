package br.edu.up.strategy;

import br.edu.up.model.Cliente;

public class ModeloConservador implements iModelo {
    @Override
    public double calcular(Cliente cliente) {
        return (1 * 1.5) + (cliente.capitalInvestido * 0.5) + ((80 - cliente.idade) * 0.8);

    }
}
