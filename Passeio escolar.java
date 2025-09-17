/*É final de ano e muitas escolas estão realizando passeios com as suas turmas com o objetivo de comemorar
 a formatura dos alunos. Pensando nisso, o parque PortAventura decidiu dar uma promoção, durante um mês,
  em seus quartos de hotéis. O hotel do parque possui 42 quartos e o desconto aplicado foi de 22%. 
  A ocupação média do hotel é de 40% e a expectativa é aumentar para 70%.
Entrada
 Ponto flutuante X(valor da diária), onde  X>0
Saída
 Você deverá mostrar o valor da diária no período da promoção, o valor médio arrecadado sem a promoção durante
  um mês, o valor médio arrecadado com a promoção durante um mês e o lucro ou prejuízo mensal com a promoção,
   nesta ordem e todos com 2 casas decimais após a vírgula. */

   import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        double valorDiaria = t.nextDouble();
        
        double valorPromocao = valorDiaria * 0.78; // 22% desconto
        double valorSemPromocao = valorDiaria * (42 * 0.40) * 30;
        double valorComPromocao = valorPromocao * (42 * 0.70) * 30;
        double diferenca = valorComPromocao - valorSemPromocao;
        
        System.out.printf("R$ %.2f\n", valorPromocao);
        System.out.printf("R$ %.2f\n", valorSemPromocao);
        System.out.printf("R$ %.2f\n", valorComPromocao);
        System.out.printf("R$ %.2f\n", diferenca);
    }
}