/*Jorge é um fazendeiro com muitas ovelhas. Ele precisa calcular quantos metros de cerca precisa para circundar o estábulo, e quantos m² o estábulo terá. Sabe-se que o estábulo terá a forma de um quadrado. Ajude Jorge a calcular mais rápido e poder construir seu estábulo e abrigar suas ovelhas.

Entrada
Um número de ponto flutuante de dupla precisão L, representando a medida de um lado do estábulo. Considere 2 <= L <= 2000.

Saída
Dois números de ponto flutuante de dupla precisão P e A, representando o perímetro e a área do estábulo, com duas casas após a vírgula.
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        
        double L = t.nextDouble();
        
        double P = 4 * L;
        double A = L * L;
        
        System.out.printf("%.2f%n", P);
        System.out.printf("%.2f%n", A);
        
        t.close();
        
    }
}