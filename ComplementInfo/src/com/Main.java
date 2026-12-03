//package com;
import java.util.ArrayList;

public class Main {
	
	public static void main(String[] args) {
		TestMath.test();
		TestListe.test();
		
		Noeud arbre = new Noeud(4,
		    new Noeud(5, new Noeud(7), new Noeud(1)),
		    new Noeud(2)
		);
		arbre.parcourir();
	}

}
