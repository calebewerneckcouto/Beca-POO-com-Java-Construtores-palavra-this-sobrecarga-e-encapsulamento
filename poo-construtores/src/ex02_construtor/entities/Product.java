package ex02_construtor.entities;

/**
 * Proposta de melhoria: construtor obrigando nome, preço e quantidade.
 * Ao declarar este construtor, o construtor padrão deixa de existir:
 * new Product() NÃO compila mais.
 */
public class Product {

    public String name;
    public double price;
    public int quantity;

    public Product(String name, double price, int quantity) {
        // "this" diferencia o atributo (this.name) do parâmetro (name)
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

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
