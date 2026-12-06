package ex03_sobrecarga.application;

import java.util.Locale;
import java.util.Scanner;

import ex03_sobrecarga.entities.Product;

/**
 * Exemplo 3 - Sobrecarga de construtores.
 * Primeiro mostra os três construtores em ação; depois roda o
 * mesmo fluxo do problema exemplo usando o construtor (nome, preço),
 * com o estoque começando em zero.
 */
public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product p1 = new Product();
        Product p2 = new Product("TV", 900.0, 10);
        Product p3 = new Product("Mouse", 40.0);

        System.out.println("Construtor padrão:           " + p1);
        System.out.println("Construtor (nome,preço,qtd): " + p2);
        System.out.println("Construtor (nome,preço):     " + p3);
        System.out.println();

        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();

        Product product = new Product(name, price); // quantidade inicia em 0

        System.out.println();
        System.out.println("Product data: " + product);

        System.out.println();
        System.out.print("Enter the number of products to be added in stock: ");
        int quantity = sc.nextInt();
        product.addProducts(quantity);

        System.out.println();
        System.out.println("Updated data: " + product);

        System.out.println();
        System.out.print("Enter the number of products to be removed from stock: ");
        quantity = sc.nextInt();
        product.removeProducts(quantity);

        System.out.println();
        System.out.println("Updated data: " + product);

        sc.close();
    }
}
