package AlgLin;

/**
 * Classe permettant de résoudre un système linéaire général AX = b
 * en utilisant la factorisation LDR (L: triangulaire inférieure unitaire,
 * D: diagonale, R: triangulaire supérieure unitaire).
 */
public class Helder extends SysLin {

	/**
	 * Constructeur du système de Helder.
	 * 
	 * @param matriceSystem La matrice A du système.
	 * @param secondMembre Le vecteur b du système.
	 * @throws ErreurDimentionSys Si les dimensions ne sont pas compatibles.
	 */
	public Helder(Matrice matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		super(matriceSystem, secondMembre);
	}

	/**
	 * Effectue la factorisation LDR de la matrice A.
	 * Les coefficients de L, D et R sont stockés directement dans la matrice A
	 * selon le schéma expliqué en cours.
	 * 
	 * @throws IrregularSysLinException Si un pivot nul est détecté.
	 */
	public void factorLDR() throws IrregularSysLinException {
		int n = this.getOrdre();
		Matrice A = this.getmatriceSystem();

		// Factorisation LDR selon l'algorithme de Helder
		// Boucle sur les colonnes
		for (int k = 0; k < n; k++) {
			// Récupérer le pivot D[k][k] (actuellement en A[k][k])
			double pivot = A.getCoef(k, k);
			if (Math.abs(pivot) < Matrice.EPSILON)
				throw new IrregularSysLinException("Pivot nul à l'étape " + k);

			// Diviser les éléments L[k+1..n-1][k] par le pivot D[k][k]
			for (int i = k + 1; i < n; i++) {
				A.remplacecoef(i, k, A.getCoef(i, k) / pivot);
			}

			// Mettre à jour les éléments A[i][j] pour i > k et j > k
			// A[i][j] = A[i][j] - L[i][k] * D[k][k] * R[k][j]
			// où L[i][k] est en A[i][k], D[k][k] est en A[k][k], R[k][j] est en A[k][j]
			for (int i = k + 1; i < n; i++) {
				for (int j = k + 1; j < n; j++) {
					double val = A.getCoef(i, j) - A.getCoef(i, k) * A.getCoef(k, j);
					A.remplacecoef(i, j, val);
				}
			}
		}
	}

	/**
	 * Résout le système en supposant que la matrice est déjà factorisée en LDR.
	 * Effectue 3 étapes de résolution:
	 * 1. Lz = b (système triangulaire inférieur unitaire)
	 * 2. Dy = z (système diagonal)
	 * 3. Rx = y (système triangulaire supérieur unitaire)
	 * 
	 * Dans la forme compactée:
	 * - L[i][j] (i > j) contient les éléments de la matrice L
	 * - D[i][i] contient les éléments diagonaux
	 * - (D*R)[i][j] (i < j) contient les éléments de D*R
	 * 
	 * @return Le vecteur solution x.
	 * @throws IrregularSysLinException Si un problème survient lors de la résolution.
	 */
	public Vecteur resolutionPartielle() throws IrregularSysLinException {
		Matrice A = this.getmatriceSystem();
		Vecteur b = this.getSecondMembre();
		int n = this.getOrdre();

		// Étape 1: Résoudre Lz = b (L triangulaire inférieure unitaire)
		// L est la partie triangulaire inférieure de A avec 1 sur la diagonale
		try {
			SysTriangInfUnite sysL = new SysTriangInfUnite(A, b);
			Vecteur z = sysL.Resolution();

			// Étape 2: Résoudre Dy = z (D diagonale)
			// D est la diagonale de A
			try {
				SysDiagonal sysD = new SysDiagonal(A, z);
				Vecteur y = sysD.Resolution();

				// Étape 3: Résoudre Rx = y (R triangulaire supérieure unitaire)
				// La partie supérieure de A contient D*R, donc nous devons extraire R
				// R[i][j] = (D*R)[i][j] / D[i][i] pour i < j
				// Mais nous savons que R a 1 sur la diagonale, donc:
				// Pour résoudre Rx = y où R a unit diagonal:
				// x_n-1 = y_n-1
				// x_i = y_i - sum(R[i][j]*x_j pour j > i)
				// Or, A[i][j] contient D[i][i]*R[i][j], donc:
				// R[i][j] = A[i][j] / D[i][i]
				// Donc: x_i = y_i - sum((A[i][j]/D[i][i])*x_j pour j > i)

				Vecteur x = new Vecteur(n);
				double[] diag = new double[n];
				for (int i = 0; i < n; i++) {
					diag[i] = A.getCoef(i, i);
				}

				// Back substitution: Rx = y
				for (int i = n - 1; i >= 0; i--) {
					double sum = 0;
					for (int j = i + 1; j < n; j++) {
						// R[i][j] = A[i][j] / D[i][i]
						sum += (A.getCoef(i, j) / diag[i]) * x.getCoef(j);
					}
					x.remplacecoef(i, y.getCoef(i) - sum);
				}
				return x;
			} catch (ErreurDimentionSys e) {
				throw new IrregularSysLinException(
					"Erreur dans la résolution du système diagonal: " + e.getMessage());
			}
		} catch (ErreurDimentionSys e) {
			throw new IrregularSysLinException(
				"Erreur dans la résolution du système triangulaire inférieur: " + e.getMessage());
		}
	}

