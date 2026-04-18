package app;

import bank.*;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);
        System.out.println("MiniBank started");
        System.out.println("Type commands. 'exit' to quit.");

        while (true) {

            System.out.print("> ");
            String command = sc.next();

            if (command.equals("exit")) {
                break;
            }

            try {

                switch (command) {

                    case "new_savings":
                        String owner = sc.next();
                        int initial = sc.nextInt();
                        int interest = sc.nextInt();
                        bank.createSavings(owner, initial, interest);                        
                        break;
                    
                    case "new_checking":
                        String ownerChecking = sc.next();
                        int initialChecking = sc.nextInt();
                        int overdraft = sc.nextInt();
                        bank.createChecking(ownerChecking, initialChecking, overdraft); 
                        break;
                    
                    case "deposit":
                        String id = sc.next();
                        int amountCents = sc.nextInt();
                        Account a = bank.findById(id);
                        if (a == null) {
                            System.out.println("ID not found");
                            break;
                        }
                        a.deposit(amountCents);
                        break;
                    
                    case "withdraw":
                        String idW = sc.next();
                        int amountCentsW = sc.nextInt();
                        Account aW = bank.findById(idW);
                        if (aW == null) {
                            System.out.println("ID not found");
                            break ;
                        }
                        aW.withdraw(amountCentsW);
                        break;
                    
                    case "transfer":
                        String fromId = sc.next();
                        String toId = sc.next();
                        int amountCentsT = sc.nextInt();
                        Account fromTemp = bank.findById(fromId);
                        if (fromTemp == null) {
                            System.out.println("From ID not found");
                            break ;
                        }
                        if (!(fromTemp instanceof CheckingAccount)) {
                            System.out.println("Only Checking Acoounts can transfer");
                            break;
                        }
                        CheckingAccount from = (CheckingAccount) fromTemp;
                        Account to = bank.findById(toId);
                        if (to == null) {
                            System.out.println("To ID not found");
                            break ;
                        }
                        from.transferTo(to, amountCentsT);
                        break;
                    
                    case "list":
                        bank.listAccounts();
                        break;
                    
                    case "stats":
                        System.out.println(BankStats.getCreatedAccounts());
                        break;
                    
                    case "monthly":
                        bank.monthlyProcess();
                        break;
                    
                    default:
                        System.out.println("Unknown command");
                } 


            } catch (BankException e) {
                System.out.println("Bank error: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Goodbye.");
    }
}