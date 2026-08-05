package Exercicio1;

public class Produtos {
    String nome;
    double preco;
    int Estoque;

    public void info () {
        System.out.printf("O %s tem o valor de %.2f e no estoque existem %d", nome, preco, Estoque);
    }
}
