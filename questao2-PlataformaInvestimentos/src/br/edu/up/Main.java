package br.edu.up;

import br.edu.up.model.AnalizadorDeRiscos;
import br.edu.up.model.Cliente;
import br.edu.up.strategy.ModeloAgressivo;
import br.edu.up.strategy.ModeloConservador;
import br.edu.up.strategy.ModeloModerado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem vindo a Plataforma de investimentos :)\n\nFavor digite sua idade:");
        int idade = scanner.nextInt();
        System.out.println("Favor Digite seu Capital investido:");
        double capitalInvestido = scanner.nextDouble();

        Cliente cliente = new Cliente(idade,capitalInvestido);
        AnalizadorDeRiscos analizadorDeRiscos = new AnalizadorDeRiscos(cliente);


        boolean flag = true;

        while (flag) {
            System.out.println("Por favor selecione o modelo desejado para calcular seus Riscos:");
            System.out.println("1 - Conservador");
            System.out.println("2 - Moderado");
            System.out.println("3 - Agressivo");

            switch (scanner.nextInt()){
                case 1:
                    analizadorDeRiscos.setModelo(new ModeloConservador());
                    break;
                case 2:
                    analizadorDeRiscos.setModelo(new ModeloModerado());
                    break;
                case 3:
                    analizadorDeRiscos.setModelo(new ModeloAgressivo());
                    break;
                default:
                    flag = false;
                    break;
            }
            if (flag) {
                System.out.println("Valor final:" + analizadorDeRiscos.calcular());
            }
        }
        scanner.close();
    }
}