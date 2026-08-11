package extensions;
import java.util.Scanner;
class InvalidPinException extends Exception{
    public String toString(){
        return"InvalidPinException: Invalid PIN entered. you have entered wrong pin 3 times your account is locked.";
    }
}
class InsufficientBalanceException extends Exception{
    public String toString(){
        return"InsufficientBalanceException: Insufficient balance in the account.";
       }   }
class InvalidAmountException extends Exception{
    public String toString(){
        return"InvalidAmountException: Invalid amount entered.";
    }
}
class AccountLockedException extends Exception{
    public String toString(){
        return"AccountLockedException: Account is locked due to multiple failed login attempts.";
    }
}

public class AtmProgram {
    private double balance = 1000.0;
    private int pin = 1234;
    private int Attempts = 0;

    public void checkPin(int enteredPin) throws InvalidPinException, AccountLockedException {
        if (Attempts >= 3) {
            throw new AccountLockedException();
        }
        if (enteredPin != pin) {
            Attempts++;
            throw new InvalidPinException();
        }
        System.out.println("PIN verified successfully.");
        Attempts = 0;
    }

    public void withdraw(double amount) throws InsufficientBalanceException, InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException();
        }
        if (amount > balance) {
            throw new InsufficientBalanceException();
        }
        balance -= amount;
        System.out.println("Withdrawn amount: " + amount);
        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException();
        }
        balance += amount;
        System.out.println("Deposited amount: " + amount);
        System.out.println("Deposit successful. New balance: " + balance);
    }

    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AtmProgram atm = new AtmProgram();

        while (true) {
            System.out.println("Enter your PIN:");
            int enteredPin = sc.nextInt();
            try {
                atm.checkPin(enteredPin);
                System.out.println("Choose an option: 1. Withdraw 2. Deposit 3. Check Balance 4. Exit");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Enter amount to withdraw:");
                        double withdrawAmount = sc.nextDouble();
                        atm.withdraw(withdrawAmount);
                        break;
                    case 2:
                        System.out.println("Enter amount to deposit:");
                        double depositAmount = sc.nextDouble();
                        atm.deposit(depositAmount);
                        break;
                    case 3:
                        atm.checkBalance();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
            } catch (InvalidPinException | InsufficientBalanceException | InvalidAmountException | AccountLockedException e) {
                System.out.println(e);
            }
        }
    }
}
