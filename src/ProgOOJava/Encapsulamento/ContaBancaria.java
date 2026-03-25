package Encapsulamento;

/**
 * CONCEITO: Encapsulamento é a técnica de esconder os detalhes internos 
 * de uma classe e proteger os dados, expondo apenas o que é necessário.
 */
public class ContaBancaria {

    // 1. ATRIBUTOS PRIVADOS (private): 
    // Restringe o acesso direto. Ninguém fora desta classe pode ler ou alterar
    // o saldo ou o nome sem passar pelos métodos de validação.
    private String nomeTitular;
    private String cpfTitular;
    private double saldo;

    // 2. ACESSO DEFAULT (Padrão de Pacote):
    // Sem modificador. Visível apenas para classes dentro do mesmo pacote (ProgOOJava.Encapsulamento).
    String tipoconta = "Conta Corrente";

    // 3. ATRIBUTO PROTEGIDO (protected):
    // Visível para o pacote e para subclasses, mesmo que estejam em outros pacotes.
    protected String agencia = "0001";

    // CONSTRUTOR:
    // Observe que usamos os métodos SET aqui dentro. Isso garante que as regras de
    // validação sejam aplicadas logo no momento da criação do objeto.
    public ContaBancaria(String nomeTitular, String cpfTitular, double saldo) {
        setNomeTitular(nomeTitular);
        setCpfTitular(cpfTitular);
        setSaldo(saldo);
    }

    // --- MÉTODOS GETTERS E SETTERS (Interface Pública) ---

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String novonome) {
        // Validação: O encapsulamento impede que o nome seja salvo como nulo ou vazio.
        if (novonome != null && !novonome.isBlank()) {
            this.nomeTitular = novonome.trim();
        } else {
            this.nomeTitular = "Titular não informado.";
        }
    }

    public String getCpfTitular() {
        // Encapsulamento de saída: Não retornamos o dado real, mas sim uma máscara
        // para proteger a privacidade do usuário.
        return Mascara(cpfTitular);
    }

    public void setCpfTitular(String novocpf) {
        if (novocpf == null) {
            this.cpfTitular = "";
        } else {
            // Limpeza de dados: Remove caracteres não numéricos antes de salvar.
            this.cpfTitular = novocpf.replaceAll("\\D", "");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    // SetSaldo privado ou controlado evita que alguém "brote" dinheiro do nada.
    public void setSaldo(double novoSaldo) {
        this.saldo = Math.max(0.0, novoSaldo);
    }

    // --- MÉTODOS DE REGRA DE NEGÓCIO ---

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public boolean sacar(double valor) {
        // Lógica Interna: O mundo externo não precisa saber como o cálculo é feito,
        // apenas se o saque foi bem sucedido (true) ou não (false).
        if (valor > 0 && valor <= saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    // Getters e Setters para atributos com menor restrição
    public String getTipoconta() { return tipoconta; }
    public void setTipoconta(String tipoconta) { this.tipoconta = tipoconta; }

    public String getAgencia() { return agencia; }
    public void setAgencia(String agencia) { this.agencia = agencia; }

    // --- MÉTODO PRIVADO (private) ---
    // Este método é um "ajudante" interno. Como ele só serve para a lógica 
    // interna da classe, ele não deve ser exposto para quem usa o objeto.
    private String Mascara(String cpfApenasDigitos) {
        if (cpfApenasDigitos == null || cpfApenasDigitos.length() < 3) {
            return "** cpf inválido **";
        }
        if (cpfApenasDigitos.length() == 11) {
            return cpfApenasDigitos.substring(0, 3) + ".***.***-**";
        }
        return "***.***.***-**";
    }

    public void exibirResumo() {
        System.out.println("\n===== RESUMO DA CONTA =====");
        System.out.println("Nome do titular: " + getNomeTitular());
        System.out.println("CPF do titular: " + getCpfTitular());
        System.out.printf("Saldo: R$ %.2f%n", getSaldo()); 
        System.out.println("Agencia: " + getAgencia());
        System.out.println("Tipo de conta: " + getTipoconta());
        System.out.println("================================");
    }
};
