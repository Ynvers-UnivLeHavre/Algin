package AlgLin;

public class SysDiagonal extends SysLin{

	public SysDiagonal(Matrice matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		super(matriceSystem, secondMembre);

	}

	@Override
	public Vecteur Resolution() throws IrregularSysLinException {
		int n = this.getOrdre();
		Vecteur x = new Vecteur(n);
		Matrice A = this.getmatriceSystem();
		Vecteur b = this.getSecondMembre();

		for (int i = 0; i < n; i++) {
			double diag = A.getCoef(i, i);
			if (Math.abs(diag) < Matrice.EPSILON)
				throw new IrregularSysLinException("Pivot nul en ligne " + i);
			x.remplacecoef(i, b.getCoef(i) / diag);
		}
		return x;
	}

	public static void main(String[] args) throws Exception {
		// Test 1: Simple diagonal system
		// 2x1 + 0x2 = 4  =>  x1 = 2
		// 0x1 + 3x2 = 9  =>  x2 = 3
		double[][] data = {{2, 0}, {0, 3}};
		Vecteur b = new Vecteur(new double[]{4, 9});
		SysDiagonal sys = new SysDiagonal(new Matrice(data), b);
		
		System.out.println("Test 1 - Système diagonal 2x2:");
		System.out.println("Matrice A:\n" + sys.getmatriceSystem());
		System.out.println("Vecteur b:\n" + b);
		
		Vecteur x = sys.Resolution();
		System.out.println("Solution x:\n" + x);
		
		// Vérification: calculer Ax - b et sa norme
		Vecteur Ax = Matrice.produitMatriceVecteur(sys.getmatriceSystem(), x);
		// Créer le vecteur résidu (Ax - b)
		Vecteur residuVect = new Vecteur(Ax.taille());
		for (int i = 0; i < Ax.taille(); i++) {
			residuVect.remplacecoef(i, Ax.getCoef(i) - b.getCoef(i));
		}
		System.out.println("Norme L2 du résidu (Ax - b): " + residuVect.normeL2());
		System.out.println("Résidu accepté? " + (residuVect.normeL2() < Matrice.EPSILON));
	}
	
}
