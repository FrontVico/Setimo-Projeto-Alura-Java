package Exercicio7;

public class ItemEstoque {
    String nome;
    int estoque;

    void vender (int qtntdVendas) {
        if (estoque >= qtntdVendas) {
            estoque -= qtntdVendas;
            System.out.printf("Venda Realizada com sucesso! Quantidade Disponvel ainda: %d %n", estoque);
        }
        else {
            System.out.println("Estoque insuficiente");
        }
    }
}
