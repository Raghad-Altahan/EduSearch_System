package de.haw.hamburg.sel.ex_ecommerce;

// this is the component abstract class for the composite pattern
public abstract class ProductComponent {

    // adding a child component.
    public void add(ProductComponent component) {
        throw new UnsupportedOperationException();
    }

    // getting a child component
    public ProductComponent getChild(int i) {
        throw new UnsupportedOperationException();
    }

    // method to print product details or group contents
    public abstract void print();
}