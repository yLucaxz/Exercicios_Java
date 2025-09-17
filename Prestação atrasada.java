/*Beter Barker mora em um apartamento no sul de Nova York, porém, seu trabalho
 como Homem-Apanha não está rendendo muito dinheiro e ele está com o aluguel de
  seu apartamento atrasado.Seu trabalho é descobrir o valor deste aluguel atrasado
   utilizando-se a seguinte fórmula: aluguel = valor + (valor * (taxa/100)*tempo)

Dois pontos flutuantes: X(valor) e Y(taxa); e um número inteiro Z(tempo(em dias)).

OBS: 0<X<=10000; 0<Y<=100; 0<Z<=1000;

Saída

O valor a ser pago pelo aluguel atrasado(com duas casas decimais após a vírgula).*/

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	double X = t.nextDouble();
	double Y = t.nextDouble();
	int Z = t.nextInt();
	
	double A = X + (X * (Y / 100) * Z);
	
	System.out.printf("Valor do aluguel: $%.2f\n", A);

	t.close();
	
	
	}
}
