import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            countCharacters(sc.nextLine());
        }
    }

    private static void countCharacters(String text) {

        System.out.print("Unesi string: ");

        int slova = 0;
        int brojevi = 0;
        int ostalo = 0;

        for (char znak : text.toCharArray()) {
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
