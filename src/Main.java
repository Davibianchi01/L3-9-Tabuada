import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        while (true) {
            System.out.print("Digite um número inteiro entre 1 e 10 para ver a tabuada: ");
            numero = scanner.nextInt();
            if (numero >= 1 && numero <= 10) break;
            System.out.println("Número inválido! Tente novamente.");
        }

        System.out.println("Tabuada de " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
}
