public class Transaction {
    
    String type;
    int amount ;

    public Transaction (String type , int amount){
        this.type = type;
        this.amount=amount;
    }

    public void print(){
        System.out.println(type + " : " + amount);
    }
}
