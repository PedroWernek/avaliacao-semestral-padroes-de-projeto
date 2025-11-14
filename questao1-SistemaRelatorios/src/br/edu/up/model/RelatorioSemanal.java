package br.edu.up.model;

import br.edu.up.components.ToolBox;

import java.util.List;

public class RelatorioSemanal implements iRelatorio{
    public String diaInicialSemana;
    public String diaFinalSemana;
    public List<String> dias;
    public List<String> incidentes;

    public RelatorioSemanal(String diaInicialSemana, String diaFinalSemana, List<String> dias, List<String> incidentes) {
        this.diaInicialSemana = diaInicialSemana;
        this.diaFinalSemana = diaFinalSemana;
        this.dias = dias;
        this.incidentes = incidentes;
    }

    @Override
    public void preparar() throws InterruptedException {
        System.out.print("Preparando Relatório Semanal");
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
        return "RelatorioSemanal{" +
                "diaInicialSemana=" + diaInicialSemana +
                ", diaFinalSemamna=" + diaFinalSemana +
                ", dias=" + dias +
                ", incidentes=" + incidentes +
                '}';
    }
}
