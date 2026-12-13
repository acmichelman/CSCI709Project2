public class creditPayments implements payments {
    @Override
    public int takePayment() {
        // Handle credit card payments
        return 0;
    }

    @Override
    public String returnFunds() {
        // Return funds to the credit card
        return "";
    }
}
