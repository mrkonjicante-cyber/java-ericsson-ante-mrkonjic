import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        reverseWords();
    }

    public static void reverseWords() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi rečenicu: ");
        String tekst = sc.nextLine();

        String[] nizRijeci = tekst.trim().split("\\s+");
        String rezultat = "";

        for (int i = nizRijeci.length - 1; i >= 0; i--) {
            rezultat += nizRijeci[i];

            if (i != 0) {
                rezultat += " ";
            }
        }

        System.out.println(rezultat);
        sc.close();
    }
}
