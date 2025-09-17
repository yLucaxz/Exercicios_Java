/*João tem uma prova importantíssima de matemática, e poderia usar calculadora para calcular a raiz quadrada
 dos números. Porém, no dia da prova, ele foi assaltado. Então, ele pediu que você fizesse um programa que
  ele pudesse utilizar na hora da prova, com o consentimento do professor. Ajude-o!
Entrada
Um número inteiro N, onde 0 < N < 10000.
Saída
Um número de ponto flutuante de dupla precisão R, representando a raiz quadrada do número, com duas casas
 após a vírgula. */

 import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        int  N = t.nextInt();
        double RQ = Math.sqrt(N);
        System.out.printf("%.2f\n", RQ);
        
        t.close();
    }
}
