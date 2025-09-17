/*Ranjit Singh é um taxista em Nova York que acaba levando e buscando, quase todos
 os dias, Barney Stinson de um pub onde ele encontra seu grupo de amigos. De tanto
  fazer a viagem do bar MacLaren’s até a casa de Barney, e vice e versa, Ranjit 
  decidiu calcular a média de quantos litros de gasolina ele gasta realizando esse
   trajeto e qual o seu lucro. Faça um programa que ajude o senhor Singh a fazer 
   esse cálculo, sabendo que $2.50 é o preço do combustível.
Entrada
Quatro valores de ponto flutuante I (0 <= I < 10000), F (I <= F < 10000000), 
L (0 <= L <= 1000) V (0 <= V < 100000). Sendo I o valor da marcação do hodômetro
 (Km) no início do trajeto, F o valor de marcação (Km) no final do trajeto, 
 L a quantidade de litros de gasolina gastos e V o valor total ($) recebido de
  Barney.
Saída
A média de consumo de combustível (Km/L) e o lucro do trajeto realizado, ambos
 com apenas duas casas decimais. */

 import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	double I = t.nextDouble();
	double F = t.nextDouble();
	double L = t.nextDouble();
	double V = t.nextDouble();
	
	double KM = F - I;
	double KL = KM / L;
	double VG = L * 2.50;
	double VT = V - VG;
	
	System.out.printf("Media de consumo: %.2f Km/l\n", KL);
	System.out.printf("Lucro: $%.2f\n", VT );
	
	}
}
