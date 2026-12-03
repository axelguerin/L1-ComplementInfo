//package com;

import java.util.ArrayList;

public class TestListe {
	public static void testSomme() {
		System.out.println("TEST SOMME");
		ArrayList<Integer> liste = new ArrayList<>();
		liste.add(5);
		liste.add(3);
		liste.add(7);
		liste.add(8);
		System.out.println("liste = " + liste);
		System.out.println("somme(liste) = " + Liste.somme(liste));
		System.out.println("---------------------------");
	}
	
	public static void testConcat() {
		System.out.println("TEST CONCAT");
		ArrayList<Integer> listeA = new ArrayList<>();
		listeA.add(5);
		listeA.add(3);
		listeA.add(7);
		listeA.add(1);
		ArrayList<Integer> listeB = new ArrayList<>();
		listeB.add(2);
		listeB.add(9);
		System.out.println("listeA = " + listeA);
		System.out.println("listeB = " + listeB);
		System.out.println("concat(listeA, listeB) = " + Liste.concat(listeA, listeB));
		System.out.println("---------------------------");
	}
	
	public static void testSommeListe() {
		System.out.println("TEST SOMME LISTE");
		ArrayList<Integer> listeA = new ArrayList<>();
		listeA.add(5);
		listeA.add(3);
		listeA.add(7);
		listeA.add(1);
		ArrayList<Integer> listeB = new ArrayList<>();
		listeB.add(2);
		listeB.add(9);
		listeB.add(4);
		listeB.add(6);
		System.out.println("listeA = " + listeA);
		System.out.println("listeB = " + listeB);
		System.out.println("sommeListe(listeA, listeB) = " + Liste.sommeListe(listeA, listeB));
		System.out.println("---------------------------");
	}
	
	public static void testEstPair() {
	    System.out.println("TEST EST PAIR");
		ArrayList<Integer> listeA = new ArrayList<>();
		listeA.add(2);
		listeA.add(6);
		listeA.add(4);
		listeA.add(8);
		ArrayList<Integer> listeB = new ArrayList<>();
		listeB.add(2);
		listeB.add(6);
		listeB.add(4);
		listeB.add(5);
		System.out.println("listeA = " + listeA);
		System.out.println("estPair(listeA) = " + Liste.estPair(listeA));
		System.out.println("listeB = " + listeB);
		System.out.println("estPair(listeB) = " + Liste.estPair(listeB));
		System.out.println("---------------------------");
	}
	
	public static void test() {
		testSomme();
		testConcat();
		testSommeListe();
		testEstPair();
	}
}
