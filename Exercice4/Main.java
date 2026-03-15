public class Main {
    public static void main(String[] args) {
        Livre l1 = new Livre("Java OO", "Martin", 320);
        Livre l2 = new Livre("Algorithmique", "Cormen", 800, 150.0);

        System.out.println(l1);     
        l1.setPrix(99.0);
        l1.setPrix(120.0);            
        System.out.println(l1);

        System.out.println("Comparaison : " + l1.compare(l2)); // -1

        Etagere e = new Etagere(3);
        e.ajouter(l1);
        e.ajouter(l2);
        System.out.println("Livres sur l'étagère : " + e.getNbLivres());

        System.out.println(e.getLivre(1));
        System.out.println("Position de 'Algorithmique' : " + e.chercher("Algorithmique", "Cormen"));

        e.supprimer(1);
        System.out.println("Apres suppression : " + e.getNbLivres());
    }
}