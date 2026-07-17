package atividadeRevisão.q2;

import java.util.Scanner;

public class Metodos {
    private Scanner scan = new Scanner(System.in);
    private int[] numeros = new int[10];
    private int num;
    private int i;
    private int resultado = 0;

    public void inserirNumeros(){
        for(i = 0; i<10 ; i++){
            num = scan.nextInt();
            numeros[i] = num;
        }
    }

    public int somarNumeros(){
        for(int j=0; j<10; j++){
            resultado = resultado + numeros[j];
        }
        return resultado;
    }
    
}
