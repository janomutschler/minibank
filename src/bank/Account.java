package bank;


public abstract class Account {
	private final String id;

	private String owner;

	private int balanceCents;

	protected Account(String id, String owner, int initialBalanceCents) 
		throws InvalidAmountException {
		this.id = id;
		this.owner = owner;
		if (initialBalanceCents < 0) {
			throw new InvalidAmountException("Initial Balance cant be negativ");
		}
		this.balanceCents = initialBalanceCents;
	}

	public final void deposit(int amountCents) 
		throws InvalidAmountException {
		if (amountCents <= 0) {
			throw new InvalidAmountException("Can't deposit 0 or a negativ amount");
		}
		changeBalance(amountCents);
		log("Deposit of " + amountCents + 
				" cents successful, final balance " + this.balanceCents + " cents"
		);
	}

	public void withdraw(int amountCents)
		throws InvalidAmountException, InsufficientFundsException {
		if (amountCents <= 0) {
			throw new InvalidAmountException("Can't withdraw 0 or a negativ amount");
		}
		if (amountCents > this.balanceCents) {
			throw new InsufficientFundsException("Isufficient Balance");
		}
		changeBalance(-1 * amountCents);
		log("Withdrawment of " + amountCents + 
				" cents successful, final balance " + this.balanceCents + " cents"
		);
	}

	protected void changeBalance(int deltaCents) {
		this.balanceCents += deltaCents;
	}
	public int getBalanceCents() {
		return balanceCents;
	}

	public String getId() {
		return id;
	}

	public String getOwner() {
		return owner;
	}

	public abstract String getType();

	protected void log(String msg) {
   		System.out.println("[Account " + id + "] " + msg);
	}
}