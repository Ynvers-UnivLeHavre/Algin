package AlgLin;

public class SysTriangInf extends SysLin{

	public SysTriangInf(Matrice matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		super(matriceSystem, secondMembre);
	}

	@Override
	public Vecteur Resolution() throws IrregularSysLinException {
		int n = this.getOrdre();
		Vecteur x = new Vecteur(n);
		Matrice A = this.getmatriceSystem();
		Vecteur b = this.getSecondMembre();

		for (int i = 0; i <n; i++) {
			double somme = 0;
			for (int j = 0; j < i; j++) {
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
		double[][] data = {{2, 0}, {4, 1}};
		Vecteur b = new Vecteur(new double[]{2, 5});
		SysTriangInf sys = new SysTriangInf(new Matrice(data), b);
		
		System.out.println("Test - Système triangulaire inférieur 2x2:");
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
