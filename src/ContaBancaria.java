import java.math.BigDecimal;

public class ContaBancaria {

    private int numero;
    private String nomeAgencia;
    private String nomeCliente;
    private BigDecimal saldo;


    public ContaBancaria() {
    }


    @Override
    public String toString() {
        return String.format(
                "Olá, %s! Obrigado por criar uma conta em nosso banco. Sua agência é %s e conta %d. Seu saldo %s já está disponível para saque.",
                nomeCliente, nomeAgencia, numero, saldo
        );
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setNomeAgencia(String nomeAgencia) {
        this.nomeAgencia = nomeAgencia;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}
