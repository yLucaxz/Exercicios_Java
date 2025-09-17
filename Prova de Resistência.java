/*No Big Brother Brasil 2021 (BBB) acontecerá uma prova em que os participantes
 estarão posicionados em uma plataforma, em uma espécie de carrossel. Inicialmente
  divididos em duplas, os jogadores devem ficar em cima das casas, abraçados em 
  cilindros, enquanto a estrutura gira, em várias direções e velocidades.
Regra de saída: Só é permitida a saída da prova a cada 1 hora, sendo que o tempo
 de jogo não será compartilhado com os jogadores, apenas o horário de início da 
 prova, que será à meia noite do dia 24/03. A cada hora uma buzina irá tocar, 
 avisando que, quem quiser, poderá desistir e sair da prova.
 Quem resistir por mais tempo ganha a imunidade e o primeiro a sair vai direto 
 para o paredão. Porém, quem sair, independente de ser o último ou o primeiro, 
 e acertar o tempo em que ficou na prova, em minutos, ganha um carro 0km.
A prova tem duração máxima de 24 horas. Se o tempo acabar e ainda houver 
participantes resistindo, todos os remanescentes serão imunizados.
Faça um programa que ajude a produção do BBB a calcular quantos minutos
 os jogadores resistiram ao sair da prova.
Entrada
Um número inteiro N (sendo 0 <= N < 25) que representa a quantidade 
de horas que o jogador resistiu.
Saída
Mostre o tempo de resistência em minutos. */

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner t = new Scanner (System.in);
        
        int N = t.nextInt();
        
        int M = N * 60;
        
        System.out.println(M + " minutos");
        
    } 
}