import java.util.Scanner;

public class ExModulo5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja Bem-vindo ao cadastro de novos usuários");
        System.out.println("Digite o seu nome completo ");
        String nomeCompleto = scanner.nextLine();

        System.out.println("Digite seu CPF (apenas os números) ");
        long cpf = scanner.nextLong();
        scanner.nextLine(); //limpar o buff

        System.out.println("Qual o seu estado civil? ");
        String estadoCivil = scanner.nextLine();

        System.out.println("Qual a sua idade? ");
        int idade = scanner.nextInt();

        System.out.println("Qual o seu peso? ");
        float peso = scanner.nextFloat();

        System.out.println("Qual a sua altura ");
        float altura = scanner.nextFloat();

        scanner.close();

        System.out.println(
                "Nome: " + nomeCompleto +
                "\nCPF: " + cpf  +
                "\nEstado civil: " + estadoCivil +
                "\nIdade: " + idade  +
                "\nPeso: " + peso  +
                "\nAltura: " + altura
        );
    }
}