package esercizio;

public class Fibonacci {
    public void MostraSequenza(){
        int[] array = {};
        int numero = 0;
        int numero2 = 1;

        while (numero < 100 || numero2 < 100) {
            System.out.println(numero);
            int somma = numero + numero2;
            numero = numero2;
            numero2 = somma;
        }
    }
}
