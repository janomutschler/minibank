package bank;

public interface Transferable {
	void transferTo(Account other, int amountCents) throws BankException;
}