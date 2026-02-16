package AlgLin;

import java.util.*;
import java.io.*;

/**
 * Classe représentant un vecteur mathématique, héritant de la classe Matrice.
 * Un vecteur est ici considéré comme une matrice colonne.
 */
public class Vecteur extends Matrice {

	/**
	 * Constructeur créant un vecteur nul de taille donnée.
	 * 
	 * @param nblignes La taille du vecteur (nombre de lignes).
	 */
	Vecteur(int nblignes) {
		super(nblignes, 1);
	}

	/**
	 * Constructeur initialisant le vecteur à partir d'un tableau de doubles.
	 * 
	 * @param tableau Le tableau de valeurs pour initialiser le vecteur.
	 */
	Vecteur(double[] tableau) {
		super(tableau.length, 1);
		for (int i = 0; i < tableau.length; i++) {
			this.coefficient[i][0] = tableau[i];
		}
	}

	/**
	 * Constructeur initialisant le vecteur à partir d'un fichier.
	 * Le fichier doit contenir la taille du vecteur suivie des coefficients.
	 * 
	 * @param fichier Le chemin vers le fichier contenant les données du vecteur.
	 */
	Vecteur(String fichier) {
		super(new double[0][0]);
		try {
			Scanner sc = new Scanner(new File(fichier));
			int taille = sc.nextInt();
			this.coefficient = new double[taille][1];
			for (int i = 0; i < taille; i++)
				this.coefficient[i][0] = sc.nextDouble();
			sc.close();
		}
		catch (FileNotFoundException e) {
			System.out.println("Fichier absent");
		}
	}

	/**
	 * Constructeur de copie ou de conversion à partir d'une matrice (vecteur
	 * colonne).
	 * 
	 * @param matrice La matrice source.
	 */
	public Vecteur(Matrice matrice) {
		super(matrice.coefficient.length, 1);

		for (int i = 0; i < matrice.coefficient.length; i++)
			this.coefficient[i][0] = matrice.coefficient[i][0];
	}

	/**
	 * Retourne la taille du vecteur.
	 * 
	 * @return La taille du vecteur.
	 */
	public int taille() {
		return this.coefficient.length;
	}

	/**
	 * Retourne le coefficient à la ligne spécifiée.
	 * 
	 * @param ligne L'indice de la ligne (0 à taille-1).
	 * @return La valeur du coefficient.
	 */
	public double getCoef(int ligne) {
		return this.coefficient[ligne][0];
	}

	/**
	 * Modifie le coefficient à la ligne spécifiée.
	 * 
	 * @param ligne L'indice de la ligne.
	 * @param value La nouvelle valeur.
	 */
	public void remplacecoef(int ligne, double value) {
		this.coefficient[ligne][0] = value;
	}

	/**
	 * Calcule le produit scalaire de deux vecteurs.
	 * 
	 * @param a Le premier vecteur.
	 * @param b Le deuxième vecteur.
	 * @return Le produit scalaire de a et b.
	 * @throws ErreurDimention Si les dimensions ne sont pas compatibles.
	 */
	static double calcul_scalaire(Vecteur a, Vecteur b) throws ErreurDimention {
		if (a.taille() != b.taille()) {
			throw new ErreurDimention();
		}
		double scal = 0;
		for (int i = 0; i < a.taille(); i++)
			scal += a.getCoef(i) * b.getCoef(i);
		return scal;
	}

	private static class ErreurDimention extends Exception {
		ErreurDimention() {
			super("Erreur : Dimensions incompatibles pour le produit scalaire.");
		}
	}

	/**
	 * Calcule la norme L2 (norme euclidienne) du vecteur.
	 * 
	 * @return La norme L2 du vecteur.
	 */
	public double normeL2() {
		double somme = 0;
		for (int i = 0; i < this.taille(); i++) {
			somme += this.getCoef(i) * this.getCoef(i);
		}
		return Math.sqrt(somme);
	}

	/**
	 * Calcule la norme L1 du vecteur (somme des valeurs absolues).
	 * 
	 * @return La norme L1 du vecteur.
	 */
	public double normeL1() {
		double somme = 0;
		for (int i = 0; i < this.taille(); i++) {
			somme += Math.abs(this.getCoef(i));
		}
		return somme;
	}

	/**
	 * Calcule la norme infinie du vecteur (maximum des valeurs absolues).
	 * 
	 * @return La norme infinie du vecteur.
	 */
	public double normeInfinie() {
		double max = 0;
		for (int i = 0; i < this.taille(); i++) {
			max = Math.max(max, Math.abs(this.getCoef(i)));
		}
		return max;
	}

	/**
	 * Méthode principale pour tester la classe Vecteur.
	 */
	public static void main(String[] args) throws Exception {
		// Création d'un vecteur à partir d'un tableau
		double vec[] = { 2, 1 };
		Vecteur a = new Vecteur(vec);
		System.out.println("construction d'un vecteur par affectation d'un tableau :\n" + a);

		// Création d'un vecteur à partir d'un fichier
		Vecteur b = new Vecteur("vecteur1.txt");
		System.out.println("Construction d'un vecteur par lecture d'un fichier :\n" + b);

		// Création d'un vecteur à partir d'une matrice
		Matrice cm = new Matrice(2, 1);
		cm.coefficient[0][0] = 10.0;
		cm.coefficient[1][0] = 20.0;
		Vecteur c = new Vecteur(cm);
		System.out.println("Vecteur a partir de la matrice cm :\n" + c);

		// Tests des méthodes taille et getCoef
		System.out.println("Nombre de lignes du vecteur c : " + c.taille());
		System.out.println("Coefficient (2) de la matrice b : " + b.getCoef(1));

		// Test de modification de coefficient
		System.out.println("Nouvelle valeur de ce coefficient : 8");
		b.remplacecoef(1, 8);
		System.out.println("Vérification de la modification du coefficient");
		System.out.println("Coefficient (2,2) de la matrice b : " + b.getCoef(1));

		// Test du produit scalaire
		System.out.println("Produit scalaire des matrices a et b : " + Vecteur.calcul_scalaire(a, b));
	}
}
