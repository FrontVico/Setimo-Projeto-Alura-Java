package Exercicio6;

public class Tarefa {
    String descricao;
    boolean concluida;

    void exibir () {
        if (concluida) {
            System.out.println("Tarefa: " + descricao + " Condição: Finalizada");
        }
        else {
            System.out.println("Tarefa: " + descricao + " Condição: Pendente");
        }
    }
}
