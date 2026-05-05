class CurrentAccount extends Account{


    private int overdraftLimit;

    public CurrentAccount(String name, int balance, int overdraftLimit) {
        super(name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    //over ride 

    public void withdraw(int amount){

        if(amount <= 0 ){
            System.out.println("Invalid withdraw");
        }
        else if (amount > getBalance() + overdraftLimit) {
            System.out.println("Limit exceeded");
            return;
        }
        // override logic
        int newBalance = getBalance() - amount;

        // trick: direct set nahi hai, isliye deposit(-amount)
        deposit(-amount);

    }

}