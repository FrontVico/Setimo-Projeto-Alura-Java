

public class Main {

    // criação de users
     public static void main() {
        Funcionario funcionario1 = new Funcionario();
             funcionario1.nome = "Ana";
             funcionario1.cargo = "Auxiliar";
             funcionario1.salario = 1600;

         Funcionario funcionario2 = new Funcionario();
             funcionario2.nome = "João";
             funcionario2.cargo = "Assistente";
             funcionario2.salario = 2600;

             funcionario1.exibirInfo();
             funcionario2.reajuste(5);
    }
}
