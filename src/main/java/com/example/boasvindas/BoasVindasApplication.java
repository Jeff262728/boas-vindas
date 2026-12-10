package com.example.boasvindas;

import java.util.Scanner;

public class BoasVindasApplication {
    static void main() {

        // Criando o Scanner para ler os dados
        Scanner scanner = new Scanner(System.in);

        // Mensagem de boas-vindas
        System.out.println("================================");
        System.out.println("  BEM-VINDO AO CADASTRO!");
        System.out.println("================================");

        // Recebendo os dados do usuário
        System.out.print("Digite seu nome completo: ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite seu peso (kg): ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura (m): ");
        double altura = scanner.nextDouble();

        // Consumindo a quebra de linha pendente
        scanner.nextLine();

        System.out.print("Digite seu estado civil: ");
        String estadoCivil = scanner.nextLine();

        // Exibindo os dados cadastrados
        System.out.println("\n================================");
        System.out.println("      DADOS CADASTRADOS");
        System.out.println("================================");

        System.out.println("Nome completo: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Estado civil: " + estadoCivil);

        System.out.println("================================");
        System.out.println("Cadastro realizado com sucesso!");

        scanner.close();
    }
}
