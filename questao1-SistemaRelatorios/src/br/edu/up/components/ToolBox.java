package br.edu.up.components;

public class ToolBox {
    public static void treeDots() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Thread.sleep(500);
            System.out.print(".");
        }
        System.out.println("\n");
    }
    public static void divider(String text){
        System.out.println("----------"+text+"----------");
    }
}
