package org.example;
import java.util.Scanner;

public class PagaBronca {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int defecto = 50;
        int bronca = 1;
        boolean seguir = true;
        int profes = 10;
        int padres = 100;
        int monitor = 5;
        int suegra = 1000;
        int resultado = 0;
        boolean s = true;
        boolean n = false;

        while (seguir) {

            System.out.println("*** BIENVENIDO A LA APP DE BRONCAS ***");
            System.out.println("");
            System.out.println("-------------------------------------------------");
            System.out.println("Datos de la bronca " + bronca);
            System.out.println("");
            System.out.println("[-]. Profes");
            System.out.println("[-]. Padre");
            System.out.println("[-]. Madre");
            System.out.println("[-]. Monitor (extraescolares)");
            System.out.println("[-]. Suegra");
            System.out.println("Otros");
            System.out.println("-------------------------------------------------");
            System.out.println("Elige una opción:");
            String opcion = teclado.next();



            switch (opcion.toLowerCase()) {

                case "profes":
                    resultado += defecto * profes;
                    System.out.println("Puntuación de la bronca: " + resultado);
                    System.out.println("Quieres añadir otra bronca? (s-n)");
                    String op = teclado.next();

                    if (Boolean.parseBoolean(op = String.valueOf(s))) {
                        bronca = bronca + 1;
                        continue;
                    }
                    if (Boolean.parseBoolean(op = String.valueOf(n))) {

                        System.out.println("Este es el resultado de esta semana: " + resultado);
                        if (resultado > 100000 ) {

                            System.out.println("ESTA SEMANA SIN PAGA");
                            break;

                        }

                        if (resultado <= 100000 && resultado >= 10000) {

                            System.out.println("ESTA SEMANA MEDIA PAGA");
                            break;

                        }

                        if (resultado < 10000) {

                            System.out.println("ESTA SEMANA TE LIBRAS");
                            break;

                        }

                    }

                case "padre":
                    resultado += defecto * padres;
                    System.out.println("Puntuación de la bronca: " + resultado);
                    System.out.println("Quieres añadir otra bronca? (s-n)");
                    op = teclado.next();

                    if (Boolean.parseBoolean(op = String.valueOf(s))) {
                        bronca = bronca + 1;
                        continue;
                    }
                    if (Boolean.parseBoolean(op = String.valueOf(n))) {

                        System.out.println("Este es el resultado de esta semana: " + resultado);
                        if (resultado > 100000 ) {

                            System.out.println("ESTA SEMANA SIN PAGA");
                            break;

                        }

                        if (resultado <= 100000 && resultado >= 10000) {

                            System.out.println("ESTA SEMANA MEDIA PAGA");
                            break;

                        }

                        if (resultado < 10000) {

                            System.out.println("ESTA SEMANA TE LIBRAS");
                            break;

                        }

                    }


                case "madre":
                    resultado += defecto * padres;
                    System.out.println("Puntuación de la bronca: " + resultado);
                    System.out.println("Quieres añadir otra bronca? (s-n)");
                    op = teclado.next();

                    if (Boolean.parseBoolean(op = String.valueOf(s))) {
                        bronca = bronca + 1;
                        continue;
                    }
                    if (Boolean.parseBoolean(op = String.valueOf(n))) {

                        System.out.println("Este es el resultado de esta semana: " + resultado);
                        if (resultado > 100000 ) {

                            System.out.println("ESTA SEMANA SIN PAGA");
                            break;

                        }

                        if (resultado <= 100000 && resultado >= 10000) {

                            System.out.println("ESTA SEMANA MEDIA PAGA");
                            break;

                        }

                        if (resultado < 10000) {

                            System.out.println("ESTA SEMANA TE LIBRAS");
                            break;

                        }

                    }

                case "monitor":
                    resultado += defecto * monitor;
                    System.out.println("Puntuación de la bronca: " + resultado);
                    System.out.println("Quieres añadir otra bronca? (s-n)");
                    op = teclado.next();

                    if (Boolean.parseBoolean(op = String.valueOf(s))) {
                        bronca = bronca + 1;
                        continue;
                    }
                    if (Boolean.parseBoolean(op = String.valueOf(n))) {

                        System.out.println("Este es el resultado de esta semana: " + resultado);
                        if (resultado > 100000 ) {

                            System.out.println("ESTA SEMANA SIN PAGA");
                            break;

                        }

                        if (resultado <= 100000 && resultado >= 10000) {

                            System.out.println("ESTA SEMANA MEDIA PAGA");
                            break;

                        }

                        if (resultado < 10000) {

                            System.out.println("ESTA SEMANA TE LIBRAS");
                            break;

                        }

                    }

                case "suegra":
                    resultado += defecto * suegra;
                    System.out.println("Puntuación de la bronca: " + resultado);
                    System.out.println("Quieres añadir otra bronca? (s-n)");
                    op = teclado.next();

                    if (Boolean.parseBoolean(op = String.valueOf(s))) {
                        bronca = bronca + 1;
                        continue;
                    }
                    if (Boolean.parseBoolean(op = String.valueOf(n))) {

                        System.out.println("Este es el resultado de esta semana: " + resultado);
                        if (resultado > 100000 ) {

                            System.out.println("ESTA SEMANA SIN PAGA");
                            break;

                        }

                        if (resultado <= 100000 && resultado >= 10000) {

                            System.out.println("ESTA SEMANA MEDIA PAGA");
                            break;

                        }

                        if (resultado < 10000) {

                            System.out.println("ESTA SEMANA TE LIBRAS");
                            break;

                        }

                    }

                default:
                    break;
            }

        }

    }
}