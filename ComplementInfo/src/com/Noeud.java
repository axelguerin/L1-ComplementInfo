package com;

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
    
    public void parcourirPrefixe() {
        if (gauche == null || droit == null) {
            System.out.print(valeur + " ");
        } else {
            System.out.print(valeur + " ");
            gauche.parcourirPrefixe();
            droit.parcourirPrefixe();
        }
    }
    
    public void parcourirInfixe() {
        if (gauche == null || droit == null) {
            System.out.print(valeur + " ");
        } else {
            gauche.parcourirInfixe();
            System.out.print(valeur + " ");
            droit.parcourirInfixe();
        }
    }
    
    public void parcourirPostfixe() {
        if (gauche == null || droit == null) {
            System.out.print(valeur + " ");
        } else {
            gauche.parcourirPostfixe();
            droit.parcourirPostfixe();
            System.out.print(valeur + " ");
        }
    }
}