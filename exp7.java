import java.util.*;

class Product {

    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Name : " + name +
                " | ID : " + id +
                " | Price : ₹" + price;
    }
}

class exp7 {

    public static void main(String args[]) {

        ArrayList<Product> productList = new ArrayList<>();

        productList.add(new Product(1, "devesh", 123));
        productList.add(new Product(2, "dev", 1113));
        productList.add(new Product(3, "chanfanda", 1323));

        // Update price where ID = 2
        for (Product p : productList) {
            if (p.id == 2) {
                p.price = 20;
            }
        }

        System.out.println("\n----------- SORT BY NAME -----------");
        productList.sort(Comparator.comparing(p -> p.name));
        for (Product p : productList) {
            System.out.println(p);
        }

        System.out.println("\n----------- SORT BY ID -----------");
        productList.sort(Comparator.comparingInt(p -> p.id));
        for (Product p : productList) {
            System.out.println(p);
        }
    }
}