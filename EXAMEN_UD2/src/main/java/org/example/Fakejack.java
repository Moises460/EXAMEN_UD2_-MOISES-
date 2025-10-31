package org.example;

import java.util.Random;
import java.util.Scanner;

public class Fakejack {
    static void main() {
        Scanner tecla = new Scanner(System.in);
        Random rnd = new Random();

        int carta_inicial = 0;
        int banca ;
        int max = 21;

        banca = rnd.nextInt(4)+17;

        System.out.println("------------------------");
        System.out.println("BIENVENIDO AL BLACK JACK");
        System.out.println("------------------------");

        carta_inicial = rnd.nextInt(21) + 0;
        System.out.println("TU CARTA ES "+ carta_inicial);

        while (true) {
            System.out.println("-------------------------");
            System.out.println("QUIERES OTRA CARTA S/N");
            String decision = tecla.next();
            String control = decision.toUpperCase();
            int contador=0;
            int nueva=0;
            if (control.equals("S")) {
                nueva = rnd.nextInt(21)+1;
                int suma=nueva+carta_inicial;
                contador += suma;
                System.out.println("tu carta es " + nueva);
                System.out.println("TU SUMA ACTUAL ES DE " + contador);
                if (contador>21){
                    System.out.println("-------------------------");
                    System.out.println("TE HAS PASADO DE 21, HAS PERDIDO LA BANCA GANA");
                    break;
                } else if (contador==21) {
                    System.out.println("HAS GANDADO TU CONTADOR DA 21!!!");

                }
            }else if (control.equals("N")){
                  if (contador>banca){
                    System.out.println("HAS GANDADO");
                    System.out.println("TU NUMERO ES "+contador );
                    System.out.println("EL NUMERO DE LA BANCA ES "+banca);

                  } else {
                      System.out.println("EL NUMERO DE LA BANCA ES "+banca);
                      System.out.println("HAS PERDIDO TU NUMERO ES INFERIOR AL DE LA BANCA");

                }
                break;
                }else {
                System.out.println("ELIGE S O N");
                }
        }
    }
}
