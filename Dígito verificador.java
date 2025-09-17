/*Carlos está fazendo uma aposta com seu amigo. Sua aposta é que, quem acertar qual o dígito verificador de
 um número de 3 dígitos, não precisará pagar a conta do bar.
O dígito verificador é calculado da seguinte forma:
Exemplo: número: 235
• somar o número da conta com o seu inverso: 235 + 532 = 767
• multiplicar cada dígito pela sua ordem posicional e somar estes resultados: 7 6 7
(7 * 1) + (6 * 2) + (7 * 3) = 40
• o último dígito desse resultado é o dígito verificador da conta (40 -> 0)
Entrada
Inteiro X, que será, obrigatoriamente, um número de 3 dígitos ( 100<=X<=999)
Saída
Dígito verificador da conta, que é calculado conforme o exemplo acima.
OBS: Não são considerados os casos onde a soma do número com seu inverso resulta em um número maior que 1000. */

import java.util.Scanner;

public class Main { // Use "Main" se for ambiente online
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt(); // número de 3 dígitos

        // Separar dígitos do número
        int centenas = X / 100;
        int dezenas = (X / 10) % 10;
        int unidades = X % 10;

        // Criar número invertido
        int invertido = unidades * 100 + dezenas * 10 + centenas;

        // Somar número com invertido
        int soma = X + invertido;

        // Separar dígitos da soma
        int sCentenas = soma / 100;
        int sDezenas = (soma / 10) % 10;
        int sUnidades = soma % 10;

        // Multiplicar pelo índice e somar
        int total = (sCentenas * 1) + (sDezenas * 2) + (sUnidades * 3);

        // Último dígito é o verificador
        int digitoVerificador = total % 10;

        System.out.println(digitoVerificador);
    }
}