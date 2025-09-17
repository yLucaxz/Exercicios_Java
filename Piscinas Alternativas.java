/*Luiza é uma garota que gosta de coisas diferentes. Ela se casou com Davi, 
que também gosta de coisas diferentes. Eles se casaram e decidiram construir 
uma piscina em sua casa com o formato de um peixe, como na figura a seguir:

Eles pediram a você que calcule a área de cada parte da piscina para que eles 
possam construí-la, sabendo que a parte triangular equivale a metade da parte do
 losango. 
Entrada
Dois números de ponto flutuante de dupla precisão B e H, sendo B a base do triângulo
 e H a altura do triângulo. Considere 5 <= B <= 20 e 10 <= H <= 30.
Saída
Dois números de ponto flutuante de dupla precisão T e L, representando a
 área do triângulo e a área do losango, respectivamente, com duas casas 
 após a vírgula.*/

import java.util.Scanner;


public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	double B = t.nextDouble();
	double H = t.nextDouble();
	double T = (B * H)/2;
	
	double L = T * 2;
	
	System.out.printf("%.2f\n", T);
	System.out.printf("%.2f\n", L);
	
	t.close();
	
	
	}
}

