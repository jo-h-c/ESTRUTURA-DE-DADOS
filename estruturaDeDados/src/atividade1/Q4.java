package atividade1;

public class Q4 {
    public static void main(String[] args) {
        int i,soma,multi;
        soma = 0;
        multi = 1;

        for(i=0;i<=30;i++){
            if(i%2 == 0){
                multi = multi*i;
            } else {
                soma = soma + i;
            }
        }
        System.out.println("a soma dos numeros ímpares é " + soma);
        System.out.println("a multiplicação dos numeros pares é " + multi);
    }
}
