package br.edu.up.factory;

import br.edu.up.model.RelatorioDiario;
import br.edu.up.model.iRelatorio;

import java.util.List;

public class FactoryRelatorioDiario implements iFactoryRelatorio{
    public String data;
    public List<String> operacoes;
    public int totalOperacoes;

    public FactoryRelatorioDiario(String data, List<String> operacoes, int totalOperacoes) {
        this.data = data;
        this.operacoes = operacoes;
        this.totalOperacoes = totalOperacoes;
    }

    @Override
    public iRelatorio criarRelatorio() {
        return new RelatorioDiario(data,operacoes,totalOperacoes);
    }
}
