package AlgLin;

public class SysTriangSupUnit extends SysTriangSup{

	public SysTriangSupUnit(Matrice matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		super(matriceSystem, secondMembre);
	}

	@Override
	public Vecteur	Resolution() throws IrregularSysLinException {
		int n = getOrdre();
		Vecteur x = new Vecteur(n);
		for (int i = n - 1; i >= 0; i--) {
			double somme = 0;
			for (int j = i + 1; j < n; j++) 
				somme += getmatriceSystem().getCoef(i, j) * x.getCoef(j);
			x.remplacecoef(i, getSecondMembre().getCoef(i) - somme);
		}
		return x;
	}

	public static void main(String[] args) throws Exception {
		// Système triangulaire supérieur unitaire
		// 1*x1 + 1*x2 = 5  =>  x1 = 2
		// 0*x1 + 1*x2 = 3  =>  x2 = 3
		double[][] data = {{1, 1}, {0, 1}};
		Vecteur b = new Vecteur(new double[]{5, 3});
		SysTriangSupUnit sys = new SysTriangSupUnit(new Matrice(data), b);
		
		System.out.println("Test - Système triangulaire supérieur unitaire 2x2:");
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
