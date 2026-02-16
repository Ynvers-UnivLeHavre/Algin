package AlgLin;

public class HilbertMatrice extends Matrice {

	public HilbertMatrice(int n) {
		super(n, n);
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				this.coefficient[i][j] = 1.0 / (i + j + 1);
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("Analyse des matrices de Hilbert d'ordre 3 à 15");
		System.out.println(
				"-------------------------------------------------------------------------------------------------------------------------");
		System.out.printf("%-5s | %-20s | %-20s | %-20s | %-20s%n",
				"Ordre", "Err ||H*H^-1 - I||_1", "Err ||H*H^-1 - I||_inf", "Cond_1(H)", "Cond_inf(H)");
		System.out.println(
				"-------------------------------------------------------------------------------------------------------------------------");

		for (int n = 3; n <= 15; n++) {
			try {
				HilbertMatrice H = new HilbertMatrice(n);
				Matrice invH = H.inverse();

				// Vérification H * H^-1 = I
				Matrice produit = Matrice.produit(H, invH);
				Matrice identite = new Matrice(n, n);
				for (int i = 0; i < n; i++)
					identite.remplacecoef(i, i, 1.0);

				Matrice diff = new Matrice(n, n);
				for (int i = 0; i < n; i++) {
					for (int j = 0; j < n; j++) {
						diff.remplacecoef(i, j, produit.getCoef(i, j) - identite.getCoef(i, j));
					}
				}

				double err1 = diff.norme_1();
				double errInf = diff.norme_inf();
				double cond1 = H.cond_1();
				double condInf = H.cond_inf();

				System.out.printf("%-5d | %-20e | %-20e | %-20e | %-20e%n",
						n, err1, errInf, cond1, condInf);

			} catch (Exception e) {	
				System.out.printf("%-5d | %-20s | %-20s | %-20s | %-20s%n",
						n, "Erreur: " + e.getMessage(), "", "", "");
			}
		}
		System.out.println(
				"-------------------------------------------------------------------------------------------------------------------------");
	}
}
