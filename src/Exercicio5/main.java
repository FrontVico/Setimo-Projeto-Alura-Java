package Exercicio5;

public class main {
    static void main() {

        Funcionario colaborador = new Funcionario();
        colaborador.nome = "Júlia Oliveira";
        colaborador.cargo = "Desenvolvedor Júnior";
        colaborador.nivelAcesso = 1;

        colaborador.exibirAntes("Desenvolvedor Pleno", 2);
    }
}
