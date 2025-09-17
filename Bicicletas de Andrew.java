/*Andrew Campbell é um bilionário, herdeiro dos negócios de seu pai, que gosta 
de pedalar nas horas vagas. Sendo assim, ele decidiu abrir sua própria loja
 de bicicletas no centro da cidade onde mora, para gerar mais empregos e poder
  finalmente trabalhar com algo que gosta. Andrew cobraria 50% de acréscimo sobre 
  o preço de custo de cada bicicleta e pagaria a cada vendedor 2 salários mínimos,
   mais uma comissão de 15% sobre o preço de custo de cada bicicleta vendida 
   dividida igualmente entre eles. Faça um programa que ajude Campbell a realizar o 
   cálculo do salário de cada funcionário e o lucro da loja do seu primeiro mês com
    a loja aberta.

Entrada

Dois números inteiros E (0 < E < 100000) e V (0 < V < 10000000), sendo
 E a quantidade de empregados e V a quantidade de bicicletas vendidas. 
 Dois valores de ponto flutuante S (0 < S < 10000000) e B (0 < B < 10000000),
  sendo S o valor do salário mínimo e B o preço de custo de cada bicicleta.

Saída

O salário final de cada empregado e o lucro da loja, ambos com duas casas 
decimais, do primeiro mês. */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        
        int E = t.nextInt(); // empregados
        int V = t.nextInt(); // bicicletas vendidas
        double S = t.nextDouble(); // salário mínimo
        double B = t.nextDouble(); // custo da bicicleta
        
        // preço de venda da bike
        double PV = B * 1.5;
        
        // receita e custo
        double receita = PV * V;
        double custo = B * V;
        
        // lucro bruto
        double lucroBruto = receita - custo;
        
        // salário base
        double salarioBase = 2 * S;
        
        // comissão total e por funcionário
        double comissaoTotal = 0.15 * B * V;
        double comissaoFuncionario = comissaoTotal / E;
        
        // salário final de cada funcionário
        double salarioFinal = salarioBase + comissaoFuncionario;
        
        // lucro líquido da loja
        double lucroLiquido = lucroBruto - (salarioFinal * E);
        
        System.out.printf("Salario = R$%.2f\n", salarioFinal);
        System.out.printf("Lucro = R$%.2f\n", lucroLiquido);
        
        t.close();
    }
}