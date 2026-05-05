public class Main {

    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount("Hitesh", 1000, 0.05);
        CurrentAccount c1 = new CurrentAccount("Raj", 500, 1000);

        BankService bank = new BankService();

        bank.addAccount(s1);
        bank.addAccount(c1);

        s1.deposit(5000);
        s1.addInterest();

        c1.withdraw(12000);

        bank.transfer(s1, c1, 3000);

        bank.showAllAccounts();
    }
}