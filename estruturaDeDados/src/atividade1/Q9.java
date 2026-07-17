package atividade1;

import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num;

        System.out.println("digite um numero: ");
        num = scan.nextInt();

        if(num == 1){
            System.out.println("Janeiro");
        } else if (num == 2){
            System.out.println("fevereiro");
        } else if (num == 3) {
            System.out.println("março");
        } else if (num == 4){
            System.out.println("abril");
        } else if (num == 5){
            System.out.println("maio");
        } else if (num == 6){
            System.out.println("Junho");
        } else if (num == 7){
            System.out.println("Julho");
        } else if (num == 8){
            System.out.println("agosto");
        } else if(num == 9) {
            System.out.println("setembro");
        } else if (num == 10){
            System.out.println("outubro");
        } else if (num == 11){
            System.out.println("novembro");
        } else if (num == 12){
            System.out.println("dezembro");
        } else {
            System.out.println("mês inválido");
        }
    }
}
