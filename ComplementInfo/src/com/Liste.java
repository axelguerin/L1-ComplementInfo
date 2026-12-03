//package com;

import java.util.ArrayList;

public class Liste {
	public static int somme(ArrayList<Integer> liste) {
		if (liste.isEmpty()) {
			return 0;
		} else {
			int e = liste.getFirst();
			liste.removeFirst();
			return e + somme(liste);
		}
	}
	
	public static ArrayList<Integer> concat(
			ArrayList<Integer> listeA, ArrayList<Integer> listeB) {
		if (listeB.isEmpty()) {
			return listeA;
		} else {
			int e = listeB.getFirst();
			listeB.removeFirst();
			listeA.add(e);
			return concat(listeA, listeB);
		}
	}
	
	public static ArrayList<Integer> sommeListe(
			ArrayList<Integer> listeA, ArrayList<Integer> listeB) {
		ArrayList<Integer> resultat = new ArrayList<Integer>();
		return sommeListeAux(listeA, listeB, resultat);
	}
	
	public static ArrayList<Integer> sommeListeAux(
			ArrayList<Integer> listeA, ArrayList<Integer> listeB, ArrayList<Integer> resultat) {
		if (listeA.isEmpty() || listeB.isEmpty()) {
			return resultat;
		} else {
			int eA = listeA.getFirst();
			int eB = listeB.getFirst();
			listeA.removeFirst();
			listeB.removeFirst();
			resultat.add(eA + eB);
			return sommeListeAux(listeA, listeB, resultat);
		}
	}
	
	public static boolean estPair(ArrayList<Integer> liste) {
	    if (liste.isEmpty()) {
	        return true;
	    } else {
	        int e = liste.getFirst();
	        liste.removeFirst();
	        return (e % 2 == 0) && estPair(liste);
	    }
	}
}
