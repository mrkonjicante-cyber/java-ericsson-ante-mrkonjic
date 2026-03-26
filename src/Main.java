import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Unesite putanju do originalne datoteke:");
            String sourcePath = input.nextLine();
            File sourceFile = new File(sourcePath);

            if (!sourceFile.exists()) {
                System.out.println("Greška: Izvorna datoteka ne postoji!");
                return;
            }

            System.out.println("Unesite putanju i naziv destinacijske datoteke:");
            String destPath = input.nextLine();
            File destFile = new File(destPath);

            if (destFile.exists()) {
                System.out.println("Datoteka već postoji. Želite li je prepisati? (D/N)");
                String odgovor = input.nextLine();

                if (!odgovor.equalsIgnoreCase("D")) {
                    System.out.println("Prekid operacije. Odaberite drugo ime.");
                    return;
                }
            }

            try (
                    FileInputStream fis = new FileInputStream(sourceFile);
                    FileOutputStream fos = new FileOutputStream(destFile)
            ) {
                int byteData;
                while ((byteData = fis.read()) != -1) {
                    fos.write(byteData);
                }
            }

            System.out.println("Kopiranje završeno!");

            if (destFile.exists()) {
                System.out.println("Kopija uspješno kreirana!");
            } else {
                System.out.println("Greška pri kopiranju!");
            }

            System.out.println("Želite li izbrisati kopiju datoteke (D/N)?");
            String odgovor = input.nextLine();

            if (odgovor.equalsIgnoreCase("D")) {
                if (destFile.exists()) {
                    if (destFile.delete()) {
                        System.out.println("Datoteka je obrisana.");
                    } else {
                        System.out.println("Neuspješno brisanje datoteke.");
                    }
                } else {
                    System.out.println("Datoteka ne postoji.");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Greška: Datoteka nije pronađena ili nemate prava pristupa.");
        } catch (IOException e) {
            System.out.println("Greška pri čitanju/pisanju datoteke.");
        } catch (Exception e) {
            System.out.println("Neočekivana greška: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}