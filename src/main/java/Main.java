import java.util.Scanner;

public class Main {

    static String normalizuj(String s) {
        StringBuilder wynik = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                wynik.append(Character.toLowerCase(c));
            }
        }
        return wynik.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj tekst: ");
        String tekst = sc.nextLine();

        System.out.println("DEBUG tekst = [" + tekst + "]");

        if (tekst.length() < 10) {
            System.out.println("Tekst za krotki!");
            sc.close();
            return;
        }

        // Odwrócony tekst
        String odwrocony = new StringBuilder(tekst).reverse().toString();
        System.out.println("Odwrocony: " + odwrocony);

        // Palindrom
        String norm = normalizuj(tekst);
        String normRev = new StringBuilder(norm).reverse().toString();

        if (norm.equals(normRev)) {
            System.out.println("A oto palindrom");
        } else {
            System.out.println("Nie jest palindromem");
        }

        System.out.println("Liczba znakow: " + tekst.length());

        sc.close();
    }
}