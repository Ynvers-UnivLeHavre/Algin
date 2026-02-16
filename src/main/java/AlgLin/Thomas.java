package AlgLin;

/**
 * Implémente l'algorithme de Thomas pour résoudre les systèmes linéaires
 * tridiagonaux.
*/
public class Thomas extends SysLin {

	/**
	 * Constructeur pour l'algorithme de Thomas.
	 * @param matriceSystem La matrice tridiagonale du système.
	 * @param secondMembre Le vecteur second membre du système.
	 * @throws ErreurDimentionSys Si les dimensions sont incompatibles.
	*/
	public Thomas(Mat3Diag matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		super(matriceSystem, secondMembre);
	}

	/**
	 * Résout le système linéaire Ax = B en utilisant l'algorithme de Thomas.
	 * @return Le vecteur solution x.
	 * @throws IrregularSysLinException Si le système est singulier ou invalide.
	*/
	@Override
	public Vecteur Resolution() throws IrregularSysLinException {
		Mat3Diag A = (Mat3Diag) this.getmatriceSystem();
		int n = A.nbColonne();
		Vecteur d_vect = this.getSecondMembre();

		double[] p = new double[n];
		double[] q = new double[n];
		double[] x = new double[n];

		p[0] = -A.coefficient[2][0] / A.coefficient[1][0];
		q[0] = d_vect.getCoef(0) / A.coefficient[1][0];

		if (p[0] == 0)
			throw new IrregularSysLinException("Pivot nul à l'indice 0");

		for (int i = 0; i < n - 1; i++) {
			double ai_plus_1 = A.coefficient[0][i + 1];
			double bi_plus_1 = A.coefficient[1][i + 1];
			double ci_plus_1 = (i + 1 < n - 1) ? A.coefficient[2][i + 1] : 0;

			double temp = (ai_plus_1 * p[i]) + bi_plus_1;
			if (temp == 0)
				throw new IrregularSysLinException("Division par zéro à l'indice " + i);

			if (i + 1 < n - 1)
				p[i + 1] = -ci_plus_1 / temp;
			q[i + 1] = (d_vect.getCoef(i + 1) - (ai_plus_1 * q[i])) / temp;
		}

		x[n - 1] = q[n - 1];

		for (int i = n - 2; i >= 0; i--)
			x[i] = (p[i] * x[i + 1]) + q[i];

		return new Vecteur(x);
	}

	public static void main(String[] args) {
		try {
			double[][] coeffs = {
					{ 0, -1, -1, -1 },
					{ 2, 2, 2, 1 },
					{ -1, -1, -1, 0 }
			};
			Mat3Diag A = new Mat3Diag(coeffs);
			System.out.println(A);

			Vecteur D = new Vecteur(new double[] { 0, 0, 1, 0 });
			System.out.println(D);

			System.out.println("--- Résolution du système Ax = B ---");
			Thomas solveur = new Thomas(A, D);
			Vecteur X = solveur.Resolution();
			System.out.print(X);

			System.out.println("\n--- Vérification ---");
			System.out.println("A * X = " + Mat3Diag.produit(A, X));
			System.out.println("D = " + D);

		} catch (IllegalOperationException | ErreurDimentionSys | IrregularSysLinException e) {
			System.err.println("Erreur de calcul : " + e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
