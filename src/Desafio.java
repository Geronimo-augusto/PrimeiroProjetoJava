import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        
        Scanner dado = new Scanner(System.in);
        double valor =0;
        double saldo = 2500;
        String nome = "Jacqueline Oliveira";
        String tipoConta = "Corrente";
        int escolha = 0 ;

        while (escolha != 4) {
            if (escolha != 4){
                System.out.println("****************************");
                System.out.println("Dados iniciais do cliente: ");
                System.out.println("");
                System.out.println("Nome: " + nome);
                System.out.println("Tipo De Conta: " + tipoConta);
                System.out.println("Saldo: " + saldo);
                System.out.println("****************************");
                System.out.println("");
                System.out.println("Operaçoes");
                System.out.println("1- Consultar saldos");
                System.out.println("2- Receber valor");
                System.out.println("3- Transferir valor");
                System.out.println("4- Sair");          
                System.out.println("Digite a opçao desejado: ");          
                escolha = dado.nextInt();

                switch (escolha) {
                    case 1:
                        System.out.println("Saldo disponivel é de: " + saldo );
                        break;
                    case 2:
                        System.out.println("Informe o valor a receber:");
                        valor = dado.nextDouble();
                        saldo = valor+saldo;
                        System.out.println("Saldo atualizado R$: " + saldo);
                        break;
                    case 3:
                        System.out.println("Informe o valor que deseja trasnferir: ");
                        valor = dado.nextDouble();
                        
                        if(valor <= saldo){
                            saldo = saldo - valor;
                            System.out.println("Saldo atualizado R$: " + saldo);
                        } else{ 
                            System.out.println("Saldo insuficiente");
                        }

                        break;
                    case 4:
                        System.out.println("Adios");
                        break;
                
                    default:
                        System.out.println("Opçao invalida");
                        break;
                }
            }
        }
    }
}
