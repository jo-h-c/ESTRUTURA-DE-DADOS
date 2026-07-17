package atividade2.q2;

public class Soma {
    int soma = 0;
    int calculo(int[] num){
         for (int n : num){
            soma = n + soma;
        }
        return soma;
    }
}
