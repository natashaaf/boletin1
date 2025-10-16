//Ejercicio 1

//public class Main {
//    public static void main(String[] args) {
//
//        int a = 1;
//        int b = 2;
//        int c = 3;
//
//        int numMayor = a;
//        int numMenor =b;
//
//        if(a>b && a>c){
//            numMayor=a;
//            numMenor=b;
//        } else if(b>a && b>c){
//            numMayor=b;
//            numMenor=c;
//
//        } else if(c>a && c>b) {
//            numMayor=c;
//            numMenor=a;
//
//        }
//        System.out.println("Numero mayor: "+numMayor + " Numero menor: "+numMenor);
//    }
//}

//Ejercicio 2

//public class Main {
//    public static void main(String[] args) {
//
//        String simbolo = "*";
//
//
//        for (int i = 1; i <= 5; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.printf(simbolo);
//            }
//            System.out.println();
//        }
//
//    }
//}

//Ejercicio 3
//public class Main {
//    public static void main(String[] args) {
//
//        String simbolo = "*";
//
//        for (int i = 1; i <= 3; i++) {
//
//
//            }
//            for (int j = 5; j <= 7; j++) {
//                System.out.printf(simbolo);
//
//            }
//            System.out.println();
//
//        }
//
//    }
//}

import java.util.Scanner;

/// /Ejercicio 6
//
//public class Main {
//    public static void main(String[] args) {
//
//        System.out.println("Tabla del 1");
//        System.out.println("************");
//
//        System.out.println(" 1 X 1 = 1");
//
//
//        for (int i = 1; i <= 10; i++) {
//
//            int resultado = 2*i;
//
//            System.out.println(" 2 X " + i + " = " + resultado);
//        }
//        System.out.println("************");
//    }
//}

//Ejercicio 7
//
//import java.util.*;
//public class Test {
//    public static void main(String[] args) {
//        Random rnd = new Random();
//        int valor = rnd.nextInt ();
//
//        if (valor <= 100 && valor <= 200) {
//            System.out.println("Par:" + (valor % 2 == 0));
//        } else{
//            System.out.println("Impar:" + (valor % 2 == 1));
//        }
//    }
//}

//Ejercicio 8
//
//public class Test {
//    public static void main(String[] args) {
//        System.out.println(decimalToRomano(1994)); // Exemplo → MCMXCIV
//    }
//
//    public static String decimalToRomano(int numDecimal) {
//        // Arrays com valores decimais e seus equivalentes romanos
//        int[] valores = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
//        String[] romanos = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
//
//        String resultado = "";
//
//        for (int i = 0; i < valores.length; i++) {
//            while (numDecimal >= valores[i]) {
//                numDecimal -= valores[i];
//                resultado += romanos[i];
//            }
//        }
//
//        return resultado;
//    }


//public class Test{
//    public static void main(String[] args){
//
//
//
//
//        for (int i=1; i<5; i++){
//            String simbolo = "*";
//
//            System.out.println("*");
//            System.out.printf(simbolo);
//        }
//        for (int j=1; j<5; j++){
//            System.out.println("*");
//        }
//    }
//}

//public class Test {
//    public static void main(String[] args) {
//
//
//        int[] temperatura = {
//                22, 23, 24, 25, 26, 27, 28, 29, 30, 31,
//                29, 28, 36, 37, 38, 39, 23, 22, 21, 20,
//                19, 18, 19, 20, 21, 23, 24, 26, 27, 28
//        };
//
//        int racha = 0;
//        int rachaMaxima = 0;
//
//        for (int i = 0; i < temperatura.length; i++) {
//
//            if (temperatura[i] > 30) {
//                racha++;
//
//                if (racha > rachaMaxima) {
//                    rachaMaxima = racha;
//                }
//
//            } else {
//                racha = 0;
//
//            }
//        }
//
//        System.out.println(rachaMaxima);
//    }
//}


//Ejercicio 11 Boletin 2
//Realiza programavarible entera t que contem tempo segundos. quer conhecer esse tempo em hora, minuto e segundo.

//public class Test {
//    public static void main(String[] args) {
//
//
//        System.out.println(calcularTiempo(60)); // exemplo com 560 segundos
//    }
//
//    public static String calcularTiempo(int variableT) {
//
//        int tiempoHoras = tiempoTotal / 3600;
//        int tiempoMinutos = (tiempoTotal % 3600) / 60;
//        int tiempoSegundos = tiempoTotal % 60;
//
//        return "Horas: " + tiempoHoras + ", Minutos: " + tiempoMinutos + ", Segundos: " + tiempoSegundos;
//    }
//}


// Ejercicio 12 Boletin 2
// Programa que dado importe en euros nos indique el minimo numero de billetes
//y la cuantidad sobrante que se pueden utilizar para obtener dicha cantidad;

//public class Test{
//    public static void main(String[] args) {
//        int segundos = 52638;
//        int [] billetes = {500,200,100,50,20,10,5};
//    }
//
//
//        System.out.println(minimoBillete(billete));
//
//    }
//
//
//  public static String minimoBillete (int billete){
//
//        int billeteUnidad;
//        int billeteDecena;
//        int billeteTotal;
//
//        for (int i = 0; i < billete; i++){
//
//        }
//  }

//public class Test{
//    public static void main(String[] args){
//
//        System.out.println(esArmstrong( 980));
//
//    }
//
//    public static boolean esArmstrong(int number){
//
//        int [] numeros = new int [3];
//
//        for (int i = 0; i < numeros.length; i++){
//            if(numeros[i] + numeros.length.Intege[i]){
//                return true;
//
//            }
//
//        }
//
//        return false;
//    }
//}
//








        //int [] billetes ={5,10,20,50,100,200};


        for (int i = 5; i <= valor.length; i++) {
            if(valor[i] > valor[i-5]){

            }
            System.out.println(valor[i]);




