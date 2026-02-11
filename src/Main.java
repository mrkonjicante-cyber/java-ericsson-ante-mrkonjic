import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        characterCounter(sc);
        sc.close();
    }

    public static void characterCounter(Scanner sc) {

        System.out.print("Unesi string: ");
        String unos = sc.nextLine();

        int slova = 0, brojevi = 0, ostalo = 0;

        char[] znakovi = unos.toCharArray();

        for (int i = 0; i < znakovi.length; i++) {
            char znak = znakovi[i];

            if (Character.isLetter(znak)) {
                slova++;
            } else if (Character.isDigit(znak)) {
                brojevi++;
            } else {
                ostalo++;
            }
        }

        System.out.println("Slova: " + slova);
        System.out.println("Brojevi: " + brojevi);
        System.out.println("Ostali znakovi: " + ostalo);
    }
}
