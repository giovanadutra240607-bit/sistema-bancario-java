import java.util.Scanner;

public class SistemaBanco {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean contaCriada = false;
        String nome = "";
        double saldo = 0;
        double saldoInicial = 0;

        double divida = 0;
        int parcelas = 0;
        double valorParcela = 0;

        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            if (!contaCriada && opcao != 1 && opcao != 0) {
                System.out.println("Abra uma conta primeiro!");
                continue;
            }

            switch (opcao) {
                case 1:
                    if (contaCriada) {
                        System.out.println("Conta ja criada!");
                        break;
                    }

                    System.out.print("Digite seu nome: ");
                    nome = scanner.nextLine();

                    saldoInicial = lerDouble("Saldo inicial: ");

                    if (saldoInicial < 0) {
                        System.out.println("O saldo inicial nao pode ser negativo.");
                    } else {
                        saldo = saldoInicial;
                        contaCriada = true;
                        System.out.println("Conta criada com sucesso!");
                    }
                    break;

                case 2:
                    double valorDeposito = lerDouble("Digite o valor do deposito: ");

                    if (valorDeposito <= 0) {
                        System.out.println("Digite um valor de deposito maior que zero.");
                    } else {
                        saldo += valorDeposito;
                        System.out.println("Deposito realizado com sucesso!");
                    }
                    break;

                case 3:
                    double valorSaque = lerDouble("Digite o valor do saque: ");

                    if (valorSaque <= 0) {
                        System.out.println("Digite um valor de saque maior que zero.");
                    } else if (valorSaque <= saldo) {
                        saldo -= valorSaque;
                        System.out.println("Saque realizado com sucesso!");
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }
                    break;

                case 4:
                    double jurosAplicacao = 0.10;
                    saldo += saldo * jurosAplicacao;
                    System.out.println("Juros aplicado com sucesso!");
                    System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                    break;

                case 5:
                    if (divida > 0) {
                        System.out.println("Voce ja possui um emprestimo em aberto!");
                        break;
                    }

                    double emprestimo = lerDouble("Digite o valor do emprestimo: ");

                    if (emprestimo <= 0) {
                        System.out.println("O valor do emprestimo deve ser maior que zero.");
                        break;
                    }

                    int quantidadeParcelas = lerInteiro("Digite a quantidade de parcelas: ");

                    if (quantidadeParcelas <= 0) {
                        System.out.println("A quantidade de parcelas deve ser maior que zero.");
                        break;
                    }

                    double jurosEmprestimo = 0.10;
                    double total = emprestimo + (emprestimo * jurosEmprestimo);

                    saldo += emprestimo;
                    divida = total;
                    parcelas = quantidadeParcelas;
                    valorParcela = total / parcelas;

                    System.out.printf("Valor total do emprestimo: R$ %.2f%n", total);
                    System.out.printf("Valor da parcela: R$ %.2f%n", valorParcela);
                    System.out.printf("Valor liberado na conta: R$ %.2f%n", emprestimo);
                    break;

                case 6:
                    System.out.println("-- EXTRATO --");
                    System.out.println("Cliente: " + nome);
                    System.out.printf("Saldo inicial: R$ %.2f%n", saldoInicial);
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                    System.out.printf("Divida restante: R$ %.2f%n", divida);
                    System.out.println("Parcelas restantes: " + parcelas);
                    System.out.println("------------------");
                    break;

                case 7:
                    if (parcelas <= 0) {
                        System.out.println("Nenhuma parcela pendente.");
                    } else if (saldo < valorParcela) {
                        System.out.println("Saldo insuficiente para pagar a parcela.");
                    } else {
                        saldo -= valorParcela;
                        divida -= valorParcela;
                        parcelas--;

                        if (parcelas == 0 || divida < 0.01) {
                            divida = 0;
                            valorParcela = 0;
                            parcelas = 0;
                        }

                        System.out.println("Parcela paga com sucesso!");
                        System.out.printf("Parcelas restantes: %d%n", parcelas);
                        System.out.printf("Divida restante: R$ %.2f%n", divida);
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("-- MENU --");
        System.out.println("1 - Abrir conta");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Aplicar juros");
        System.out.println("5 - Simular emprestimo");
        System.out.println("6 - Extrato");
        System.out.println("7 - Pagar parcela");
        System.out.println("0 - Sair");
    }

    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);

        while (!scanner.hasNextInt()) {
            System.out.println("Digite um numero inteiro valido.");
            scanner.nextLine();
            System.out.print(mensagem);
        }

        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);

        while (!scanner.hasNextDouble()) {
            System.out.println("Digite um numero valido.");
            scanner.nextLine();
            System.out.print(mensagem);
        }

        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}
