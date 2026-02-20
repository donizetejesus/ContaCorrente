public class ContaCorrente {

    public String numeroConta;
    public String agencia;
    public String titular;
    public String cpf;
    private double saldo;

    public ContaCorrente(String numeroConta, String agencia, String titular, String cpf, double saldoInicial) {
      
        if(numeroConta == null || numeroConta.isEmpty()) {
            throw new IllegalArgumentException("Número da conta não pode ser vazio.");
        }
        if(agencia == null || agencia.isEmpty()) {
            throw new IllegalArgumentException("Agência não pode ser vazia.");
        }
        if(titular == null || titular.isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser vazio.");
        }
        if(cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF não pode ser vazio.");
        }  
        this.numeroConta = numeroConta;
        this.agencia = agencia;     
        this.titular = titular;
        this.cpf = cpf;
        this.saldo = saldoInicial >= 0 ? saldoInicial : 0;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getTitular() {
        return titular;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSaldo() {
        return saldo;
    }


    public boolean sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque deve ser positivo.");
        }
        if (saldo >= valor) {
            saldo -= valor;
            return true;
            
        } 
         return false;
    }

    public boolean depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de depósito deve ser positivo.");
        } else {
            saldo += valor;
            return true;
        }
    }

    public boolean transferir(ContaCorrente destino, double valor) {
        if (destino == null) {
           throw new IllegalArgumentException("Conta de destino inválida.");
        }
        if (this.sacar(valor)) {
            destino.depositar(valor);
            
            return true;
        } 
        return false;
    }

    @Override
    public String toString() {
        return String.format("ContaCorrente [titular=%s, agencia=%s, numero=%s, saldo=%.2f]", titular, agencia, numeroConta, saldo);
    }
}