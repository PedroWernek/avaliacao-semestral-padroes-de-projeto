package br.edu.up.factory;

import br.edu.up.model.RelatorioEmergencial;
import br.edu.up.model.iRelatorio;

public class FactoryRelatorioEmergencial implements iFactoryRelatorio{
    public String dataDeOcorrencia;
    public String tipoDeIncidente;
    public String nivelDePrioridadae;
    public String timeResponsavel;
    public String status;

    public FactoryRelatorioEmergencial(String dataDeOcorrencia, String tipoDeIncidente, String nivelDePrioridadae, String timeResponsavel, String status) {
        this.dataDeOcorrencia = dataDeOcorrencia;
        this.tipoDeIncidente = tipoDeIncidente;
        this.nivelDePrioridadae = nivelDePrioridadae;
        this.timeResponsavel = timeResponsavel;
        this.status = status;
    }
    @Override
    public iRelatorio criarRelatorio() {
        return new RelatorioEmergencial(dataDeOcorrencia,tipoDeIncidente,nivelDePrioridadae,timeResponsavel,status);

    }
}
