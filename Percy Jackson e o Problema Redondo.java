/*Percy Jackson, após salvar o Olimpo e fazer o trabalho sujo para os deuses, resolve se aposentar como herói
 e construir uma família com Annabeth. Após se casarem, eles descobrem que vão ter um filho, e Annabeth
 resolve projetar um quarto incrível para o bebê.
Percy ficou encarregado de montar um playground no quintal, mas ele é péssimo em geometria plana!
Sabe-se que o playground terá formato circular. Percy irá comprar dois materiais diferentes: um estofado macio,
 para forrar o chão e impedir que o bebê se machuque, e um cercado modulável para o contorno do playground.
  Com essas informações, ajude Percy, e calcule o perímetro do playground (tamanho do cercado) e a área do
   playground (tamanho do estofado).
Entrada
Um número de ponto flutuante de dupla precisão R representando o raio do playground. Considere 1 <= R <= 1000.
Saída
O perímetro do playground e a área do playground, ambos com duas casas após a vírgula (considere pi = 3,14). */

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        double R = t.nextDouble();
        
        double perimetro = (2 * 3.14) * R;
        double area = (R * R) * 3.14;
        
        System.out.printf("%.2f\n", perimetro);
        System.out.printf("%.2f\n", area);
        
        t.close();
    }
}
