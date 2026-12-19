public class Food {
    private int x, y;
    private boolean eaten = false;
    public Food(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isEaten() { return eaten; }
    public void setEaten() { eaten = true; }
}