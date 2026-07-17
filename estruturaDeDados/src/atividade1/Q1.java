package atividade1;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        int i, num, result;
        i=1;
        
        System.out.println("Digite um numero: ");
        num = scan.nextInt();

        while (i<=10) {
            result = i*num;
            System.out.println(i + "x" + num + "=" + result);
            i = i+1;
        }
        
    }
}
