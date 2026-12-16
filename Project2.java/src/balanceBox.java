public class balanceBox {
    public int balance = 0; 

    public int addFunds(int added) {
        balance += added;
        return balance;
    }

    public int deductFunds(int deduct) {
        balance -= deduct;
        return balance;
    }

    public int getBalance() {
        return balance;
    }
}
