package org.example;

import java.util.Random;
import java.util.Scanner;

public class Vocales {
    static void main() {
        Scanner teclas= new Scanner(System.in);


        System.out.println("-------------------------");
        System.out.println(" INTRODUCE UNA FRASE     ");
        System.out.println("-------------------------");
        String frase= teclas.next();
        String mayus=frase.toUpperCase();


        System.out.println("CANTIDAD DE VOLACALES(NO ACENTUADA) SON: ");

        System.out.println("A");
        System.out.println("E");
        System.out.println("I");
        System.out.println("O");
        System.out.println("U");


    }
}
