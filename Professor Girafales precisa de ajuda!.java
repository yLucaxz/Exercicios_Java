/*Professor Girafales, junto com seus alunos, criou um projeto para revitalizar
 a praça perto da Vila do Sr. Barriga. Eles plantarão árvores na praça, e cada
  um cuidará do mesmo número de árvores, e as árvores restantes ficarão sob
   responsabilidade da turma inteira. Sabendo disso, o professor Girafales precisa
    que você desenvolva um programa que mostre o número de árvores plantadas
     e alunos, calcule quantas árvores serão cuidadas por cada aluno e quantas
      ficarão sob responsabilidade do professor.
Entrada
Um número inteiro P e A, representando plantas e alunos, 
onde 1 <= A <= 40, e A <= P <= 200.
Saída
Imprime na tela quantas árvores cada aluno cuidará e quantas árvores
 ficarão sob os cuidados do professor. */

 import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	int P = t.nextInt();
	int A = t.nextInt();
	
	int PA = P / A;
	int PP = P % A;
	
	
	System.out.println(PA);
	System.out.println(PP);

	t.close();
	
	
	}
}
