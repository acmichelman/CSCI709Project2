import java.util.Scanner;

/**
 * Project B: Jukebox
 * Handles credit payments, manages the credit balance, and returns remaining funds
 * @author Alexander Michelman
 */

public class creditPayments implements payments {

    private balanceBox box;
    private Scanner scanner;
    private int amount = 0; //  amount of money added to credit balanceBox

    //  constructor
    public creditPayments(balanceBox box, Scanner scanner) {
        this.box = box;
        this.scanner = scanner;
    }

    //  getter
    public int getBalance() {
        return box.getBalance();
    }

    /**
    ** asks user how much money they would like to add in credit
    **@return amount of money user entered
    */
    public int askForPaymentAmount() {

        while(true) {
            System.out.println("How much money would you like to add? (in cents): ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("exit") || input.equals("e")) {
                return 0;

            } 
            try {
                int enteredAmount = Integer.parseInt(input);

                if (enteredAmount > 0) {
                    return enteredAmount;
                }
            } catch (NumberFormatException e) {
                // Input was not a valid integer
            }
        }
    }


    @Override
    public int takePayment() {
        // Handle credit card payments
        amount = askForPaymentAmount();
        
        return box.addFunds(amount);
    }

    /**   
    ** adds payment to total amount (For javaFX implementation)
    ** @see payments#takePayment()
    ** @return payments added
    */
    public int takePayment(int insertedAmount) {
        // Handle credit card payments
        amount += insertedAmount;

        box.addFunds(insertedAmount);
        
        return box.getBalance();
    }

    @Override
    public String returnFunds() {
        // Return funds to the credit card
        int remaining = box.getBalance();

        box.deductFunds(remaining);

        return "Returned " + remaining + " cents to your card.";
    }
}
