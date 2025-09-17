/* Depois do sucesso dos smartphones e dos jogos online, o número de vendas da loja
 de brinquedos Toys Are Us diminuiu drasticamente, fazendo com que ela provavelmente
 venha a fechar suas portas até o final do ano. Buscando recuperar seu negócio,
  o dono da loja decidiu colocar todos os seus produtos com um desconto de 9%, 
  para aumentar o número de vendas.

Faça um programa que calcule o valor do desconto e o preço final de um determinado
 brinquedo.

Entrada

Um número em ponto flutuante V (0 <= V <= 10000000) com duas casas decimais
 que corresponde ao valor original do produto.

Saída

Apresente três valores de ponto flutuante, que representam o valor original, 
o valor final e o desconto dado pelo produto. Todos com apenas duas casas após 
o ponto, como mostra o exemplo abaixo:*/

import java.util.Scanner;
 
 public class Main 
 {
     public static void main(String[] args) {
         Scanner t = new Scanner(System.in);
         double valor = t.nextDouble();
         double desconto = valor * 0.09;
         double valorFinal = valor - desconto;
         System.out.printf("Valor original do produto: R$%.2f\n" , valor);
         System.out.printf("Valor final do produto: R$%.2f\n" , valorFinal);
         System.out.printf("Valor do desconto: R$%.2f\n" , desconto);
         t.close();
         
     }
 }
 