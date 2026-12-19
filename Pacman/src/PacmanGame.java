import java.util.Scanner;

public class PacmanGame {
    public static void main(String[] args) {
        GameBoard board = new GameBoard();
        Scanner sc = new Scanner(System.in);

        while (board.getState().equals("RUNNING")) {
            board.display();
            System.out.print("Enter Move: ");
            String in = sc.nextLine().toUpperCase();
            if (in.equals("Q")) break;
            if (in.length() > 0) board.movePacman(in.charAt(0));
        }
        board.display();
        System.out.println("Game Finished! Final State: " + board.getState());
        sc.close();
    }
}