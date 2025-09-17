/*Os Vingadores precisam de sua ajuda!

Após o fim da batalha contra Thanos, muitos dos Vingadores originais se aposentaram
 e novos assumiram seus postos, e estão se acostumando com os novos cargos. 
 Tendo isso em vista, a Capitã Marvel tem uma tarefa para você: ela pede que você
  crie um código em que ela possa inserir as datas dos compromissos dos novos 
  Vingadores. Ela conta com você para que eles consigam se organizar! Mas não 
  se preocupe, você só precisa organizar as datas. 

Entrada

3 números inteiros D, M, A, onde 1 <= D <= 31 e 1 <= M <= 12 representando, 
respectivamente, dia, mês e ano.

Saída

A data, em formato DD/MM/AAAA. */

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	int D = t.nextInt();
	int M = t.nextInt();
	int A = t.nextInt();
	
	System.out.printf("%02d/%d/%02d\n", D, M, A);

	t.close();
	
	
	}
}