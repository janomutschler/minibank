package bank;

public class CheckingAccount extends Account implements Transferable {

	private final int overdraftLimitCents;

	public CheckingAccount(String id, String owner, int initialBalanceCents, int overdraftLimitCents)
		throws InvalidAmountException {
		super(id, owner, initialBalanceCents);
		if (overdraftLimitCents < 0)
			throw new InvalidAmountException("Overdraft limit cant be negativ!");
		this.overdraftLimitCents = overdraftLimitCents;
		log("Checking Account succesfully created with initial balance of " + initialBalanceCents
			+ "\nand interest of" + overdraftLimitCents);
	}

	@Override
	public String getType() {
		return "CHECKING";
	}

	@Override
	public void withdraw(int amountCents)
		throws InvalidAmountException, InsufficientFundsException {
		if (amountCents <= 0) {
			throw new InvalidAmountException("Can't withdraw 0 or a negativ amount");
		}
		if (amountCents > (getBalanceCents() + overdraftLimitCents)) {
			throw new InsufficientFundsException("Isufficient Balance");
		}
		changeBalance(-1 * amountCents);
		log("Withdrawment of " + amountCents + 
				" cents successful, final balance " + getBalanceCents() + " cents"
		);
	}

	@Override
	public void transferTo(Account other, int amountCents) throws BankException {
		withdraw(amountCents);
		other.deposit(amountCents);
	}
}