/*Marcelo está jogando Minecraft pela primeira vez e, para ajudar em uma construção sua, ele precisa saber a distância entre dois pontos (blocos) no mapa. Construa um algoritmo que, tendo como entrada dois pontos no mapa (P e Q), informe a distâncias entre eles.
Entrada
4 números inteiros, x1/y1/x2/y2 (nesta ordem), que representarão os pontos no mapa. -5000<x1,x2,y1,y2<5000.

OBS: ((X2-X1)²-(Y2-Y1)²)>0  Para que o resultado dentro da raiz resulte em um valor positivo.
Saída
Imprimir, com 2 casas decimais, a distância entre os pontos, dada pela fórmula: 

D = V(x2 - x1)2 - (y1 -y2)2 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        int X1 = t.nextInt();
        int Y1 = t.nextInt();
        int X2 = t.nextInt();
        int Y2 = t.nextInt();

        double X21 = X2 - X1;
        double Y21 = Y2 - Y1;

        double distancia = Math.sqrt(Math.abs(X21 * X21 - Y21 * Y21)); // raiz de valor positivo

        System.out.printf("%.2f\n", distancia);

        t.close();
    }
}