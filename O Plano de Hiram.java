/*A fábrica Blossom Maple Farms vende seu xarope de bordo em três tipos de 
embalagens diferentes: garrafa de 350 ml, garrafa de 600 ml e garrafa de 2 litros.
 Hiram Lodge pretende comprar uma determinada quantidade de cada formato de
  embalagem, para realizar um de seus planos secretos. Para isso, ele precisa 
  saber a quantidade de xarope em litros.

Faça um programa que ajude Hiram Lodge a calcular quantos litros de xarope de 
bordo ele comprou da Blossom Maple Farm.

Entrada

Três valores inteiros A, B, C (0 <= A,B,C <= 1000000) que correspondem,
 respectivamente, a quantidade comprada de cada tipo de embalagem.

Saída

Um valor de ponto flutuante que representa a quantidade de xarope em litros. */

import java.util.Scanner;

public class Main 
{
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        int A = t.nextInt();
        int B = t.nextInt();
        int C = t.nextInt();
        
        double LA = A * 0.350;
        double LB = B * 0.600;
        double LC = C * 2;
        
        
        double TL = LA + LB + LC;
        
        System.out.printf("Total de litros comprados: %.1f%n", TL);
        t.close();
    }
}