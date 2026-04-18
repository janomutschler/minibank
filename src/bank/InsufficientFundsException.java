package bank;

class InsufficientFundsException extends BankException {
	public InsufficientFundsException(String m) {
		super(m);
	}
}