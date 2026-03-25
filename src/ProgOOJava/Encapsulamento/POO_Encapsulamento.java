package Encapsulamento;
import java.util.Scanner;

public class POO_Encapsulamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite o nome do titular: ");
        String nome = sc.nextLine();
        System.out.println("Digite o CPF do titular:");
        String cpf = sc.nextLine();
        System.out.println("Digite o saldo inicial: ");
        double saldo = sc.nextDouble();

        /* * 1. ABSTRAÇÃO E CONSTRUTOR:
         * Ao instanciar a conta, passamos os dados brutos. O encapsulamento começa aqui:
         * o construtor da classe ContaBancaria usa os métodos 'set' internamente 
         * para garantir que os dados entrem "limpos" e validados desde o nascimento do objeto.
         */
        ContaBancaria conta = new ContaBancaria(nome, cpf, saldo);
        
        // 2. INTERFACE PÚBLICA:
        // O método exibirResumo() é a forma controlada de ler os dados.
        // O main não acessa 'conta.saldo' diretamente (o que seria perigoso).
        conta.exibirResumo();
        
        /* * 3. CONTROLE DE REGRAS DE NEGÓCIO:
         * O encapsulamento permite que a classe decida se uma operação é permitida.
         * Note que o 'main' não subtrai o valor do saldo; ele PEDE para a conta sacar.
         */
        conta.depositar(100.00);
        System.out.println("Após depósito de R$100,00: ");
        
        // O método sacar() retorna um booleano. 
        // Isso esconde a lógica complexa de verificação de saldo dentro da classe ContaBancaria.
        boolean saque1 = conta.sacar(50.0);
        if(saque1) {
            System.out.println("Saque de r$50,00 executado com sucesso!");
        } else {
            System.out.println("Falha ao sacar.");
        }

        /* * 4. PROTEÇÃO DE ESTADO:
         * Aqui testamos o saque de 1100.00. 
         * Graças ao encapsulamento, o saldo NUNCA ficará negativo, pois a lógica 
         * dentro do método sacar() bloqueia a operação se o valor for maior que o saldo.
         */
        boolean saque2 = conta.sacar(1100.00);
        if(saque2) {
            System.out.println("Saque de R$1100,00 executado com sucesso!");
        } else {
            System.out.println("Falha ao sacar (Saldo insuficiente ou valor inválido).");
        }

        /* * 5. ALTERAÇÃO SEGURA (SETTERS):
         * Quando usamos setNomeTitular, a classe pode aplicar filtros (como o .trim() 
         * ou verificar se o nome é nulo) antes de realmente salvar a informação.
         */
        conta.setNomeTitular("Novo Titular");
        System.out.println("\n Após alterar o nome do titular: ");
        conta.exibirResumo();

        sc.close();
    }
}
