package ex03_sobrecarga.entities;

/**
 * Sobrecarga: mais de uma operação com o MESMO nome,
 * porém com listas de parâmetros DIFERENTES.
 * Aqui a classe tem três construtores.
 */
public class Product {

    public String name;
    public double price;
    public int quantity;

    // Construtor padrão (incluído explicitamente)
    public Product() {
    }

    // Construtor completo
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Construtor opcional: quantidade em estoque começa com zero (valor padrão do int)
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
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
