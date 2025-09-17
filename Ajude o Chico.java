/*Frederico é um estudante do Ensino Fundamental. Ele tem que resolver vários problemas matemáticos envolvendo
 retângulos, e pediu sua ajuda para que seja mais rápido. Ele precisa calcular a área, perímetro e diagonal das
  figuras.

Entrada

Dois números de ponto flutuante B e H, onde 2 <= H <= 10000 e H <= B <= 100000,  representando largura e altura,
 respectivamente.

Saída

Três números de ponto flutuante, representando perímetro, área e diagonal do retângulo, nessa ordem, 
do retângulo indicado, o último com duas casas após a vírgula. */

import java.util.Scanner;

public class Main{
	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);
		
		double B = t.nextDouble();
		double H = t.nextDouble();
		
		double perimetro = (B + H) * 2.0;
		double area = B * H;
		double BH = (B * B) + (H * H);
		double DiagonalRetangulo = Math.sqrt(BH);
		
		System.out.printf("%.1f\n", perimetro);
		System.out.printf("%.1f\n", area);
		System.out.printf("%.2f\n", DiagonalRetangulo);
	}
}