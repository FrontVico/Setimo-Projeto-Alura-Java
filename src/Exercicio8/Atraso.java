package Exercicio8;

public class Atraso {
    String titulo;
    int diasAtraso;

    void exibirDetalhes() {
        double multa = diasAtraso * 2.50;
        System.out.printf("Livro: %s | Multa por %d dias de atraso: R$ %.2f%n", titulo, diasAtraso, multa);
    }
}
