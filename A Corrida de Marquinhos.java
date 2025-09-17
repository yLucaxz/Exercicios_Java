/*Relâmpago Marquinhos é um piloto da Ferrari e está prestes a competir na maior
 corrida de sua carreira. A sua equipe, durante um de seus treinos, decidiu 
 calcular a quantidade mínima de litros que deverá colocar no tanque de seu carro
  para que ele possa percorrer um determinado número de voltas até o primeiro reabastecimento. Faça um programa que ajude a equipe de Marquinhos a realizar esse cálculo e colabore para sua grande vitória.
Entrada
Dois valores de ponto flutuante P (0 <= P < 10000000), e C (0 < C < 10000000).
 Dois valores inteiros V (0 <= V <= 10000000), R (0 <= R <= 10000000) Sendo P o 
 comprimento da pista (metros), C o consumo (Km/l), V a quantidade de voltas e R 
 a quantidade de reabastecimentos.
Saída
A quantidade mínima de combustível (l) com uma casa decimal. */

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	double P = t.nextDouble();
	double C = t.nextDouble();
	int V = t.nextInt();
	int R = t.nextInt();
	
	double KM = (P * V) / 1000;
	double TL = KM / (R + 1);
	double CM = TL / C;
	
	System.out.printf("%.1f litros%n", CM);
	
	t.close();
	}
}