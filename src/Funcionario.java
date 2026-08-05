public class Funcionario {
    String nome;
    String cargo;
    double salario;

    public void exibirInfo () {
        System.out.printf("Funcionário %s - Cargo %s - Salário %.2f %n", nome, cargo, salario);
    }

    public void reajuste (double percentual) {
        salario += salario * (percentual / 100);
        System.out.printf("%s teve um reajuste de salário, e foi para %.2f %n", nome, salario);
    }
}
