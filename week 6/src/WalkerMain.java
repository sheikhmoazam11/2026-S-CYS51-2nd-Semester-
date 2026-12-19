import java.util.Scanner;
import java.util.Random;

class Walker {
    String name;
    int x = 0, y = 0;

    Walker(String n) {
        name = n;
    }

    void move(String order) {
        int nx = x, ny = y;

        if (order.equals("v")) ny = y - 1;
        else if (order.equals("^")) ny = y + 1;
        else if (order.equals(">")) nx = x + 1;
        else if (order.equals("<")) nx = x - 1;

        if (nx == 1 && ny == 2) {
            System.out.println(name + " encounters hurdle at [" + nx + ":" + ny + "]");
        } else {
            x = nx;
            y = ny;
        }
        System.out.println(name + " is at " + x + " : " + y);
    }
}

class DirectedWalker extends Walker {
    DirectedWalker(String n) {
        super(n);
    }
}

class RandomWalker extends Walker {
    RandomWalker(String n) {
        super(n);
    }

    void moveRandom() {
        String[] moves = {"v", "^", ">", "<"};
        int r = new Random().nextInt(4);
        System.out.println(name + " has Random Movement");
        move(moves[r]);
    }
}

public class WalkerMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DirectedWalker ali = new DirectedWalker("Ali");
        RandomWalker hasan = new RandomWalker("Hasan");

        System.out.println("Starting: Ali's Location is = 0 : 0   Hasan's Location is = 0 : 0");

        for (int i = 0; i < 3; i++) {
            System.out.print("\nAli: Where should i go now: ");
            String order = sc.next();

            System.out.println("Ali follows order");
            ali.move(order);

            hasan.moveRandom();
        }
    }
}