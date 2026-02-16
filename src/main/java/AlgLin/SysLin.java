package AlgLin;

public abstract class SysLin {
	private int		ordre;
	private Matrice	matriceSystem;
	private Vecteur	secondMembre;

	public	SysLin(Matrice matriceSystem, Vecteur secondMembre) throws ErreurDimentionSys {
		if (matriceSystem.nbLigne() != matriceSystem.nbColonne() || 
			matriceSystem.nbLigne() != secondMembre.taille())
			throw new ErreurDimentionSys();
		this.matriceSystem = matriceSystem;
		this.secondMembre = secondMembre;
		this.ordre = matriceSystem.nbLigne();
	}

	public int	getOrdre() {
		return this.ordre;
	}

	public Matrice	getmatriceSystem() {
		return this.matriceSystem;
	}

	public Vecteur	getSecondMembre() {
		return this.secondMembre;
	}

	public void	SetSecondmembre(Vecteur b) {
		this.secondMembre = b;
	}

	abstract public Vecteur	Resolution() throws IrregularSysLinException;

	static class ErreurDimentionSys extends Exception {
		ErreurDimentionSys() {
			super("Erreur : Dimensions incompatibles.");
		}
	}
}