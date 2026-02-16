package AlgLin;

public class IrregularSysLinException extends Exception {
	public IrregularSysLinException(String message) {
		super("Système irrégulier : " + message);
	}
}
