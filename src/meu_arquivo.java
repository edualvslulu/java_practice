package src;
import java.util.Scanner;
public class meu_arquivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();
        System.out.println("Olá, " + nome + "! Bem-vindo ao Java.");
        System.out.println("Digite a sua idade:");
        int idade = sc.nextInt();

        if (idade < 18) {
        System.out.println("Voce é menor de idade.");

    }

  else {
        System.out.println("Voce é maior de idade.");
}
    sc.close();
}
    }