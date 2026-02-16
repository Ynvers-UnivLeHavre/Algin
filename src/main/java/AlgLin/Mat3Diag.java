package AlgLin;

public class Mat3Diag extends Matrice {

	public Mat3Diag(int dim1, int dim2) throws IllegalOperationException {
		super(verifierDimension1(dim1), dim2);
	}

	public Mat3Diag(double tableau[][]) throws IllegalOperationException {
		super(verifierDimension2(tableau));
	}

	public Mat3Diag(int dim) {
		super(3, dim);
	}

	private static int verifierDimension1(int dim1) throws IllegalOperationException {
		if (dim1 != 3) {
			throw new IllegalOperationException("Erreur : dim1 doit valoir 3.");
		}
		return dim1;
	}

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

	public static Vecteur produit(Mat3Diag A, Vecteur V) throws Exception {
		if (A.nbColonne() != V.taille()) {
			throw new Exception("Dimensions incompatibles pour le produit Mat3Diag * Vecteur");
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