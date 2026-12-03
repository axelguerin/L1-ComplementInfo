//package com;

public class Noeud {
    int valeur;
    Noeud gauche;
    Noeud droit;
    
    public Noeud(int valeur) {
        this.valeur = valeur;
        this.gauche = null;
        this.droit = null;
    }
    
    public Noeud(int valeur, Noeud gauche, Noeud droit) {
        this.valeur = valeur;
        this.gauche = gauche;
        this.droit = droit;
    }
    
    public void parcourir() {
        if (gauche == null || droit == null) {
            System.out.print(valeur + " ");
        } else {
            System.out.print(valeur + " ");
            gauche.parcourir();
            droit.parcourir();
        }
    }
}