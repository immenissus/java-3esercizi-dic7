
package esercizio;

import java.util.ArrayList;
import java.util.Scanner;

public class Nomi {

    ArrayList<String> nomi = new ArrayList<String>();

    public void inserisciNomi(Scanner input) {

        System.out.println("Inserisci un nome:");

        String nome = input.nextLine();

        while (!nome.equals("stop")) {
            nomi.add(nome);

            System.out.println("Inserisci un altro nome (stop per terminare):");
            nome = input.nextLine();
        }
    }

    public void stampaNomi() {

        for (String nome : nomi) {
            System.out.println(nome);
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Nomi elenco = new Nomi();

        elenco.inserisciNomi(input);

        System.out.println("Elenco dei nomi inseriti: ");

        elenco.stampaNomi();

        input.close();
    }
}
