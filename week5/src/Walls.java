import java.util.Scanner;

public class Walls {
    String flavor;
    int scoops;
    String cone;
    int price;

    Walls() {
        flavor = "Vanilla";
        scoops = 1;
        cone = "Sugar";
        calculatePrice();
    }

    Walls(String f, int s, String c) {
        flavor = f;
        scoops = s;
        cone = c;
        calculatePrice();
    }

    void calculatePrice() {
        price = scoops * 75;
        if (cone.equals("Waffle")) {
            price = price + 40;
        }
    }

    void show() {
        System.out.println("Flavor: " + flavor);
        System.out.println("Scoops: " + scoops);
        System.out.println("Cone: " + cone);
        System.out.println("Price: Rs. " + price);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Chocolate 2.Vanilla 3.Strawberry 4.Mango 5.Tutti Fruit 6.Almond Crunch 7.Coffee");
        System.out.print("Flavor ka number likho: ");
        int fChoice = sc.nextInt();

        String flavor = "";

        switch (fChoice) {
            case 1: flavor = "Chocolate"; break;
            case 2: flavor = "Vanilla"; break;
            case 3: flavor = "Strawberry"; break;
            case 4: flavor = "Mango"; break;
            case 5: flavor = "Tutti Fruit"; break;
            case 6: flavor = "Almond Crunch"; break;
            case 7: flavor = "Coffee"; break;
            default: flavor = "Vanilla";
        }

        System.out.print("Kitne Scoops? ");
        int scoops = sc.nextInt();

        System.out.print("Cone - Sugar / Waffle: ");
        sc.nextLine();
        String cone = sc.nextLine();

        Walls w = new Walls(flavor, scoops, cone);
        w.show();

        System.out.println("\nDefault wali Ice Cream:");
        Walls w2 = new Walls();
        w2.show();
    }
}