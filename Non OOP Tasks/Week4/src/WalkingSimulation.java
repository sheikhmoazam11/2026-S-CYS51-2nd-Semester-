import java.util.Scanner;
import java.util.Random;

class Walker {
    String name;
    int x = 0, y = 0;

    Walker(String n) { name = n; }

    void move(String order) {
        if (order.equals("v")) y = y - 1;
        else if (order.equals("^")) y = y + 1;
        else if (order.equals(">")) x = x + 1;
        else if (order.equals("<")) x = x - 1;

        if (x == 0 && y == 2) {
            System.out.println(name + " hurdle at (0:2)");
            y = y - 1;
        }
        System.out.println(name + " at (" + x + " : " + y + ")");
    }

    void moveRandom() {
        String[] moves = {"v", "^", ">", "<"};
        int r = new Random().nextInt(4);
        System.out.println(name + " random move: " + moves[r]);
        move(moves[r]);
    }
}

public class WalkingSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Walker ali = new Walker("Ali");
        Walker hasan = new Walker("Hasan");

        for (int i = 0; i < 3; i++) {
            System.out.print("Ali move v, ^, >, < : ");
            ali.move(sc.next());
            hasan.moveRandom();
        }
    }
}