/*Rodrigo estava indo dormir quando se lembrou que tinha um tema de casa de
 matemática para o dia seguinte. Ele não possui muito tempo, já que precisa ir 
 se deitar para dormir em breve e precisa da sua ajuda para resolver as questões. 
 O tema exige que, dada um hora X, seja informado quantos minutos já se passaram
  desde o início do dia.
Entrada
Valor inteiro X (hora(s)), onde 1<=X<=24
Saída
 Valor inteiro Y (minutos), seguido da mensagem “minutos” */

 import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	int X = t.nextInt();
	
	int M = X * 60;
	
	System.out.println(M + " minutos");
	

	t.close();
	
	
	}
}