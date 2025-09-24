// Online Store (Product Catalog)
// Concepts:
// Overloading → addProduct(String name, double price) vs addProduct(Product p)
// Overriding → getDiscount() in Electronics, Clothing
// Access modifiers → Keep stock private, allow controlled updates
// Abstract class → Product with abstract calculateDiscount()
//Interface → Shippable with ship() method
// OnlineStore.java

interface Shippable {
    void ship();
}

abstract class Product {
    private String name;
    private double price;
    private int stock; 

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.stock = 0;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Invalid stock value. Cannot be negative.");
        }
    }

    public abstract double calculateDiscount();

    public void showDetails() {
        System.out.println("Product: " + name + " | Price: ₹" + price + " | Stock: " + stock);
    }
}

class Electronics extends Product implements Shippable {
    public Electronics(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10; 
    }

    @Override
    public void ship() {
        System.out.println("Shipping electronic item: " + getName());
    }
}

class Clothing extends Product implements Shippable {
    public Clothing(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.20; 
    }

    @Override
    public void ship() {
        System.out.println("Shipping clothing item: " + getName());
    }
}

class Store {
    void addProduct(String name, double price) {
        System.out.println("Product added: " + name + " | Price: ₹" + price);
    }

    void addProduct(Product p) {
        System.out.println("Product added: " + p.getName() + " | Price: ₹" + p.getPrice());
    }
}

public class onlineStore {
    public static void main(String[] args) {
        Store store = new Store();

        store.addProduct("Keyboard", 1200.0);

        Electronics laptop = new Electronics("Laptop", 80000.0);
        Clothing tshirt = new Clothing("T-Shirt", 1500.0);

        store.addProduct(laptop);
        store.addProduct(tshirt);

        laptop.setStock(10);
        tshirt.setStock(25);

        laptop.showDetails();
        tshirt.showDetails();

        System.out.println("Laptop Discount: ₹" + laptop.calculateDiscount());
        System.out.println("T-Shirt Discount: ₹" + tshirt.calculateDiscount());

        laptop.ship();
        tshirt.ship();
    }
}

