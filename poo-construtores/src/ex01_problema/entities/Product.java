package ex01_problema.entities;

/**
 * Versão inicial: atributos públicos e SEM construtor customizado.
 * O Java fornece o construtor padrão: new Product()
 * Problema: o objeto nasce "vazio" (name = null, price = 0.0, quantity = 0).
 */
public class Product {

    public String name;
    public double price;
    public int quantity;

    public double totalValueInStock() {
        return price * quantity;
    }

    public void addProducts(int quantity) {
        this.quantity += quantity;
    }

    public void removeProducts(int quantity) {
        this.quantity -= quantity;
    }

    @Override
    public String toString() {
        return name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}
