import java.util.Scanner;

public class coinPayments implements payments {

    private balanceBox box;
    private Scanner scanner;
    private int amount = 0; //  amount of money added or subtracted
                            // p,  n,  d,  q,  h,  g
    private int[] changeSet = {20, 20, 10, 10, 5, 5}; //  Start with 0 of each coin 
    private static final String[] coinNames = {
        "Pennies",
        "Nickels",
        "Dimes",
        "Quarters",
        "Half Dollars",
        "Dollar Coins"
    };

    //  list of accepted characters
    public static final char[] acceptable_coin_chars = {
        'p', 'n', 'd', 'q', 'h', 'g'
    };

    //  int list of coins
    public static final int[] acceptable_coin_vals = {
        1, 5, 10, 25, 50, 100
    };

    //  constructor
    public coinPayments(balanceBox box, Scanner scanner) {
        this.box = box;
        this.scanner = scanner;
    }


    /**
    ** goes through syring and adds total cash up
    **@return total amount of money added to total
    */
    public int changeValue() {
        int total = 0;

        for (int i = 0; i < changeSet.length; i++) {
            total += changeSet[i] * acceptable_coin_vals[i];
        }

        return total;
    }

    /**
    ** any coin added gets put into machine coin holder for returning when program ends
    **@param type of coin (penny, dime, ect)
    **@return 0 to end
    */
    public int acceptCoin(char coinType) {
        coinType = Character.toLowerCase(coinType);

        for (int i = 0; i < acceptable_coin_chars.length; i++) {
            if (coinType == acceptable_coin_chars[i]) {
                changeSet[i]++;
                return acceptable_coin_vals[i];
            }
        }

        System.out.println("Please enter a valid coin.");
        return 0;
    }

    
    /**
    ** Our UI asking user to input coins until they are done
    **@return total balance of money 
    */
    public int askForPaymentAmount() {
        
        return 0;
    }
   /** 
    public int askForPaymentAmount() {
        
        return acceptCoin(coin);
    }
   
    public int askForPaymentAmount() {
        int total = 0;

        System.out.println(
            "Please enter coins and enter 'exit' or 'e' when finished.\n" +
            "'p' - Penny\n" +
            "'n' - Nickel\n" +
            "'d' - Dime\n" +
            "'q' - Quarter\n" +
            "'h' - Half-dollar\n" +
            "'g' - Golden dollar coin"
        );

        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("exit") || input.equals("e")) {
                break;
            }

            if (input.length() == 1) {
                total += acceptCoin(input.charAt(0));

                System.out.println("Amount inserted: " + total + " cents");
            } else {
                System.out.println("Please enter valid coins.\n" +
                                        "'p' - Penny, 'n' - Nickel, 'd' - Dime, 'q' - Quarter, " +
                                        "'h' - Half-dollar, 'g' - Golden dollar coin are acceptable inputs.");
            }
        }

        return total;
    }
    */
    @Override
    public int takePayment() { // Handle coin card payments
        int inserted = askForPaymentAmount();

        amount += inserted;

        return box.addFunds(inserted);
    }

    public int takePayment(char coin) { // Handle coin card payments
        int inserted = acceptCoin(coin);

        amount += inserted;
        
        return box.addFunds(inserted);
    }

    
    /**
    ** goes through coins currently inserted in machine and dispences to give change
    **@param coins being removed
    **@return sayiong whats been removed
    */
    public String dispenseChange(int cents) {
        int originalCents = cents;
        String result = "";

        for (int i = acceptable_coin_vals.length - 1; i >= 0; i--) { // Start with largest coins first

            int coinsDispensed = 0;

            while (changeSet[i] > 0 && cents >= acceptable_coin_vals[i]) {
                cents -= acceptable_coin_vals[i];
                changeSet[i]--;
                coinsDispensed++;
            }

            if (coinsDispensed > 0) {
                result += coinsDispensed + " " + coinNames[i] + "\n";
            }
        }

        int returned = originalCents - cents;

        box.deductFunds(returned);
        amount -= returned;

        if (cents > 0) {
            result += "Unable to dispense remaining " + cents + " cents.\n";
        }

        return result + "Total returned: " + returned + " cents.";
    }
        

    @Override
    public String returnFunds() { // Return funds to the credit card

        int remaining = Math.min(amount, box.getBalance());

        return dispenseChange(remaining);
    }
}