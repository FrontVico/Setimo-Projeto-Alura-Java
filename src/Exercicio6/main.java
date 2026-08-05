package Exercicio6;

import java.util.ArrayList;
import java.util.List;

public class main {
    static void main() {
        Tarefa t1 = new Tarefa();
        t1.descricao = "Estudar Java ";
        t1.concluida = false;

        Tarefa t2 = new Tarefa();
        t2.descricao = "Fazer exercícios ";
        t2.concluida = true;

        List<Tarefa> lista = new ArrayList<>();
        lista.add(t1);
        lista.add(t2);

        for (Tarefa t : lista) {
            t.exibir();
        }
    }
}
