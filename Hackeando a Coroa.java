/* Hanna Marin está concorrendo a Rainha do Baile no colégio de Rosewood,
 onde cursa o terceiro ano do ensino médio. Sendo seu último ano na escola,
  Hanna quer ter certeza de que vai ganhar a coroa e está disposta a fazer de 
  tudo para que isso aconteça. Secretamente, ela pediu ajuda ao seu namorado, 
  Caleb, para hackear o sistema da escola. Faça um programa que ajude Hanna e Caleb
   a calcularem a porcentagem de votos que ela já possui 
   (considerando somente quem já votou).

Quatro valores inteiros E, B, N, V (10000000 > E >= B + N + V) que correspondem,
 respectivamente, à quantidade de Eleitores, o número de votos em Branco, o número
  de votos Nulos e o valor de votos Válidos.

Saída

O percentual de cada tipo de voto com apenas uma casa decimal.*/

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	int E = t.nextInt();
	int B = t.nextInt();
	int N = t.nextInt();
	int V = t.nextInt();
	
	double VT = B + N + V;
	
	double PB = (B / VT)*100;
	double PN = (N / VT)*100;
	double PV = (V / VT)*100;

	System.out.printf ("%.1f (percentual de votos brancos)%n", PB);
	System.out.printf ("%.1f (percentual de votos nulos)%n", PN);
	System.out.printf ("%.1f (percentual de votos validos)%n", PV);
	

	
	
	t.close();
	}
}
