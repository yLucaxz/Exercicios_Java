/*Camille estuda no 5° ano de uma Escola Waldorf e quer participar de um campeonato
 de matemática que acontecerá na semana seguinte. Para ficar mais divertido, os 
 professores fizeram algumas mudanças na ficha de inscrição, pedindo para que os 
 alunos informassem sua idade em dias.
Faça um programa que ajude os professores a calcularem a idade dos alunos,
 que foi inserida em dias, e mostrá-la em anos, meses e dias.
Entrada
Um valor inteiro I (0 <= I <= 360000360) que representa a idade em dias.
Saída
Três valores inteiros que correspondem a idade do aluno em dias (0 <= D <= 30),
 meses (0 <= M <= 12) e anos (0 <= A < 10000). */

 import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        int I = t.nextInt();
        
        int A = I / 365;
        int M = (I%365) / 30;
        int D = (I%365) % 30;
        
        System.out.println(A + " ano(s), " + M + " mes(es) e " + D + " dia(s)");
        
        t.close();
        
    }
}
