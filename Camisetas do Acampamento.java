/*Os Pretores do Acampamento Júpiter, o acampamento para semideuses romanos,
 estão contando quantas camisetas novas precisam encomendar para os novos 
 semideuses. Eles a encomendam em 3 tamanhos: P, M e G. Elas custam, respectivamente
  R$10, R$12 e R$15 cada. Eles pediram que você faça um algoritmo que calcule quanto
   eles deverão pagar por todas as camisetas.

Entrada

Três números inteiros P, M e G, representando respectivamente a quantidade
 de camisetas tamanho P, M e G que serão compradas. Considere que 10 <= P, M,
  G <= 1000.

Saída

Um número inteiro V, representando o valor que será pago por todas as camisetas.*/

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner (System.in);
	int P = t.nextInt();
	int M = t.nextInt();
	int G = t.nextInt();
	int VP = P * 10;
	int VM = M * 12;
	int VG = G * 15;
	
	int V = VP + VM + VG;
	
	System.out.println(V);
	t.close();
	}
}