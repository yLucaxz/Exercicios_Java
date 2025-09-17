/*É época de olimpíadas e para isso resolveram construir um hotel para os visitantes que irão ver os jogos.
 Por causa da alta concorrência com outros hotéis, o gerente decidiu oferecer um desconto de 25% para aquele 
 final de semana.
  Seu papel é, dado o número de apartamentos do hotel e o valor da diária por apartamento, informar: 
  o valor promocional da diária; Valor total a ser arrecadado caso a ocupação total (100%) seja atingida;
   Valor a ser arrecadado caso a ocupação seja de somente 70%; Valor que o hotel deixará de arrecadar por causa
    da promoção, caso a ocupação seja de 100%.
Entrada
Número inteiro X, que será o número de apartamentos do hotel e um valor flutuante de dupla precisão Y, que
 representa o valor da diária de cada apartamento por fim de semana. 0<X<=100 | 0<Y<=300
Saída
Valor da diária com a promoção; Valor arrecadado caso todos os apartamentos estejam ocupados; Valor arrecadado 
caso 70% dos apartamentos estejam ocupados; Valor que o hotel vai deixar de ganhar por causa da promoção 
(levando em conta que todos os apartamentos estejam ocupados). */

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        int X = t.nextInt();
        int Y = t.nextInt();
        
       double VP = Y - (Y * 0.25);//Valor promoção
       double TA = X * VP; //Valor total apartamentos
       double VA = (X * 0.70) * VP;//70% dos aps alugados
       double VD = (Y * 0.25) * X;//Valor perdido
       
       System.out.printf("R$ %.2f\n", VP);
       System.out.printf("R$ %.2f\n", TA);
       System.out.printf("R$ %.2f\n", VA);
       System.out.printf("R$ %.2f\n", VD);
        
    }
}