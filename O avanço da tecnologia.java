/*Muitas coisas mais antigas estão sendo ultrapassadas devido ao avanço da 
tecnologia e as locadoras não estão livres disso. Atualmente, a Star Video locadora
 está vendo como anda seus gastos para saberem se ainda é viável continuar com o 
 estabelecimento. Seu trabalho é, dado um número de DVDs que a locadora possui e o
  valor que ela cobra por aluguel, mostrar:
O faturamento anual da locadora, sabendo que um terço dos DVDs são alugados por mês;
O valor ganho com multas no mês, sabendo que, quando um cliente atrasa a entrega, é
 cobrada uma multa de 10% sobre o valor do aluguel, e que um décimo dos DVDs 
 alugados no mês são devolvidos com atraso
Sabe-se ainda que 2% dos DVDs acabam estragando ao longo do ano, e um décimo 
do total é comprado para reposição, mostre a quantidade de DVDs que a locadora 
terá no final do ano.
Entrada
Inteiro X, que será o número de DVDs da locadora, e um ponto flutuante Y, que
 será o valor do aluguel de cada DVD. 100<=X<=10000 | 0<Y<10000
Saída
O faturamento anual da locadora, valor ganho com multas e o número total de DVDs
 que a locadora terá no final do ano. 
OBS: Valores com casas decimais devem ser escritos com 2 casas após a vírgula.
  O faturamento anual da locadora também engloba o dinheiro ganho em multas e o 
  total de DVDs que a locadora terá no final do ano deve ser arredondado. */

  import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	int X = t.nextInt();
	double Y = t.nextDouble();
	
	double DA = X / 3.0;//dvds alugados mês
	double AM = DA * Y;//valor alugueis mês
	double VM = DA / 10.0 * (Y * 0.10);//valor de multas
	double VAM = VM * 12;//valor anual multa
	double FA = AM * 12 + VAM;//Faturamento anual
	double DE = X - X * 0.02;
	double DR = DE * 0.10;
	double TD = DR + DE;
	
	System.out.printf("%.2f%n", FA);
	System.out.printf("%.2f%n", VAM);
	System.out.println((int)TD);
	
	t.close();
	
	
	}
}

