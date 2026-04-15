import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Defina o número base: ");
        int numero = scanner.nextInt();

        System.out.println("--- Resultado da Tabuada ---");
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.printf("%d x %d = %d%n", numero, i, resultado);
        }
        System.out.println("--- Tabuada Finalizada ---");

        scanner.close();
    }
}