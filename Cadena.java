import java.util.Scanner;

public class Cadena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dígite una palabra o una frase: ");
        String texto = sc.nextLine();

        String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido += texto.charAt(i);
        }

        System.out.println("Texto invertido: " + invertido);

        sc.close();
    }
}