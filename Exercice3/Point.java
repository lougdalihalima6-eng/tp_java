public class Point {
    String nom;
    double abscisse;

    Point(String nom, double abscisse) {
        this.nom = nom;
        this.abscisse = abscisse;
    }

    void affiche() {
        System.out.println("Point " + nom + " : abscisse = " + abscisse);
    }

    void translate(double valeur) {
        this.abscisse += valeur;
    }
}
