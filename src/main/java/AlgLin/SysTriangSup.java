package AlgLin;

public class SysTriangSup extends SysLin{

	public SysTriangSup(Matrice matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		super(matriceSystem, secondMembre);
	}

	@Override
	public Vecteur Resolution() throws IrregularSysLinException {
		int n = this.getOrdre();
		Vecteur x = new Vecteur(n);
		Matrice A = this.getmatriceSystem();
		Vecteur b = this.getSecondMembre();

		for (int i = n - 1; i >= 0; i--) {
			double somme = 0;
			for (int j = i + 1; j < n; j++) {
				somme += A.getCoef(i, j) * x.getCoef(j);
			}
			double diag = A.getCoef(i, i);
			if (Math.abs(diag) < 1.0E-06)
				throw new IrregularSysLinException("Piveau nul en ligne" + i);
			x.remplacecoef(i, (b.getCoef(i) - somme) / diag);
		}
		return x;
	}

	public static void main(String[] args) throws Exception {
		double[][] data = {{2, 1}, {0, 2}};
		Vecteur b = new Vecteur(new double[]{5, 4});
		SysTriangSup sys = new SysTriangSup(new Matrice(data), b);
		
		System.out.println("Test - Système triangulaire supérieur 2x2:");
		System.out.println("Matrice A:\n" + sys.getmatriceSystem());
		System.out.println("Vecteur b:\n" + b);
		
		Vecteur x = sys.Resolution();
		System.out.println("Solution x:\n" + x);
		
		// Vérification: calculer Ax - b et sa norme
		Vecteur Ax = Matrice.produitMatriceVecteur(sys.getmatriceSystem(), x);
		Vecteur residuVect = new Vecteur(Ax.taille());
		for (int i = 0; i < Ax.taille(); i++) {
			residuVect.remplacecoef(i, Ax.getCoef(i) - b.getCoef(i));
		}
		System.out.println("Norme L2 du résidu (Ax - b): " + residuVect.normeL2());
		System.out.println("Résidu accepté? " + (residuVect.normeL2() < Matrice.EPSILON));
	}
}
