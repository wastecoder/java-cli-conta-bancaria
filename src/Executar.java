import java.util.Scanner;

public class Executar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContaBancaria cliente1 = new ContaBancaria();

        System.out.println("Iniciando o programa... Preencha os campos abaixo.");

        System.out.print("Digite o número da conta:\n>>");
        cliente1.setNumero(scanner.nextInt());
        scanner.nextLine(); // limpa o \n pendente

        System.out.print("Digite o nome da agência:\n>>");
        cliente1.setNomeAgencia(scanner.nextLine());

        System.out.print("Digite o nome do cliente:\n>>");
        cliente1.setNomeCliente(scanner.nextLine());

        System.out.print("Digite o saldo da conta:\n>>");
        cliente1.setSaldo(scanner.nextBigDecimal());

        System.out.println(cliente1);

        scanner.close();
    }
}
