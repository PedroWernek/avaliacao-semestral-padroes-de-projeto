package br.edu.up.model;

import br.edu.up.components.ToolBox;

import java.time.LocalDateTime;


public class RelatorioEmergencial implements iRelatorio{
    public String dataDeOcorrencia;
    public String tipoDeIncidente;
    public String nivelDePrioridadae;
    public String timeResponsavel;
    public String status;

    public RelatorioEmergencial(String dataDeOcorrencia, String tipoDeIncidente, String nivelDePrioridadae, String timeResponsavel, String status) {
        this.dataDeOcorrencia = dataDeOcorrencia;
        this.tipoDeIncidente = tipoDeIncidente;
        this.nivelDePrioridadae = nivelDePrioridadae;
        this.timeResponsavel = timeResponsavel;
        this.status = status;
    }

    @Override
    public void preparar() throws InterruptedException {
        System.out.print("Preparando Relatório Emergencial");
        ToolBox.treeDots();
        gerar();
    }

    @Override
    public void gerar() {
        System.out.println("Relatório gerado com sucesso:\n");
        ToolBox.divider("Informações do Relatório Emergencial");
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "RelatorioEmergencial{" +
                "dataDeOcorrencia=" + dataDeOcorrencia +
                ", tipoDeIncidente='" + tipoDeIncidente + '\'' +
                ", nivelDePrioridadae='" + nivelDePrioridadae + '\'' +
                ", TimeResponsavel='" + timeResponsavel + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
