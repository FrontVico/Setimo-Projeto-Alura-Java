package Exercicio2;

public class Livro {
    String titulo;
    String autor;
    int paginas;

    public void info() {
        System.out.printf("\"%s\" de %s com %d páginas %n", titulo, autor, paginas);
    }
}
