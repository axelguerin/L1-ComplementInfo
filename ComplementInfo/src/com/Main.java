package com;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
	
	public static int calcul(String exp) {
		
		// Etape 1 : "* + 2 3 5" -> [*, +, 2, 3, 5]
		
		ArrayList<String> liste = new ArrayList<>(Arrays.asList(exp.split(" ")));

		// Etape 2 : Convertir liste en arbre
		
		Noeud arbre = listeVersArbre(liste);
		
		// Etape 3 : Interpreter l'arbre
		
		return interpreterArbre(arbre);
	}
	
	public static Noeud listeVersArbre(ArrayList<String> liste) {
		
	}
	
	public static int interpreterArbre(Noeud arbre) {
		
	}

	public static void main(String[] args) {
		// TestMath.test();
		// TestListe.test();
		
		Noeud arbre = new Noeud(4,
		    new Noeud(5, new Noeud(7), new Noeud(1)),
		    new Noeud(2)
		);
		System.out.println("Prefixe");
		arbre.parcourirPrefixe();
		System.out.println();
		System.out.println("Infixe");
		arbre.parcourirInfixe();
		System.out.println();
		System.out.println("Postfixe");
		arbre.parcourirPostfixe();
		System.out.println();
		
		calcul("* + 2 3 5");
	}

}
