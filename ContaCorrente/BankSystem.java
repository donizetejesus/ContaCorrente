public class BankSystem {
    public static void main(String[] args) {
      
        ContaCorrente conta1 = new ContaCorrente("54321-6", "008", "Donizete Jesus", "054368368-80", 7894.40);
        ContaCorrente conta2 = new ContaCorrente("12345-6", "008", "Bolsonaro", "054368358-80", 5000.00);

        System.out.println("--- Dados das Contas ---");
        System.out.printf("Titular conta 1: %s%n", conta1.getTitular());
        System.out.printf("Agência conta 1: %s%n", conta1.getAgencia());
        System.out.printf("Número conta 1: %s%n", conta1.getNumeroConta());
        System.out.printf("CPF conta 1: %s%n", conta1.getCpf());
        System.out.printf("Saldo conta 1: R$ %.2f%n", conta1.getSaldo());

        System.out.println();
        System.out.printf("Titular conta 2: %s%n", conta2.getTitular());
        System.out.printf("Agência conta 2: %s%n", conta2.getAgencia());
        System.out.printf("Número conta 2: %s%n", conta2.getNumeroConta());
        System.out.printf("CPF conta 2: %s%n", conta2.getCpf());
        System.out.printf("Saldo conta 2: R$ %.2f%n", conta2.getSaldo());

        if (conta1 == conta2) {
            System.out.println("\nAs contas são iguais (mesmo objeto)");
        } else {
            System.out.println("\nAs contas são diferentes (objetos distintos)");
        }

        System.out.println(conta1);
        System.out.println(conta2);

        
        System.out.println("\n--- Operações ---\n");

        
        if (conta1.depositar(500.00)) {
            System.out.println("Depósito de R$ 500,00 realizado na conta 1.");
        }
        System.out.printf("Saldo conta 1 após depósito: R$ %.2f%n", conta1.getSaldo());

        
        if (conta1.sacar(50.00)) {
            System.out.println("Saque de R$ 50,00 realizado na conta 1.");
        } else {
            System.out.println("Falha no saque da conta 1.");
        }
        System.out.printf("Saldo conta 1 após saque: R$ %.2f%n", conta1.getSaldo());

        
        if (conta1.transferir(conta2, 500.00)) {
            System.out.println("Transferência de R$ 500,00 da conta 1 para a conta 2 efetuada.");
        } else {
            System.out.println("Transferência não realizada (saldo insuficiente?).");
        }
        System.out.printf("Saldo conta 1 após transferência: R$ %.2f%n", conta1.getSaldo());
        System.out.printf("Saldo conta 2 após receber transferência: R$ %.2f%n", conta2.getSaldo());

        
        if (conta2.sacar(1000.00)) {
            System.out.println("Saque de R$ 1000,00 realizado na conta 2.");
        }
        System.out.printf("Saldo conta 2 após saque: R$ %.2f%n", conta2.getSaldo());

       
        System.out.println("\n--- Tentativa de transferência com saldo insuficiente ---\n");
        if (conta1.transferir(conta2, 10000.00)) {
            System.out.println("Transferência de R$ 10000,00 realizada (inesperado!).");
        } else {
            System.out.println("Transferência de R$ 10000,00 não realizada (saldo insuficiente).");
        }
        System.out.printf("Saldo conta 1 após tentativa: R$ %.2f%n", conta1.getSaldo());
        System.out.printf("Saldo conta 2 após tentativa: R$ %.2f%n", conta2.getSaldo());
    }
}
