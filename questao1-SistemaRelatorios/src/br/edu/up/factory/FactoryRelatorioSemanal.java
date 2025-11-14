package br.edu.up.factory;

import br.edu.up.model.RelatorioSemanal;
import br.edu.up.model.iRelatorio;

import java.time.LocalDate;
import java.util.List;

public class FactoryRelatorioSemanal implements iFactoryRelatorio{
    public String diaInicialSemana;
    public String diaFinalSemana;
    public List<String> dias;
    public List<String> incidentes;

    public FactoryRelatorioSemanal(String diaInicialSemana, String diaFinalSemana, List<String> dias, List<String> incidentes) {
        this.diaInicialSemana = diaInicialSemana;
        this.diaFinalSemana = diaFinalSemana;
        this.dias = dias;
        this.incidentes = incidentes;
    }

    @Override
    public iRelatorio criarRelatorio() {
        return new RelatorioSemanal(diaInicialSemana,diaFinalSemana,dias,incidentes);
    }
}
