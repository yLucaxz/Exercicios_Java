/*No mundo Prográmon existem várias criaturas diferentes e de formatos variados.
 Patch Pentium da cidade de Intellet está começando sua aventura e está conhecendo]
  vários Prográmon, dentre eles está o Voltorb, Progámon favorito de Patch. Voltorbs
   são totalmente redondos e foi por causa disso que Patch se interessou por eles.
    Patch  decidiu que iria descobrir qual era o maior Voltorb de sua cidade. Para
     fazer isso ele precisa do raio do Voltorb para então calcular sua área.
Considere PI=3.1415926.
Entrada
Ponto flutuante X, que será o raio do Voltorb
OBS: X>0
Saída
Área do Voltorb (com duas casas decimais após a vírgula)
OBS: Colocar “Area = ” (sem nenhum acento) antes do valor! */

import java.io.IOException;
 
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	double X = t.nextDouble();
	
	double PI = 3.1415926;
	double A = PI * (X*X);
	
	System.out.printf("Area = %.2f\n", A);
	t.close();
	
	
	}
}
