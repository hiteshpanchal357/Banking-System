class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String name, int balance, double interestRate) {
        super(name, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        int interest = (int) (getBalance() * interestRate);
        deposit(interest);
    }

}
