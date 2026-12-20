public class balanceBox {
    /**
     * Project B: Jukebox
     * Stores and manages the balance for coin or credit payments
     * @author Alexander Michelman
     */
    public int balance = 0; 

    /**
    ** Method when called allows funds to be added to specific balance box
    **@param the amount added
    **@return total balance
    */
    public int addFunds(int added) {
        balance += added;
        return balance;
    }

    /**
    ** Method when called allows funds to be deducted to specific balance box
    **@param the amount duducted
    **@return total balance
    */
    public int deductFunds(int deduct) {
        balance -= deduct;
        return balance;
    }

    /**
    ** See balance of balance box
    **@return total balance
    */
    public int getBalance() {
        return balance;
    }
}
