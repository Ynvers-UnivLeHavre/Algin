package AlgLin;

import java.io.*;
import java.util.*;

public class Matrice {
	/** Constante d'epsilon numérique pour les comparaisons */
	public static final double EPSILON = 1.0E-06;

	/** Définir ici les attributs de la classe **/
	protected double coefficient[][];

	/** Définir ici les constructeur de la classe **/
	Matrice(int nbligne, int nbcolonne) {
		this.coefficient = new double[nbligne][nbcolonne];
	}

	Matrice(double[][] tableau) {
		coefficient = tableau;
	}

	Matrice(String fichier) {
		try {
			Scanner sc = new Scanner(new File(fichier));
			int ligne = sc.nextInt();
			int colonne = sc.nextInt();
			this.coefficient = new double[ligne][colonne];
			for (int i = 0; i < ligne; i++)
				for (int j = 0; j < colonne; j++)
					this.coefficient[i][j] = sc.nextDouble();
			sc.close();

		} catch (FileNotFoundException e) {
			System.out.println("Fichier absent");
		}
	}

	/** Definir ici les autres methodes */

	public void recopie(Matrice arecopier) {
		int ligne, colonne;
		ligne = arecopier.nbLigne();
		colonne = arecopier.nbColonne();
		this.coefficient = new double[ligne][colonne];
		for (int i = 0; i < ligne; i++)
			for (int j = 0; j < colonne; j++)
				this.coefficient[i][j] = arecopier.coefficient[i][j];
	}

	public int nbLigne() {
		return this.coefficient.length;
	}

	public int nbColonne() {
		return this.coefficient[0].length;
	}

	public double getCoef(int ligne, int colonne) {
		return this.coefficient[ligne][colonne];
	}

	public void remplacecoef(int ligne, int colonne, double value) {
		this.coefficient[ligne][colonne] = value;
	}

	public String toString() {
		int ligne = this.nbLigne();
		int colonne = this.nbColonne();
		String matr = "";
		for (int i = 0; i < ligne; i++) {
			for (int j = 0; j < colonne; j++) {
				double val = this.getCoef(i, j);
				// Si la valeur est très proche d'un entier, on l'affiche comme tel
				if (Math.abs(val - Math.round(val)) < EPSILON) {
					if (j == 0) {
						matr += (long) Math.round(val);
					} else {
						matr += " " + (long) Math.round(val);
					}
				} else {
					if (j == 0) {
						matr += val;
					} else {
						matr += " " + val;
					}
				}
			}
			matr += "\n";
		}
		return matr;
	}

	public Matrice produit(double scalaire) {
		int ligne = this.nbLigne();
		int colonne = this.nbColonne();
		for (int i = 0; i < ligne; i++)
			for (int j = 0; j < colonne; j++)
				this.coefficient[i][j] *= scalaire;
		return this;
	}

	static Matrice addition(Matrice a, Matrice b) {
		int ligne = a.nbLigne();
		int colonne = a.nbColonne();
		Matrice mat = new Matrice(ligne, colonne);
		for (int i = 0; i < ligne; i++)
			for (int j = 0; j < colonne; j++)
				mat.coefficient[i][j] = a.coefficient[i][j] + b.coefficient[i][j];
		return mat;
	}

	static Matrice verif_addition(Matrice a, Matrice b) throws Exception {
		if ((a.nbLigne() == b.nbLigne()) && (a.nbColonne() == b.nbColonne())) {
			int ligne = a.nbLigne();
			int colonne = a.nbColonne();
			Matrice mat = new Matrice(ligne, colonne);
			for (int i = 0; i < ligne; i++)
				for (int j = 0; j < colonne; j++)
					mat.coefficient[i][j] = a.coefficient[i][j] + b.coefficient[i][j];
			return mat;
		} else {
			throw new Exception("Les deux matrices n'ont pas les mêmes dimensions !!!");
		}
	}

	static Matrice produit(Matrice a, Matrice b) {
		int ligne, colonne;
		ligne = a.nbLigne();
		colonne = b.nbColonne();
		Matrice mat = new Matrice(ligne, colonne);
		for (int i = 0; i < ligne; i++)
			for (int j = 0; j < colonne; j++) {
				mat.coefficient[i][j] = 0;
				for (int k = 0; k < a.nbColonne(); k++)
					mat.coefficient[i][j] += a.coefficient[i][k] * b.coefficient[k][j];
			}
		return mat;
	}

	static Matrice verif_produit(Matrice a, Matrice b) throws Exception {
		int ligne = 0;
		int colonne = 0;
		if (a.nbColonne() == b.nbLigne()) {
			ligne = a.nbLigne();
			colonne = b.nbColonne();
		} else {
			throw new Exception("Dimensions des matrices à multiplier incorrectes");
		}

		Matrice mat = new Matrice(ligne, colonne);
		for (int i = 0; i < ligne; i++)
			for (int j = 0; j < colonne; j++) {
				mat.coefficient[i][j] = 0;
				for (int k = 0; k < a.nbColonne(); k++)
					mat.coefficient[i][j] += a.coefficient[i][k] * b.coefficient[k][j];
			}
		return mat;
	}

