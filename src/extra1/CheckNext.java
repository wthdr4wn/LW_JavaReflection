package extra1;

public class CheckNext {
    private Pair origin;
    private Pair position;

    public CheckNext() {
        origin = new Pair();
        position = new Pair();
    }

    public CheckNext(int x, int y) {
        origin = new Pair(x, y);
        position = new Pair(x, y);
    }

    public CheckNext(Pair p) {
        origin = p;
        position = p;
    }

    public CheckNext(Pair origin, int px, int py) {
        this.origin = origin;
        this.position = new Pair(px, py);
    }

    public void movePosition(int dx, int dy) {
        System.out.println("Переміщення на dx=" + dx + ", dy=" + dy);
    }
}