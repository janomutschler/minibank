package bank;

public class BankStats {
	private static int createdAccounts = 0;

	public static int getCreatedAccounts() {
		return createdAccounts;
	}

	static void accountCreated() {
		createdAccounts++;
	}

	private BankStats() {}
}