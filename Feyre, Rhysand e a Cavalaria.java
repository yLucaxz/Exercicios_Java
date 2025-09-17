/*Feyre é Grã-Senhora da Corte Noturna. Ela e seu parceiro, Rhysand, Grão-Senhor 
da Corte Noturna, estão comprando cavalos para reconstruir sua Cavalaria após a 
guerra contra Hybern. Eles contrataram você para fazer os cálculos de quantas 
ferraduras comprar. Não desaponte seus Grão-Senhores!

Entrada

Um número inteiro C, representando o número de cavalos comprados por Feyre
 e Rhysand. Considere 1 <= C <= 10000, e que todos os cavalos possuem 4 patas.

Saída

Um número inteiro F, representando o número de ferraduras que serão compradas.*/ 

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        int C = t.nextInt();
        
        int F = C * 4; 
        
        System.out.println(F);
        t.close();
        
    }
}