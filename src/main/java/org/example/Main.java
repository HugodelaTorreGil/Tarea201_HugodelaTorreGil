package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> listaPrimos = new ArrayList<>();

        System.out.println("Introduce el número menor del rango en el que quieres buscar los primos.");
        int n = scanner.nextInt();
        System.out.println("Ahora introduce el número mayor del rango en el que quieres buscar los primos.:");
        long N = scanner.nextLong();

        for (int i = n; i <= N; i++){
            if(comprobarPrimo(i, n, N)){
                listaPrimos.add(i);
                System.out.println("Primos encontrados");
                System.out.println(i);
            }
        }

    }

    static boolean comprobarPrimo(int numero){

        boolean menorDos = menorQueDos(numero);
        boolean tresRaiz= delTresALaRaiz(numero);

        if((menorDos && tresRaiz)) {
            return true;
        } else return false;

    }

    static boolean menorQueDos(int numero){
        if (numero < 2){
            return false;
        }
        return true;
    }

    static boolean delTresALaRaiz(int numero){
        for(int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

}
