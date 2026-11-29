package de.haw.hamburg.sel.ex_ecommerce;

// this class represents a single product (leaf)
public class ProductItem extends ProductComponent {
    private String name;
    private double price;
    private int id;

    public ProductItem(String name, double price, int id) {
        this.name = name;
        this.price = price;
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    // printing the specific product details
    @Override
    public void print() {
        System.out.println("   Product ID: " + id + " | " + name + " -- " + price + " EUR");
    }
}