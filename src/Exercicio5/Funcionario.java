package Exercicio5;

public class Funcionario {
    String nome;
    String cargo;
    int nivelAcesso;

    public void exibirAntes (String novoCargo, int novoNivel) {
        System.out.println("------ Antes ------");
        System.out.printf("Funcionário: %s %n", nome);
        System.out.printf("Cargo: %s %n", cargo);
        System.out.printf("Nivel de acesso: %d %n", nivelAcesso);

        cargo = novoCargo;
        nivelAcesso = novoNivel;

        System.out.println("");
        System.out.println("--- Após atualização ---");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Nível de acesso: " + nivelAcesso);

    }

}
