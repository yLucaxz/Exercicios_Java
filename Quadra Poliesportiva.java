/*O diretor de uma escola quer construir uma quadra poliesportiva no pátio da 
escola, de formato retangular. Ele contratou você para definir as medidas da 
quadra e enviá-las ao engenheiro responsável.

Entrada
Dois números de ponto flutuante de dupla precisão B e H, onde 10 <= H <= 10000, 
e H <= B <= 15000.

Saída
Um número de ponto flutuante de dupla precisão A, com duas casas após a vírgula, 
representando a área.*/

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner t = new Scanner (System.in);
        
        double B = t.nextDouble();
        double H = t.nextDouble();

        double A = B * H;
       
        System.out.printf("%.2f%n", A);
        
        t.close();
    }
}