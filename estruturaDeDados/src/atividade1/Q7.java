package atividade1;

import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double salario, hora;

        System.out.println("digite a quantidade de horas que voce trabalhou: ");
        hora = scan.nextDouble();

        salario = hora * 12.25;

        System.out.println("o seu salario é " + salario);

        if (salario < 50) {
            System.out.println("Atenção, dirija-se à direção do Hotel!");
        }
    }
}