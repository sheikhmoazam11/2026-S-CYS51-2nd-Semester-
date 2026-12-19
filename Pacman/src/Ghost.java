import java.util.Random;
public class Ghost {
    private int x, y;
    private Random rand = new Random();
    public Ghost(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public int getY() { return y; }

    public int[] getRandomMove() {
        int[][] moves = {{-1,0},{1,0},{0,-1},{0,1}};
        return moves[rand.nextInt(4)];
    }
    public void setPosition(int x, int y) { this.x = x; this.y = y; }
}
