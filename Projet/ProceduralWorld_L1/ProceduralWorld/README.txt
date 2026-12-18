PROCEDURAL WORLD — Projet Java L1

Import Eclipse : File > Import > General > Existing Projects into Workspace.
Sélectionner l'archive ZIP, puis Finish. Ouvrir src/Main.java et Run As > Java Application.
Java 8 ou supérieur, aucune bibliothèque externe.

Compléter uniquement les TODO dans src/Fonctions.java, dans l’ordre des numéros.
Toutes les fonctions sont statiques : aucun objet Fonctions à créer.
Les classes fournies servent uniquement à stocker des données ou à afficher le résultat.
Exemples : Point p = new Point(2, 3); double x = p.x;
Segment s = new Segment(p, new Point(4, 5));
Arbre a = new Arbre(s, null, null); // un nœud sans enfants
On accède aux données avec p.x, s.fin, a.valeur, a.gauche et a.droite.
Les attributs final ne sont pas modifiables : créer un nouvel objet si nécessaire.
Point, Segment, Arbre, Main et Rendu sont fournis : ne pas les modifier.
Les valeurs de retour provisoires permettent de compiler avant de résoudre les exercices.
Relancer Main après chaque modification pour observer les onglets.

Utiliser la récursivité pour les suites, listes, relief, arbres et forêt.
Les deux opérations géométriques simples (milieu et translation de point) ne nécessitent pas de récursivité.
Ne pas modifier les listes reçues ; construire de nouvelles listes. Les fonctions auxiliaires sont autorisées.
Ne pas utiliser les Streams, Collections.reverse, Collections.max ou des fonctions équivalentes qui résolvent directement un exercice.
Un arbre vide est représenté par null. Les coordonnées y augmentent vers le haut.

Exemples de vérification :
termeArithmetique(2,3,4) = 14
termeGeometrique(2,3,4) = 162
suiteArithmetique(2,3,4) = [2,5,8,11]
lisser([10,40,10,40,10]) = [10,20,30,20,10]
Un relief de profondeur 3 contient 9 points.
Un arbre de profondeur 3 contient 7 branches et 4 feuilles.
