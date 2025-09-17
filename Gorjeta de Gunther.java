/*Monica Geller é uma ótima chef e uma mulher muito decidida. Quando abriu seu
 próprio restaurante, fez questão de escolher a dedo cada um de seus funcionários.
  Com isso, mesmo que não seja obrigatório, a maioria de seus clientes acaba pagando
   10% de gorjeta para o garçom, por sempre realizar um ótimo atendimento.
    Isso deixa Monica e seus funcionários muito felizes. Gunther foi ao restaurante
     pela primeira vez e adorou tanto a comida quanto o atendimento dado a ele, porém
      não sabia ao certo se conseguiria pagar o valor adicional da gorjeta.

Entrada

Um valor de ponto flutuante V (0 < V <= 1000000) que corresponde aos gastos de 
Gunther no restaurante.

Saída

O valor total das despesas com a gorjeta. Contendo, no máximo, duas casas após 
o ponto. */

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner t = new Scanner(System.in);
	
	double V = t.nextDouble();
	
	double G = V * 0.10;
	
	double VT = G + V;
	
	System.out.printf("$%.2f%n", VT);
	
	t.close();
	}
}