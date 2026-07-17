package desafio;

import java.util.Scanner;

public class JogoDaVelha {
    int jogador = 0;
    char[] [] jogo = new char [3] [3];
    
    Scanner scan = new Scanner(System.in);

    public void mostrarJogo(){
        prepararJogo();
    }

    public int verificarJogador(){
        if (jogador == 0){
            jogador = 1;
        } else {
            jogador = 0;
        }
        return jogador;
    }

    public void jogada(){
        int linha, coluna;
        System.out.println("Digite a linha: ");
        linha = scan.nextInt();
        System.out.println("Digite a coluna: ");
        coluna = scan.nextInt;

        if(linha>=0 && linha <3 && linha )
    }

    public void prepararJogo(){
        System.out.println("   0 " + " 1 " + " 2 ");
        System.out.println("0: " + jogo[0][0] +" | "+ jogo[0][1] +" | "+ jogo[0][2] );
        System.out.println("1: " + jogo[1][0] +" | "+ jogo[1][1] +" | "+ jogo[1][2] );
        System.out.println("2: " + jogo[2][0] +" | "+ jogo[2][1] +" | "+ jogo[2][2] );
    }
}