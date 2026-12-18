public class Arbre {
    public final Segment valeur;
    public final Arbre gauche, droite;
    public Arbre(Segment valeur, Arbre gauche, Arbre droite) {
        this.valeur = valeur; this.gauche = gauche; this.droite = droite;
    }
}
