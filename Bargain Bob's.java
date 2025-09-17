/*Bob Pinciotti é o dono de uma loja de eletrodomésticos chamada Bargain Bob's. Sua filha, Donna,
 está à procura de um emprego, então Bob decide dar a ela uma vaga de vendedora em
  sua loja. Eles combinaram que ela irá receber um salário fixo mais 4% de comissão
   sobre as vendas realizadas por ela.

Faça um programa que calcule o salário final de Donna de acordo com as vendas
 realizadas em um determinado mês.

Entrada

A entrada contém dois valores flutuantes S (0 <= S <= 1000000) e 
V (0 <= V <= 1000000) com duas casas decimais. Em que S corresponde ao valor 
do salário fixo e V representa a quantidade de vendas realizadas por Donna.

Saída

A saída deve conter o valor da comissão recebida e do salário final, com apenas 
duas casas decimais. */

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        
        double S = t.nextDouble();
        double V = t.nextDouble();
        
        double C = V * 0.04; // Corrigido
        double VT = C + S;
        
        System.out.printf("Comissao = R$%.2f\n", C);
        System.out.printf("Salario Final = R$%.2f\n", VT);
        
        t.close();
    }
}