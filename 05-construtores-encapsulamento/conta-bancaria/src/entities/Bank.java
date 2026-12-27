package entities;

public class Bank {
    private int numConta;
    private String name;
    private double value;


    public Bank() {

    }
    public Bank(int numConta, String name) {
        this.numConta = numConta;
        this.name = name;
    }

    public Bank(int numConta, String name, double initialValue) {
        this.numConta = numConta;
        this.name = name;
        deposit(initialValue);
    }

    public int getNumConta() {
        return numConta;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getValue() {
        return value;
    }

    public void deposit (double amount) {
        value += amount;
    }

    public void withdraw (double amount) {
        value -= amount + 5.00;
    }


    public String toString() {
        return "Account " + numConta +
                ", Holder: " + name +
                ", Balance: $ " + String.format("%.2f", value);
    }
}
