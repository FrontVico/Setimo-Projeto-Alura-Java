package Exercicio4;

import java.util.Scanner;

public class main {
    static void main() {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Qual o setor está com a temperatura irregular? EX: A, B, C");
        String setor = leitura.nextLine();

        System.out.println("Qual a temperatura que se encontra no Setor "+ setor +"?");
        Double temp = leitura.nextDouble();

        if (temp > 37.5) {
            System.out.println("A temperatura está em: " + temp +" no Setor " + setor);
            System.out.println("muy caliente");
        }
        else if (temp < 37.5 && temp > 25) {
            System.out.println("A temperatura está em: " + temp +" no Setor " + setor);
            System.out.println("Temperatura Ambiente");
        }
        else {
            System.out.println("A temperatura está em: " + temp +" no Setor " + setor);
            System.out.println("Aumente o termostato, está frio e inadequado!");
        }
    }
}
