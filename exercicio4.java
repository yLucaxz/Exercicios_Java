/*Após derrotarem os Ghost Riders e o Anuk-Ite, o grupo de Scott McCall se separou e cada um seguiu sua vida. A mãe de Scott se aposentou, e decidiu abrir uma padaria. Ela cobra o equivalente a R$0,12 por cada pão vendido e R$1,50 por cada biscoito que vende, entre muitas outras coisas disponíveis em sua padaria. Ao fim do dia, ela conta quanto vendeu em biscoitos e pães, e pega 10% desse valor para guardar em sua poupança para se mudar para o litoral. Ela contratou você para fazer um algoritmo que calcule para ela quanto ela deve guardar em sua poupança.

Entrada

Dois números inteiros P e B, representando os pães e biscoitos vendidos em um dia. Considere 1 <= P, B <= 2000.

Saída

Dois números de ponto flutuante de dupla precisão: V representando o valor arrecadado com a venda dos pães e broas, com duas casas após a vírgula, e G, representando a quantia em reais que ela deve guardar na poupança, também com duas casas após a vírgula.*/

import java.util.Scanner;


public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner (System.in);
	
	int P = t.nextInt();
	int B = t.nextInt();
	double VP = P * 0.12;
	double VB = B * 1.50;
	double V = VP + VB;
	double G = V * 0.10;

	System.out.printf("%.2f\n", V);
	System.out.printf("%.2f\n", G);

	t.close();
	
	}
}
