public class Product {
    private String name;
    private int price;
    private int quantity;

    static int totalProduct = 0;

    Product() {
        name = "";
        price = 0;
        quantity = 0;
        counter();
    }

    Product(String n, int p, int q) {
        name = n;
        price = p;
        quantity = q;
        counter();
    }

    void getData() {
        System.out.println("Name: " + name + " Price: " + price + " Quantity: " + quantity);
    }

    static void counter() {
        totalProduct = totalProduct + 1;
    }

    static int countProduct() {
        return totalProduct;
    }

    public static void main(String[] args) {
        Product p1 = new Product("Pen", 50, 10);
        Product p2 = new Product("Copy", 100, 5);
        Product p3 = new Product("Book", 200, 2);
        Product p4 = new Product("Bag", 500, 1);
        Product p5 = new Product("Bottle", 300, 3);

        p1.getData();
        p2.getData();
        p3.getData();
        p4.getData();
        p5.getData();

        System.out.println("Total Products: " + Product.countProduct());
    }
}