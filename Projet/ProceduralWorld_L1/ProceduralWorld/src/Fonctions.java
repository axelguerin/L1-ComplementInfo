import java.util.ArrayList;

public class Fonctions {

    // ==================================================
    // 1 - Suites
    // ==================================================

    // Exercice 1
    public static double termeArithmetique(double u0, double r, int n) {
        return 0;
    }

    // Exercice 2
    public static double termeGeometrique(double u0, double q, int n) {
        return 0;
    }

    // Exercice 3
    public static ArrayList<Double> suiteArithmetique(
            double u0, double r, int n) {
        return new ArrayList<>();
    }

    // Exercice 4
    public static ArrayList<Double> suiteGeometrique(
            double u0, double q, int n) {
        return new ArrayList<>();
    }

    // ==================================================
    // 2 - Listes
    // ==================================================

    // Exercice 5
    public static ArrayList<Double> additionner(
            ArrayList<Double> a, ArrayList<Double> b) {
        return new ArrayList<>();
    }

    // Exercice 6
    public static ArrayList<Double> multiplier(
            ArrayList<Double> a, double k) {
        return new ArrayList<>();
    }

    // Exercice 7
    public static ArrayList<Double> inverser(ArrayList<Double> a) {
        return new ArrayList<>();
    }

    // Exercice 8
    public static ArrayList<Double> concatener(
            ArrayList<Double> a, ArrayList<Double> b) {
        return new ArrayList<>();
    }

    // Exercice 9
    public static double maximum(ArrayList<Double> a) {
        return 0;
    }

    // Exercice 10
    public static double moyenne(ArrayList<Double> a) {
        return 0;
    }

    // Exercice 11
    public static ArrayList<Double> lisser(ArrayList<Double> a) {
        return new ArrayList<>();
    }

    // ==================================================
    // 3 - Relief
    // ==================================================

    // Exercice 12
    public static Point milieu(Point a, Point b) {
        return null;
    }

    // Exercice 13
    public static Point translation(Point p, double dx, double dy) {
        return null;
    }

    // Exercice 14
    public static ArrayList<Point> joindre(
            ArrayList<Point> a, ArrayList<Point> b) {
        return new ArrayList<>();
    }

    // Exercice 15
    public static ArrayList<Point> genererRelief(
            Point a, Point b, int profondeur, double amplitude) {
        return new ArrayList<>();
    }

    // Fonction fournie - Ne pas modifier
    public static double decalage(Point p, double amplitude) {
        return Math.sin(p.x * 12.9898 + p.y * 78.233)
                * amplitude;
    }

    // ==================================================
    // 4 - Arbres binaires
    // ==================================================

    // Fonction fournie - Ne pas modifier
    public static Segment creerSegment(
            Point p, double longueur, double angle) {

        double a = Math.toRadians(angle);

        return new Segment(
                p,
                new Point(
                        p.x + longueur * Math.cos(a),
                        p.y + longueur * Math.sin(a)
                )
        );
    }

    // Exercice 16
    public static Arbre genererArbre(
            Point p, double longueur, double angle, int profondeur) {
        return null;
    }

    // Exercice 17
    public static int hauteur(Arbre a) {
        return 0;
    }

    // Exercice 18
    public static int nombreNoeuds(Arbre a) {
        return 0;
    }

    // Exercice 19
    public static ArrayList<Segment> getBranches(Arbre a) {
        return new ArrayList<>();
    }

    // Exercice 20
    public static ArrayList<Point> getFeuilles(Arbre a) {
        return new ArrayList<>();
    }

    // Exercice bonus
    public static Arbre translation(Arbre a, double dx, double dy) {
        return null;
    }

    // ==================================================
    // 5 - Foret
    // ==================================================

    // Exercice 21
    public static ArrayList<Point> filtrerAltitude(
            ArrayList<Point> terrain, double min, double max) {
        return new ArrayList<>();
    }

    // Exercice 22
    public static ArrayList<Arbre> genererForet(
            ArrayList<Point> terrain, int pas) {
        return new ArrayList<>();
    }

}