package AlgLin;

/**
 * Représente une matrice tridiagonale.
 * Une matrice tridiagonale est une matrice carrée dont tous les éléments sont nuls, 
 * sauf ceux de la diagonale principale et des deux diagonales adjacentes.
*/
public class Mat3Diag extends Matrice {

	/**
	 * Constructeur pour une matrice tridiagonale dont on donne les dimensions.
	 * @param dim1 La dimension de la matrice (obligatoirement 3).
	 * @param dim2 La dimension de la matrice.
	 * @throws IllegalOperationException Si dim1 n'est pas égal à 3.
	 */
	public Mat3Diag(int dim1, int dim2) throws IllegalOperationException {
		super(verifierDimension1(dim1), dim2);
	}

	/**
	 * Constructeur pour une matrice tridiagonale avec un tableau de coefficients.
	 * @param tableau Le tableau de coefficients de la matrice tridiagonale.
	 * @throws IllegalOperationException Si le tableau n'est pas valide.
	 */
	public Mat3Diag(double tableau[][]) throws IllegalOperationException {
		super(verifierDimension2(tableau));
	}

	/**
	 * Constructeur pour une matrice tridiagonale dont on donne la dimension.
	 * @param dim La dimension de la matrice.
	 */
	public Mat3Diag(int dim) {
		super(3, dim);
	}

	/**
	 * Vérifie si la dimension de la matrice est valide.
	 * @param dim1 La dimension de la matrice.
	 * @return La dimension de la matrice.
	 * @throws IllegalOperationException Si la dimension n'est pas valide.
	 */
	private static int verifierDimension1(int dim1) throws IllegalOperationException {
		if (dim1 != 3) {
			throw new IllegalOperationException("Erreur : dim1 doit valoir 3.");
		}
		return dim1;
	}

	/**
	 * Vérifie si la dimension du tableau est valide.
	 * @param tableau Le tableau de coefficients de la matrice tridiagonale.
	 * @return Le tableau de coefficients de la matrice tridiagonale.
	 * @throws IllegalOperationException Si la dimension du tableau n'est pas valide.
	 */
	private static double[][] verifierDimension2(double tableau[][]) throws IllegalOperationException {
		if (tableau == null || tableau.length != 3)
			throw new IllegalOperationException("Erreur : Le tableau doit valoir 3.");
		return tableau;
	}

	@Override
	public int nbLigne() {
		return this.coefficient[0].length;
	}

	@Override
	public int nbColonne() {
		return this.coefficient[0].length;
	}

	/**
	 * Retourne le coefficient de la matrice à la position (ligne, colonne) adaptée à une matrice tridiagonale.
	 * @param ligne La ligne de la matrice.
	 * @param colonne La colonne de la matrice.
	 * @return Le coefficient de la matrice à la position (ligne, colonne).
	 */
	@Override
	public double getCoef(int ligne, int colonne) {
		if (ligne == colonne) {
			return this.coefficient[1][ligne];
		} else if (ligne == colonne + 1) {
			return this.coefficient[0][ligne];
		} else if (ligne == colonne - 1) {
			return this.coefficient[2][ligne];
		} else {
			return 0.0;
		}
	}

	/**
	 * Calcule le produit d'une matrice tridiagonale par un vecteur.
	 * @param A La matrice tridiagonale.
	 * @param V Le vecteur.
	 * @return Le vecteur résultat du produit.
	 * @throws IllegalOperationException Si les dimensions sont incompatibles.
	 */
	public static Vecteur produit(Mat3Diag A, Vecteur V) throws IllegalOperationException {
		if (A.nbColonne() != V.taille()) {
			throw new IllegalOperationException("Dimensions incompatibles pour le produit Mat3Diag * Vecteur");
		}

		int n = A.nbColonne();
		Vecteur res = new Vecteur(n);

		double[] lower = A.coefficient[0];
		double[] diag = A.coefficient[1];
		double[] upper = A.coefficient[2];

		for (int i = 0; i < n; i++) {
			double sum = diag[i] * V.getCoef(i);
			if (i > 0) {
				sum += lower[i] * V.getCoef(i - 1);
			}
			if (i < n - 1) {
				sum += upper[i] * V.getCoef(i + 1);
			}
			res.remplacecoef(i, sum);
		}

		return res;
	}
}