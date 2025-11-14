package br.edu.up.model;

import br.edu.up.components.ToolBox;

import java.time.LocalDate;
import java.util.List;

public class RelatorioDiario implements iRelatorio{
    public String data;
    public List<String> operacoes;
    public int totalOperacoes;

    public RelatorioDiario(String data, List<String> operacoes, int totalOperacoes) {
        this.data = data;
        this.operacoes = operacoes;
        this.totalOperacoes = totalOperacoes;
    }

    @Override
    public void preparar() throws InterruptedException {
        System.out.print("Preparando relatório Diário");
        ToolBox.treeDots();
        gerar();
    }

    @Override
    public void gerar() {
        System.out.println("Relatório gerado com sucesso:\n");
        ToolBox.divider("Informações do Relatório Diario");
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "RelatorioDiario{" +
                "data=" + data +
                ", operacoes=" + operacoes +
                ", totalOperacoes=" + totalOperacoes +
                '}';
    }
}
