package exercicio_conta.entities;

/**
 * Exercício de fixação - Conta bancária.
 *
 * - number: informado na abertura e NUNCA pode ser alterado (sem setter, final).
 * - holder: pode ser alterado (getter e setter).
 * - balance: não pode ser alterado livremente (só getter);
 *            aumenta com deposit e diminui com withdraw.
 * - Cada saque cobra uma taxa de $ 5.00; o saldo pode ficar negativo.
 */
public class Account {

    private static final double WITHDRAW_FEE = 5.0;

    private final int number;
    private String holder;
    private double balance;

    // Abertura sem depósito inicial: saldo começa em zero
    public Account(int number, String holder) {
        this.number = number;
        this.holder = holder;
    }

    // Abertura com depósito inicial (sobrecarga)
    public Account(int number, String holder, double initialDeposit) {
        this.number = number;
        this.holder = holder;
        deposit(initialDeposit); // reaproveita a regra de negócio do depósito
    }

    public int getNumber() {
        return number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount + WITHDRAW_FEE;
    }

    @Override
    public String toString() {
        return "Account "
                + number
                + ", Holder: "
                + holder
                + ", Balance: $ "
                + String.format("%.2f", balance);
    }
}
