package Exercicio9;

import java.util.ArrayList;

public class main {
    static void main() {
        Compras produto1 = new Compras();
        produto1.nome = "Mouse";
        produto1.qtd = 2;
        produto1.valor = 100;

        Compras produto2 = new Compras();
        produto2.nome = "Teclado";
        produto2.qtd = 1;
        produto2.valor = 200;

        ArrayList<Compras> carrinho = new ArrayList<>();
        carrinho.add(produto1);
        carrinho.add(produto2);

        double totalCompra = 0;
        for (Compras item : carrinho) {
            totalCompra += item.calcularTotal();
        }

        System.out.printf("Total da compra: R$ %.2f\n", totalCompra);

    }
}
