package application;

import program.ControleTelevisao;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ControleTelevisao ct = new ControleTelevisao(1, "Sansung");
        Scanner sc =new Scanner(System.in);

        System.out.println("=== Dados do controle ===");
        System.out.println("ID: " + ct.getIdConsole());
        System.out.println("Modelo: " + ct.getModelo());
        System.out.println("Canal: " + ct.getCanalAtual());
        System.out.println("Ligado: " + ct.isLigado());

        System.out.println();

        System.out.println("====== Ligando TV=======");
        ct.ligarDesligar();
        System.out.println("Sua TV está: "+ct.isLigado());
        System.out.println("E no canal: "+ct.getCanalAtual());
        System.out.println();

        System.out.println("====Avançando Canal====");
        for (int i = 0; i < 3 ; i++) {
            System.out.println("Canal atual: "+ct.avancaCanal());

        }

        System.out.println("\n=== Indo para canal 7 ===");
        if (ct.irParaCanal(7)) {
            System.out.println("Canal atual: " + ct.getCanalAtual());
        } else {
            System.out.println("Canal inexistente");}


        System.out.println("\n=== Indo para canal 1 ===");
        if (ct.irParaCanal(1)) {
            System.out.println("Canal atual: " + ct.getCanalAtual());
        } else {
            System.out.println("Canal inexistente");
        }

        System.out.println("\n====Retornando Canal====");
        for (int i = 0; i < 2 ; i++) {
            System.out.println("Canal atual: "+ct.retornaCanal());
        }

        System.out.println("\n====Desligando TV====");
        ct.ligarDesligar();
        System.out.println("No canal: "+ct.getCanalAtual());
        System.out.println("Sua TV está: "+ct.isLigado());

        ct.avancaCanal();
        System.out.println("\nCanal atual: "+ct.getCanalAtual());



        sc.close();
    }
    }

