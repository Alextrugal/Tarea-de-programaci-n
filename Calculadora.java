import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Menú ");
        System.out.println("11 Suma");
        System.out.println("12 Resta");
        System.out.println("13 Multiplicación");
        System.out.println("14 División");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();

        System.out.print("Dígite su primer número: ");
        double num1 = sc.nextDouble();
        System.out.print("Dígite se segundo número: ");
        double num2 = sc.nextDouble();

        double resultado = 0;

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Error: No se puede dividir entre cero.");
                }
                break;
            default:
                System.out.println("Algo hiciste mal");
        }

        sc.close();
    }
}