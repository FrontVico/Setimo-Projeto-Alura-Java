package Exercicio3;

public class User {
    double saldo;
    double zerarsaldo = (saldo - saldo);

    public void info () {
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
        System.out.println("Saldo zerado: " + zerarsaldo);
    }
}
