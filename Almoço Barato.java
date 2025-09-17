/*Na cantina de uma escola, o almoço custa R$12,00 por quilograma. Os donos 
da cantina contrataram você para fazer um programa que calcule quanto cada
 pessoa deverá pagar pela sua refeição. Considere que a balança já desconta o 
 peso do prato na hora de calcular o valor.

Entrada

Um número de ponto flutuante de dupla precisão P, representando os quilogramas 
da refeição da pessoa. Considere 0 < P <= 1000.

Saída

Um número de ponto flutuante de dupla precisão V, representando 
o valor que a pessoa deverá pagar, com duas casas após a vírgula.*/

import java.util.Scanner;


public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner (System.in);
	double P = t.nextDouble();
	double V = P * 12;
	System.out.printf("%.2f%n", V);
	t.close();
	}
}
