package Exercicio7;

public class main {
    static void main() {
        ItemEstoque item = new ItemEstoque();
        item.nome = "Camiseta";
        item.estoque = 10;

        item.vender(11);
        item.vender(10);

    }
}
