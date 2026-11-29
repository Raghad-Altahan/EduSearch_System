package de.haw.hamburg.sel.ex_ecommerce;

import java.util.ArrayList;
import java.util.List;

// this class represents a category of products (composite)
public class ProductGroup extends ProductComponent {
    private String groupName;
    private String description;

    // list to hold children (items or other groups)
    private List<ProductComponent> components = new ArrayList<>();

    public ProductGroup(String groupName, String description) {
        this.groupName = groupName;
        this.description = description;
    }

    // adding a new item or group to this list
    @Override
    public void add(ProductComponent component) {
        components.add(component);
    }

    // getting a specific child from the list
    @Override
    public ProductComponent getChild(int i) {
        return components.get(i);
    }

    // printing the group name and then all children inside it
    @Override
    public void print() {
        System.out.println("\n--- " + groupName + " (" + description + ") ---");
        for (ProductComponent component : components) {
            component.print();
        }
    }
}