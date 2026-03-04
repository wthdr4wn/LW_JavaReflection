package extra1;

public class Pair {
    private int x;
    private int y;

    public Pair() { this.x = 0; this.y = 0; }

    public Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}