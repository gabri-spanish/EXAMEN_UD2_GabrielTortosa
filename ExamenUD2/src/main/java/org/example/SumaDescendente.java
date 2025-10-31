package org.example;
import java.util.Scanner;

public class SumaDescendente {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero = 0;
        int min = 500;
        int max = 100000;

        System.out.println("Introduce un número: ");
        if (teclado.hasNextInt()) {

            numero = teclado.nextInt();

        } else {

            System.out.println("No es un número");
            return;

        }

        if (numero >= min && numero <= max ) {

            if (numero >= min && numero < 1000) {
                String numero_string = Integer.toString(numero);
                String num_sub1 = numero_string.substring(0, 3);
                String num_sub2 = numero_string.substring(1, 3);
                String num_sub3 = numero_string.substring(2, 3);

                int num_num1 = Integer.parseInt(num_sub1);
                int num_num2 = Integer.parseInt(num_sub2);
                int num_num3 = Integer.parseInt(num_sub3);
                int resultado = num_num1 + num_num2 + num_num3;
                System.out.println(num_num1 + " + " + num_num2 + " + " + num_num3 + " = " + resultado);
            }

            if (numero >= 1000 && numero < 10000) {

                String numero_string = Integer.toString(numero);
                String num_sub1 = numero_string.substring(0, 4);
                String num_sub2 = numero_string.substring(1, 4);
                String num_sub3 = numero_string.substring(2, 4);
                String num_sub4 = numero_string.substring(3, 4);

                int num_num1 = Integer.parseInt(num_sub1);
                int num_num2 = Integer.parseInt(num_sub2);
                int num_num3 = Integer.parseInt(num_sub3);
                int num_num4 = Integer.parseInt(num_sub4);

                int resultado = num_num1 + num_num2 + num_num3;
                System.out.println(num_sub1 + " + " + num_sub2 + " + " + num_sub3 + " + " + num_num4 + " = " + resultado);

            }

            if (numero >= 10000 && numero < max) {

                String numero_string = Integer.toString(numero);
                String num_sub1 = numero_string.substring(0, 5);
                String num_sub2 = numero_string.substring(1, 5);
                String num_sub3 = numero_string.substring(2, 5);
                String num_sub4 = numero_string.substring(3, 5);
                String num_sub5 = numero_string.substring(4, 5);

                int num_num1 = Integer.parseInt(num_sub1);
                int num_num2 = Integer.parseInt(num_sub2);
                int num_num3 = Integer.parseInt(num_sub3);
                int num_num4 = Integer.parseInt(num_sub4);
                int num_num5 = Integer.parseInt(num_sub5);

                int resultado = num_num1 + num_num2 + num_num3;
                System.out.println(num_sub1 + " + " + num_sub2 + " + " + num_sub3 + " + " + num_num4 + " + " + num_num5 + " = " + resultado);

            }


        } else {

            System.out.println("Número incorrecto");
            return;

        }



    }
}
