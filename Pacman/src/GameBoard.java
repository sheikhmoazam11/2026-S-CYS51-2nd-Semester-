import java.util.ArrayList;

public class GameBoard {

    private char[][] maze;
    private Pacman pacman;
    private Ghost ghost;
    private ArrayList<Food> foods = new ArrayList<>();
    private int score = 0;
    private String state = "RUNNING";

    public GameBoard() {

        String[] map = {
                "##########",
                "#...#....#",
                "#.#.#.##.#",
                "#.#....#.#",
                "#.##.#.#.#",
                "#....#...#",
                "#.##.#.###",
                "#....#...#",
                "#..#.....#",
                "##########"
        };
        maze = new char[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                maze[i][j] = map[i].charAt(j);
                if (maze[i][j] == '.') foods.add(new Food(i, j));
            }
        }
        pacman = new Pacman(1, 1);
        ghost = new Ghost(8, 8);
        // Start wali jagah ka food kha liya samjho
        eatFood(1, 1);
    }

    public void display() {
        System.out.println("\nScore: " + score + " | State: " + state);
        System.out.println("Controls: W=Up, S=Down, A=Left, D=Right, Q=Quit");
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == pacman.getX() && j == pacman.getY()) System.out.print("P ");
                else if (i == ghost.getX() && j == ghost.getY()) System.out.print("G ");
                else System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
    }

    private boolean isWall(int x, int y) {
        if (x < 0 || x >= 10 || y < 0 || y >= 10) return true;
        return maze[x][y] == '#';
    }

    private void eatFood(int x, int y) {
        for (Food f : foods) {
            if (f.getX() == x && f.getY() == y && !f.isEaten()) {
                f.setEaten();
                maze[x][y] = ' ';
                score += 10;
            }
        }
    }

    public void movePacman(char input) {
        int nx = pacman.getX(), ny = pacman.getY();
        if (input == 'W') nx--;
        else if (input == 'S') nx++;
        else if (input == 'A') ny--;
        else if (input == 'D') ny++;
        else return;

        if (!isWall(nx, ny)) {
            pacman.setPosition(nx, ny);
            eatFood(nx, ny);
        }
        moveGhost();
        checkGame();
    }

    private void moveGhost() {
        int[] m = ghost.getRandomMove();
        int nx = ghost.getX() + m[0];
        int ny = ghost.getY() + m[1];
        if (!isWall(nx, ny)) ghost.setPosition(nx, ny);
    }

    private void checkGame() {
        if (pacman.getX() == ghost.getX() && pacman.getY() == ghost.getY()) {
            state = "GAME OVER";
        }
        boolean allEaten = true;
        for (Food f : foods) if (!f.isEaten()) allEaten = false;
        if (allEaten) state = "WON";
    }

    public String getState() { return state; }
}