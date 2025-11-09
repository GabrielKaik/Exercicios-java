package io;
import java.util.Scanner;

public class EntradaSaida {
    public static void main(String[] args)
    {
        //iniciar scaner
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digita seu nome ai");
        String nome = scanner.nextLine();

        System.out.println("Digita sua idade ai");
        int idade = scanner.nextInt();

        System.out.println("Ola Sr(a)" + nome + " de idade: " + idade + " anos");

        //encerrar scanner
        scanner.close();
    }
}
