public class Main {
    public static void main(String[] args) {
        Point p = new Point("A", 5.0);
        p.affiche();

        p.translate(-2.5);
        p.affiche();
    }
}