	/**
	 * Résout complètement le système AX = b en effectuant d'abord
	 * la factorisation LDR puis la résolution partielle.
	 * 
	 * @return Le vecteur solution x.
	 * @throws IrregularSysLinException Si un problème survient lors de la factorisation
	 *                                  ou de la résolution.
	 */
	@Override
	public Vecteur Resolution() throws IrregularSysLinException {
		factorLDR();
		return resolutionPartielle();
	}

	/**
	 * Méthode de test pour la classe Helder.
	 */
	public static void main(String[] args) throws Exception {
		System.out.println("=== Test 1: Système 3x3 simple ===\n");

		// Système simple avec solution connue: x = [1, 2, 3]
		// A = [[4, 3, 2],    b = [4*1 + 3*2 + 2*3] = [16]
		//      [6, 3, 4],        [6*1 + 3*2 + 4*3] = [24]
		//      [2, 1, 3]]        [2*1 + 1*2 + 3*3] = [13]
		double[][] data = { { 4, 3, 2 }, { 6, 3, 4 }, { 2, 1, 3 } };
		Vecteur b = new Vecteur(new double[] { 16, 24, 13 });

		// Recopier la matrice d'origine pour la vérification finale
		Matrice AOriginal = new Matrice(data.length, data[0].length);
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				AOriginal.remplacecoef(i, j, data[i][j]);
			}
		}

		// Créer le système de Helder
		Helder sys = new Helder(new Matrice(data), b);

		System.out.println("Matrice A (originale):");
		System.out.println(AOriginal);

		System.out.println("Vecteur b:");
		System.out.println(b);

		// Résoudre le système
		Vecteur x = sys.Resolution();

		System.out.println("Solution x:");
		System.out.println(x);

		// Vérification: calculer Ax - b et sa norme
		Vecteur Ax = Matrice.produitMatriceVecteur(AOriginal, x);
		Vecteur residuVect = new Vecteur(Ax.taille());
		for (int i = 0; i < Ax.taille(); i++) {
			residuVect.remplacecoef(i, Ax.getCoef(i) - b.getCoef(i));
		}

		System.out.println("Vecteur Ax:");
		System.out.println(Ax);

		System.out.println("Norme L2 du résidu (Ax - b): " + residuVect.normeL2());
		System.out.println("Résidu accepté? " + (residuVect.normeL2() < Matrice.EPSILON));

		// Test 2: Résolution successive de A²x = b
		System.out.println("\n=== Test 2: Résolution de A²x = b ===\n");

		// A² = A*A
		Matrice ASquared = Matrice.produit(AOriginal, AOriginal);
		System.out.println("Matrice A² (A*A):");
		System.out.println(ASquared);

		// Recopier A² pour la vérification
		Matrice ASquaredOriginal = new Matrice(ASquared.nbLigne(), ASquared.nbColonne());
		ASquaredOriginal.recopie(ASquared);

		// Pour A²x = b, on doit calculer b' = A*b d'abord, puis résoudre Ax = b'
		Vecteur bPrime = Matrice.produitMatriceVecteur(AOriginal, b);
		System.out.println("Vecteur b' = A*b:");
		System.out.println(bPrime);

		// Résoudre A²x = b
		Helder sys2 = new Helder(ASquared, b);
		Vecteur xSquared = sys2.Resolution();

		System.out.println("Solution x de A²x = b:");
		System.out.println(xSquared);

		// Vérification
		Vecteur AxSquared = Matrice.produitMatriceVecteur(ASquaredOriginal, xSquared);
		Vecteur residuSquared = new Vecteur(AxSquared.taille());
		for (int i = 0; i < AxSquared.taille(); i++) {
			residuSquared.remplacecoef(i, AxSquared.getCoef(i) - b.getCoef(i));
		}

		System.out.println("Vecteur A²x:");
		System.out.println(AxSquared);

		System.out.println("Norme L2 du résidu (A²x - b): " + residuSquared.normeL2());
		System.out.println("Résidu accepté? " + (residuSquared.normeL2() < Matrice.EPSILON));
	}
}
