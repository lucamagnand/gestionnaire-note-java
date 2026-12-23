import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static double[] notes = new double[100];
    static int nombre = 0;

    static void ajouterNote() {
        if (nombre == notes.length) {
            System.out.println("Tableau plein.");
            return;
        }

        System.out.print("Note sur 20 : ");

        try {
            double note = Double.parseDouble(scanner.nextLine().replace(',', '.'));

            if (!Double.isFinite(note) || note < 0 || note > 20) {
                System.out.println("Note invalide.");
                return;
            }

            notes[nombre] = note;
            nombre++;

        } catch (NumberFormatException e) {
            System.out.println("Note invalide.");
        }
    }

    static void afficherNotes() {
        System.out.println("Notes :");

        for (int i = 0; i < nombre; i++) {
            System.out.println(notes[i]);
        }
    }

    static void afficherMoyenne() {
        if (nombre == 0) {
            System.out.println("Aucune note.");
            return;
        }

        double somme = 0;

        for (int i = 0; i < nombre; i++) {
            somme += notes[i];
        }

        System.out.println("Moyenne : " + somme / nombre);
    }

    static void afficherExtremes() {
        if (nombre == 0) {
            System.out.println("Aucune note.");
            return;
        }

        double min = notes[0];
        double max = notes[0];

        for (int i = 1; i < nombre; i++) {
            if (notes[i] < min) {
                min = notes[i];
            }

            if (notes[i] > max) {
                max = notes[i];
            }
        }

        System.out.println("Minimum : " + min);
        System.out.println("Maximum : " + max);
    }

    public static void main(String[] args) {
        ajouterNote();
        ajouterNote();
        afficherNotes();
        afficherMoyenne();
        afficherExtremes();
    }
}