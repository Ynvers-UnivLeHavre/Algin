package AlgLin;

public class IllegalOperationException extends Exception {
	public IllegalOperationException(String message) {
		super("Opération illégale : " + message);
	}
}
