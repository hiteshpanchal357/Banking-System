class Account {
    private String name;
    private int balance;

    // construtor

    public Account(String name, int balance) {
        this.name = name;
        this.balance = balance;

    }

    // Getter

    public int getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    // Deposite

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;

        } else {
            System.out.println("Invalid amount");
        }

    }

    // withdraw

    public void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdraw");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        }else{
            balance -= amount;

            System.out.println(amount + "withdraw successfully");   
        }
    }

    
}