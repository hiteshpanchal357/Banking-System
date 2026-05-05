import java.util.ArrayList;

class BankService {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void transfer(Account from, Account to, int amount) {

        if (amount <= 0) {
            System.out.println("Invalid transfer");
            return;
        }

        from.withdraw(amount);
        to.deposit(amount);
    }

    public void showAllAccounts() {
        for (Account acc : accounts) {
            System.out.println(acc.getName() + " - " + acc.getBalance());
        }
    }
}