# Mini Project: “MiniBank” (Console App)

## Goal

You build a tiny banking system where you can create users + accounts, deposit/withdraw, and see statistics.

You’ll implement it in multiple files (like real Java), but still small.

## 1) Packages + class structure

### Create this folder structure:

	minibank/
	src/
		app/
		Main.java
		bank/
		Bank.java
		BankStats.java
		Account.java
		SavingsAccount.java
		CheckingAccount.java
		Transferable.java
		BankException.java
		InsufficientFundsException.java
		InvalidAmountException.java

Use packages:

	package app; for Main

	package bank; for all bank classes/interfaces/exceptions

## 2) Access modifiers (must use all)

- private fields everywhere

- public methods for API

- at least one protected method/field in Account

- at least one member with default (package-private) access (no modifier) inside bank/ and prove it works by using it from another class in bank/ but not from app/

## 3) Abstract class: Account

### Create abstract class Account with:

- private final String id

- private String owner

- private int balanceCents (store money as cents → avoids float issues)

- protected Account(String id, String owner, int initialBalanceCents) constructor that:

	- throws InvalidAmountException if initialBalanceCents < 0

- public final void deposit(int amountCents):

	- throws InvalidAmountException if amountCents <= 0

	- increases balance

- public void withdraw(int amountCents):

	- throws InvalidAmountException if amountCents <= 0

	- throws InsufficientFundsException if amountCents > balance

	- decreases balance

- public int getBalanceCents()

- public String getId()

- public String getOwner()

- public abstract String getType() (implemented by subclasses)

### Also include one protected helper:

- protected void log(String msg) (prints something like [Account:id] msg)

## 4) Inheritance: two account types

### SavingsAccount extends Account

- has private final int interestBps (basis points, e.g. 250 = 2.50%)

- public void applyMonthlyInterest() that updates balance

- getType() returns "SAVINGS"

### CheckingAccount extends Account implements Transferable

- has private final int overdraftLimitCents

- override withdraw to allow balance going negative down to overdraft limit

- getType() returns "CHECKING"

- implement interface method transferTo(Account other, int amountCents):

	- withdraw from this

	- deposit to other

## 5) Interface: Transferable

Create:

	public interface Transferable {
		void transferTo(Account other, int amountCents) throws BankException;
	}
## 6) Exception handling (custom + hierarchy)

Create:

	class BankException extends Exception

	class InvalidAmountException extends BankException

	class InsufficientFundsException extends BankException

Use throws properly on methods that can fail.

## 7) static concept

### Create BankStats with:

	private static int createdAccounts = 0;

	static void accountCreated() increments it

	public static int getCreatedAccounts()

Every time an Account subclass is created, it must call BankStats.accountCreated().

Also in Bank, use a private static int nextId = 1; to generate ids like "A0001", "A0002".

## 8) Bank class (composition)

### Create class Bank that stores accounts:

- Use ArrayList<Account>

- Methods:

		public Account createSavings(String owner, int initial, int interestBps)

		public Account createChecking(String owner, int initial, int overdraft)

		public Account findById(String id) (returns null if not found)

		public void listAccounts() prints all

		public void monthlyProcess() applies interest to all savings accounts

## 9) Interactive CLI (Main)

### Main must:

	show a menu loop

	read commands from user

	call Bank methods

	catch exceptions and print friendly error messages

### Minimum commands

	new_savings <owner> <initialCents> <interestBps>

	new_checking <owner> <initialCents> <overdraftCents>

	deposit <id> <amountCents>

	withdraw <id> <amountCents>

	transfer <fromId> <toId> <amountCents>

	list

	stats (prints created accounts)

	monthly

	exit

## How to compile & run (WSL)

From the minibank folder:

	mkdir -p out
	javac -d out $(find src -name "*.java")
	java -cp out app.Main

If you don’t have find (you do on Debian), you can compile with explicit file list later.

## What you’ll learn from this

	Why Java uses modifiers per member (you’ll feel it)

	How package-private works (default modifier)

	Abstract vs interface in real code

	Exception flow (throws, try/catch)

	static counters + id generators

	Inheritance override rules (@Override)