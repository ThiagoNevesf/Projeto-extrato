import java.util.Scanner;

public class Extrato {
    public static void main(String[] args) {
        String nome = "Thiago Neves";
        String tipoDeConta = "Corrente";
        double saldo = 2000.99;
        int opcaoEscolhida = 0;
        int senha = 8030;

        System.out.println("------------------------------------------------");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo conta: " + tipoDeConta);
        System.out.println("Saldo inicial: " + saldo);
        System.out.println("------------------------------------------------");

        String menu = """
                
                ------------------------------
                ** Selecione uma Operação **  
                                              
                1. Consultar Saldo.           
                2. Depositar Valor.
                3. Transferir Valor.
                4. Sair.
                ------------------------------
                
                """;
        Scanner leitura = new Scanner(System.in);

        while (opcaoEscolhida != 4) {
            System.out.println(menu);
            opcaoEscolhida = leitura.nextInt();

            if (opcaoEscolhida == 1) {   /// OPÇÃO 1
                System.out.println("Digite a senha:");
                int senhaDigitada = leitura.nextInt();
                    if (senhaDigitada == senha) {
                        System.out.println("Saldo disponível: " + saldo);
                    } else {
                    System.out.println("Senha incorreta! Tente novamente.");
                    }
            }

            else if (opcaoEscolhida == 2) {     /// OPÇÃO 2
                System.out.println("Digite a senha:");
                int senhaDigitada = leitura.nextInt();
                    if (senhaDigitada == senha) {
                        System.out.println("Digite o valor do depósito: ");
                        double deposito = leitura.nextDouble();
                        if (deposito <= 0) {
                            System.out.println("Erro ao depositar, tente novamente!");
                        } else {
                            saldo += deposito;
                            System.out.println("Saldo Atual: " + saldo);
                        }
                    } else {
                        System.out.println("Senha incorreta! Tente novamente.");
                    }
            }

            else if (opcaoEscolhida == 3) {    ///OPÇÃO 3
                System.out.println("Digite a senha:");
                int senhaDigitada = leitura.nextInt();
                if (senhaDigitada == senha) {
                    System.out.println("Selecione o valor da transferência: ");
                    double transferencia = leitura.nextDouble();

                        if (transferencia <= 0) {
                            System.out.println("O valor da transferência deve ser maior que zero.");

                        } else if (transferencia > saldo) {
                        System.out.println("Saldo insuficiente! Tente novamente.");

                        } else {
                            saldo -= transferencia;
                            System.out.println("Saldo atualizado: " + saldo);
                        }
                } else {
                    System.out.println("Senha incorreta! Tente novamente.");
                }


            }

            else if (opcaoEscolhida != 4){   ///OPÇÃO 4
                System.out.println("Opção inválida!");
            } else {
                System.out.println("Até logo");
            }
        }
        leitura.close();
    }
}