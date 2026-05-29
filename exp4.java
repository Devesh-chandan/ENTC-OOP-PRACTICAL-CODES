import java.util.*;

class Product {
    String productId;
    String name;
    double price;
    double originalprice;
    double discount;
    String rs = "Rs";

    Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.originalprice = price;
    }

    void applyDiscount() {
        discount = 5;
        price = originalprice - (originalprice * discount / 100);
    }

    String[] getProductDetails() {
        double savings = originalprice - price;
        return new String[] {
                "Category:General",
                "ID:" + productId,
                "Name:" + name,
                "Original Price:" + rs + originalprice,
                "Final Price" + price
        };
    }
}

class Electronics extends Product {
    int warrantyperiod;

    Electronics(String productId, String name, double price, int warrantyperiod) {
        super(productId, name, price);
        this.warrantyperiod = warrantyperiod;
        System.out.println("category electronics" + "ID:" + productId + "Price: " + price);

    }

}

class Clothing extends Product {
    int size;

    Clothing(String name, String productId, double price, int size) {
        super(productId, name, price);
        this.size = size;
        System.out.println("Category: Clothing" +
                "ID: " + productId +
                "Name: " + name +
                "Size: " + size + "Price after discount" + price);
    }

    void applyDiscount() {
        discount = 15;
        price = originalprice - (originalprice * discount / 100);
    }

}

public class exp4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        int choice = 0;

        do {
            System.out.println("\n===== E-Commerce Product System (INR) =====");
            System.out.println("1. Add Electronics (10% Off)");
            System.out.println("2. Add Clothing (15% Off)");
            System.out.println("3. Display All Products & Price Comparisons");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("enter valid choice number");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("ID");
                    String eid = sc.nextLine();
                    System.out.println("Name of product");
                    String ename = sc.nextLine();
                    System.out.println("Price of product");
                    double eprice = sc.nextDouble();

                    System.out.println("warranty of product");
                    int warranty = sc.nextInt();
                    Electronics e = new Electronics(eid, ename, eprice, warranty);
                    e.applyDiscount();
                    products.add(e);
                    break;

                case 2:
                    System.out.println("ID");
                    String cid = sc.nextLine();
                    System.out.println("Name of product");
                    String cname = sc.nextLine();
                    System.out.println("Price of product");
                    double cprice = sc.nextDouble();

                    System.out.println("size of product");
                    int size = sc.nextInt();
                    Clothing c = new Clothing(cid, cname, cprice, size);
                    c.applyDiscount();
                    products.add(c);
                    break;

                case 3:
                    System.out.println("-------Inventory list------");
                    if (products.isEmpty()) {
                        System.out.println("no products in inventory");
                    } else {
                        for (Product p : products) {
                            for (String line : p.getProductDetails()) {
                                System.out.println(line);
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.println("closing inverntory");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
        sc.close();
    }
}
