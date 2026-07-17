package atividade1;

import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double custo, venda;

        System.out.println("Digite o preço do custo: ");
        custo = scan.nextDouble();
        
        System.out.println("Digite o preço da venda: ");
        venda = scan.nextDouble();

        if((custo*2) == venda){
            System.out.println("voce teve lucro");
        } else {
            System.out.println("voce teve prejuizo");
        }
    }
}
