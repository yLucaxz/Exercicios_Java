/* Bitor Velfort está entrando fundo na carreira de lutador de UFC e está conseguindo ganhar praticamente
 todas as suas lutas. Por causa disso, Bitor está querendo subir de nível na carreira, indo para os pesos 
 pesados. Sua tarefa é, dado um peso (somente a parte inteira), retornar esse valor em gramas, informar
  o novo peso sabendo que Bitor engordou 12% e, por fim, informar um novo peso dando uma porcentagem de
   peso ganho.
Entrada
Dois números inteiros, P (peso inicial) e N(porcentagem que Bitor engordou a mais)
0<P<200 | 0<N<=100
Saída
Peso inicial em gramas; Peso na qual Bitor terá engordado 12%; Novo peso, onde ele engordou a porcentagem
 dada pela variável N (se acumulando com o peso após ter engordado 12%).*/

 import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        
        int P = t.nextInt(); // peso inicial em kg
        int N = t.nextInt(); // porcentagem extra
        
        int PI = P * 1000; // em gramas
        double PP = P * 1.12; // peso depois dos 12%
        double NP = PP * (1 + N / 100.0); // peso final depois da porcentagem
        
        System.out.println("Gramas = " + PI + "g");
        System.out.printf("Peso depois dos 12%% = %.2fkg\n", PP);
        System.out.printf("Peso final = %.2fkg\n", NP);
        
        t.close();
    }
}