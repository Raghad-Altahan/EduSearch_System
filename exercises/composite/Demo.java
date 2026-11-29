package de.haw.hamburg.sel.ex_ecommerce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Demo {

    private static Map<Integer, ProductItem> allProducts = new HashMap<>();
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static Order order = new Order();

    public static void main(String[] args) throws IOException {

        // building the catalogue using composite pattern
        ProductComponent catalogue = buildProductCatalogue();

        while (!order.isClosed()) {

            String continueChoice;
            do {
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1 - Show ALL Products");
                System.out.println("2 - Show Motherboards only");
                System.out.println("3 - Show CPUs only");
                System.out.println("4 - Show HDDs only");
                System.out.print("Please select a menu option to view products: ");

                int menuChoice = Integer.parseInt(reader.readLine());

                // print specific parts of the tree
                if (menuChoice == 1) {
                    catalogue.print();
                } else if (menuChoice == 2) {
                    // get motherboard group (index 0)
                    catalogue.getChild(0).print();
                } else if (menuChoice == 3) {
                    // get cpu group (index 1)
                    catalogue.getChild(1).print();
                } else if (menuChoice == 4) {
                    // get hdd group (index 2)
                    catalogue.getChild(2).print();
                } else {
                    System.out.println("Invalid option, showing all.");
                    catalogue.print();
                }

                System.out.print("\nEnter Product ID to add to cart: ");
                int productId = Integer.parseInt(reader.readLine());

                // validation to check if product exists
                if (allProducts.containsKey(productId)) {
                    ProductItem item = allProducts.get(productId);
                    System.out.print("Count: ");
                    int count = Integer.parseInt(reader.readLine());

                    // converting double price to int
                    // assuming order class expects cents or units, simply casting here for demo
                    int cost = (int) item.getPrice();
                    order.setTotalCost(cost * count);
                    System.out.println("Added " + count + " x " + item.getName());
                } else {
                    System.out.println("Product ID not found!");
                }

                System.out.print("Do you wish to continue selecting products? Y/N: ");
                continueChoice = reader.readLine();
            } while (continueChoice.equalsIgnoreCase("Y"));


            order.processOrder();

            System.out.print("Pay " + order.getTotalCost() + " units or Continue shopping? P/C: ");
            String proceed = reader.readLine();
            if (proceed.equalsIgnoreCase("P")) {
                // handle payment with paypal
                if (order.payWithPaypal(order.getTotalCost())) {
                    System.out.println("Payment has been successful.");
                } else {
                    System.out.println("FAIL! Please, check your data.");
                }
                order.setClosed();
            }
        }
        System.out.print("Thank you. Goodbye!");
    }

    // helper method to setup the composite tree
    private static ProductComponent buildProductCatalogue() {
        // create main groups
        ProductComponent mainCatalogue = new ProductGroup("Product Catalogue", "All available items");
        ProductComponent motherboards = new ProductGroup("Motherboards", "Main circuit boards");
        ProductComponent cpus = new ProductGroup("CPUs", "Processors");
        ProductComponent hdds = new ProductGroup("HDDs", "Storage devices");

        //creatingsubgroups for cpu
        ProductComponent intelCpus = new ProductGroup("Intel CPUs", "Intel processors");
        ProductComponent amdCpus = new ProductGroup("AMD CPUs", "AMD processors");

        // creating subgroupa for hdd
        ProductComponent pcHdds = new ProductGroup("PC HDDs", "3.5 inch drives");
        ProductComponent laptopHdds = new ProductGroup("Laptop HDDs", "2.5 inch drives");

        // helper to create and track items easily
        // motherboard items
        addItem(motherboards, "AMD AM3+ Biostar A960D+", 59.90, 1);
        addItem(motherboards, "AMD AM3+ Asrock 970 Pro3", 99.90, 2);
        addItem(motherboards, "Intel 1151 Asrock Z390", 129.90, 3);
        addItem(motherboards, "Intel 1200 Asrock Z490", 169.90, 4);

        // intel cpu items
        addItem(intelCpus, "Intel Pentium G4560", 79.90, 5);
        addItem(intelCpus, "Intel Core i5-8400", 219.90, 6);
        addItem(intelCpus, "Intel Core i7-9700", 299.90, 7);
        addItem(intelCpus, "Intel Core i9-10900K", 669.90, 8);

        // amd cpu items
        addItem(amdCpus, "AM4 AMD Ryzen 5 3400G", 179.90, 9);
        addItem(amdCpus, "AM4 AMD Ryzen 7 3700X", 319.90, 10);
        addItem(amdCpus, "AM4 AMD Ryzen 9 5900X", 699.90, 11);

        // pc hdd items
        addItem(pcHdds, "2 TB Seagate ST2000DM008", 65.90, 12);
        addItem(pcHdds, "4 TB Western Digital Red", 119.90, 13);

        // laptop hdd items
        addItem(laptopHdds, "2 TB Seagate ST2000LM015", 75.90, 14);

        // to construct the tree hierarchy
        // adding subgroups to cpu group
        cpus.add(intelCpus);
        cpus.add(amdCpus);

        // adding subgroups to hdd group
        hdds.add(pcHdds);
        hdds.add(laptopHdds);

        // adding main groups to catalogue
        mainCatalogue.add(motherboards);
        mainCatalogue.add(cpus);
        mainCatalogue.add(hdds);

        return mainCatalogue;
    }

    // helper method to add item to group and to our lookup map
    private static void addItem(ProductComponent group, String name, double price, int id) {
        ProductItem item = new ProductItem(name, price, id);
        group.add(item);
        allProducts.put(id, item);
    }
}