	public Matrice inverse() throws IllegalOperationException {
		if (this.nbLigne() != this.nbColonne())
			throw new IllegalOperationException("La matrice doit être carrée pour avoir une inverse");

		int n = this.nbLigne();
		Matrice inverse = new Matrice(n, n);
		Matrice copyA = new Matrice(n, n);
		copyA.recopie(this);

		// Vecteur factice pour l'initialisation de Helder
		Vecteur dummy = new Vecteur(n);

		try {
			// Factorisation LDR unique de la matrice A
			Helder solver = new Helder(copyA, dummy);
			solver.factorLDR();

			// Pour chaque colonne de la matrice identité (e_j)
			for (int j = 0; j < n; j++) {
				// Création du vecteur e_j (colonne j de l'identité)
				Vecteur e = new Vecteur(n);
				e.remplacecoef(j, 1.0);

				// Résolution de Ax = e_j pour trouver la j-ème colonne de l'inverse
				solver.SetSecondmembre(e);
				Vecteur colInv = solver.resolutionPartielle();

				// Copie du résultat dans la colonne j de la matrice inverse
				for (int i = 0; i < n; i++) {
					inverse.remplacecoef(i, j, colInv.getCoef(i));
				}
			}
		} catch (SysLin.ErreurDimentionSys e) {
			throw new IllegalOperationException("Erreur de dimension inattendue : " + e.getMessage());
		} catch (IrregularSysLinException e) {
			throw new IllegalOperationException("Matrice non inversible (singulière) : " + e.getMessage());
		}

		return inverse;
	}

	double norme_1() {
		double max = 0;
		for (int i = 0; i < this.nbColonne(); i++) {
			double somme = 0;
			for (int j = 0; j < this.nbLigne(); j++) {
				somme += Math.abs(this.getCoef(i, j));
			}
			if (somme >= max)
				max = somme;
		}
		return max;
	}

	double norme_inf() {
		double max = 0;
		for (int i = 0; i < this.nbLigne(); i++) {
			double somme = 0;
			for (int j = 0; j < this.nbColonne(); j++) {
				somme += Math.abs(this.getCoef(i, j));
			}
			if (somme >= max)
				max = somme;
		}
		return max;
	}

	double cond_1() throws IllegalOperationException {
		return this.norme_1() * this.inverse().norme_1();
	}

	double cond_inf() throws IllegalOperationException {
		return this.norme_inf() * this.inverse().norme_inf();
	}

	/**
	 * Multiplie une matrice par un vecteur.
	 * 
	 * @param a La matrice.
	 * @param v Le vecteur.
	 * @return Le vecteur résultat du produit matrice-vecteur.
	 * @throws Exception Si les dimensions ne sont pas compatibles.
	 */
	static Vecteur produitMatriceVecteur(Matrice a, Vecteur v) throws Exception {
		if (a.nbColonne() != v.taille()) {
			throw new Exception("Dimensions incompatibles pour le produit matrice-vecteur");
		}
		Vecteur resultat = new Vecteur(a.nbLigne());
		for (int i = 0; i < a.nbLigne(); i++) {
			double somme = 0;
			for (int j = 0; j < a.nbColonne(); j++) {
				somme += a.getCoef(i, j) * v.getCoef(j);
			}
			resultat.remplacecoef(i, somme);
		}
		return resultat;
	}

	public static void main(String[] args) throws Exception {
		// Test avec une matrice arbitraire inversible
		double mat[][] = { { 2, 1 }, { 1, 2 } };
		Matrice a = new Matrice(mat);

		System.out.println("Matrice A :");
		System.out.println(a);

		try {
			// Calcul de l'inverse
			Matrice inverseA = a.inverse();
			System.out.println("Inverse de A (A^-1) :");
			System.out.println(inverseA);

			// Vérification A * A^-1 = I
			Matrice produit = Matrice.produit(a, inverseA);
			System.out.println("Produit A * A^-1 :");
			System.out.println(produit);

			// Création de la matrice identité pour comparaison
			int n = a.nbLigne();
			Matrice identite = new Matrice(n, n);
			for (int i = 0; i < n; i++)
				identite.remplacecoef(i, i, 1.0);

			// Calcul de la différence (Erreur)
			Matrice diff = new Matrice(n, n);
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					diff.remplacecoef(i, j, produit.getCoef(i, j) - identite.getCoef(i, j));
				}
			}

			// Affichage des erreurs et conditionnements
			System.out.println("Erreur ||A * A^-1 - I||_1   : " + diff.norme_1());
			System.out.println("Erreur ||A * A^-1 - I||_inf : " + diff.norme_inf());
			System.out.println("Conditionnement cond_1(A)   : " + a.cond_1());
			System.out.println("Conditionnement cond_inf(A) : " + a.cond_inf());

		} catch (IllegalOperationException e) {
			System.out.println("Erreur : " + e.getMessage());
		}
	}
}
