package bank;

import java.util.ArrayList;

public class Bank {
	private ArrayList<Account> accounts;

	private static int nextId = 1;

	public Bank() {
		accounts = new ArrayList<>();
	}

	public Account createSavings(String owner, int initial, int interestBps)
		throws BankException {
		String id = String.format("A%04d", nextId);
		Account a = new SavingsAccount(id, owner, initial, interestBps);
		nextId++;
		accounts.add(a);
		BankStats.accountCreated();
		return a;
	}

	public Account createChecking(String owner, int initial, int overdraft)
		throws BankException {
		String id = String.format("A%04d", nextId);
		Account a = new CheckingAccount(id, owner, initial, overdraft);
		nextId++;
		accounts.add(a);
		BankStats.accountCreated();
		return a;
	}

	public Account findById(String id) {
		for (Account a : accounts) {
			if (id.equals(a.getId())) {
				return a;
			}
		}
		return null;
	}

	public void listAccounts() {
		for (Account a : accounts) {
			System.out.println("[Account " + a.getId() + "] " + "owner: " + a.getOwner() + " balance: " + a.getBalanceCents() + " type: " + a.getType());
		}
	}

	public void monthlyProcess()
		throws BankException {
			for (Account a : accounts) {
				if (a instanceof SavingsAccount) {
					SavingsAccount s = (SavingsAccount) a;
					s.applyMonthlyInterest();
				}
			}
		}
}