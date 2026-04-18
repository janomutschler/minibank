package bank;


public class SavingsAccount extends Account {

	private final int interestBps;

	public SavingsAccount(String id, String owner, int initialBalanceCents, int interestBps)
		throws InvalidAmountException {
		super(id, owner, initialBalanceCents);
		if (0 > interestBps || interestBps > 2000) {
			throw new InvalidAmountException("Invalid Interest Rate");
		}
		this.interestBps = interestBps;
		log("Savings Account succesfully created with initial balance of " + initialBalanceCents
			+ "\nand interest bps of " + interestBps);
	}

	@Override
	public String getType() {
		return "SAVINGS";
	}

	public void applyMonthlyInterest()
		throws InvalidAmountException {
		int balance = getBalanceCents();
		if (interestBps <= 0)
			return;
		int interest = balance * interestBps / 10000;
		if (interest <= 0)
			return;
		deposit(interest); 
	}
}