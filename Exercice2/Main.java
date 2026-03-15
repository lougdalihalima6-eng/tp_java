public class Main {
    public static void main(String[] args) {
        Point p = new Point();
        p.initialiser('A', 3.5);
        p.affiche();

        p.translate(2.0);
        p.affiche();

        Point p2 = new Point();
        p2.initialiser(p);
        p2.affiche();
    }
}