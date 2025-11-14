package br.edu.up;

import br.edu.up.factory.FactoryRelatorioDiario;
import br.edu.up.factory.FactoryRelatorioEmergencial;
import br.edu.up.factory.FactoryRelatorioSemanal;
import br.edu.up.factory.iFactoryRelatorio;
import br.edu.up.model.iRelatorio;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        iFactoryRelatorio fabrica = new FactoryRelatorioDiario("",new ArrayList<>(),20);
        iRelatorio relatorio = fabrica.criarRelatorio();
        relatorio.preparar();

        fabrica = new FactoryRelatorioEmergencial("","","", "", "");
        relatorio = fabrica.criarRelatorio();
        relatorio.preparar();

        fabrica = new FactoryRelatorioSemanal("","",new ArrayList<>(),new ArrayList<>());
        relatorio = fabrica.criarRelatorio();
        relatorio.preparar();
    }
}