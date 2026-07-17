package atividade1;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n1, n2, result;
        char operacao;

        System.out.println("Digite a operação que deseja realizar: ");
        operacao = scan.next().charAt(0);

        System.out.println("digite o primeiro numero: ");
        n1 = scan.nextInt();
        
        System.out.println("digite o segundo numero: ");
        n2 = scan.nextInt();

        if(operacao == '+'){
            result = n1+n2;
            System.out.println("o resultado é " + result);
        } else if (operacao == '-'){
            result = n1 - n2;
            System.out.println("o resultado é " + result);
        } else if (operacao == '*'){
            result = n1*n2;
            System.out.println("o resultado é " + result);
        } else if (operacao == '/'){
            result = n1/n2;
            System.out.println("o resultado é " + result);
        } else {
            System.out.println("operação inválida");
        }
    }
}
