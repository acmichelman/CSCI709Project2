import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.util.Deque;
import java.util.ArrayDeque;
import javafx.application.Platform;
import java.util.Comparator;


public class songList {

    private static ArrayList<ArrayList<String>> songList = new ArrayList<>(); //   (Song details) 0 = title, 1 = artist, 2 = cost, 3 = local_file_name
    Deque<String> songQueue = new ArrayDeque<>(); //    song queue

    private static purchaseQueue queue = new purchaseQueue();
    private static Scanner scanner = new Scanner(System.in);
    private static balanceBox coinBox = new balanceBox();
    private static balanceBox creditBox = new balanceBox();
    private static coinPayments paymentCoin = new coinPayments(coinBox, scanner);
    private static creditPayments paymentCredit = new creditPayments(creditBox, scanner);
    private static songPlayer player = new songPlayer(queue);
    //payments paymentCredit = new creditPayments(creditBox, scanner);

    boolean STATE_payedWithCoins = false;
    boolean STATE_payedWithCredit = false;

    //  
    /**
    ** Small method to insert data into our 2d array songList 
    **@param title of song
    **@param song artist
    **@param cost of song
    **@param song location from datafile.txt
    */
    public static void insertData(String title, String artist, String cost, String local_file_name) {
        ArrayList<String> songs = new ArrayList<>();

        //  Convert the file location to URI
        File file = new File(local_file_name);
        URI uri = file.toURI();

        songs.add(title);
        songs.add(artist);
        songs.add(cost); 
        songs.add(uri.toString());

        songList.add(songs);

    }

    /**
    ** converts file name (string) to URI format 
    **@param index in arrayList to get string of file location
    **@return string converted to URI format
    */
    public static URI getURI(int index) {
        String fileLocation = songList.get(index).get(3);

        File file = new File(fileLocation);

        return file.toURI();
    }   

    //  TEST METHOD TO PRINT ALL SONGS/ DETAILS
    public static void printSongs() {
        for (int i = 0; i < songList.size(); i++) {
            System.out.println(songList.get(i));
        }
        System.out.println("\n");
    }

    //  song list getter
    public static ArrayList<ArrayList<String>> getSongs() {
        return songList;
    }

    //  insert coin getter
    public static int insertCoin(char coin) {
        return paymentCoin.takePayment(coin);
    }

    //  insert credit getter
    public static int insertCredit(int amount) {
        return paymentCredit.takePayment(amount);
    }

    //  getter for coin balanceBox
    public static int getCoinBalance() {
        return coinBox.getBalance();
    }

    //  getter for credit balanceBox
    public static int getCreditBalance() {
        return creditBox.getBalance();
    }

    //  getter for both balanceBoxs
    public static int getTotalBalance() {
        return coinBox.getBalance() + creditBox.getBalance();
    }

    //  deduct coin funs helper
    public static int duductCoinBalance(int cost) {
        return coinBox.deductFunds(cost);
    }

    //  deduct coin funs helper
    public static int duductCreditBalance(int cost) {
        return creditBox.deductFunds(cost);
    }

    //  return coins helper
    public static String returnCoins() {
        return paymentCoin.returnFunds();
    }

    // return credit helper
    public static String returnCredit() {
        return paymentCredit.returnFunds();
    }

    //  sort song list by song name
    public static void sortSongsByName() {
        songList.sort(Comparator.comparing(song -> song.get(0)));
    }

    //  sort song list by artist
    public static void sortSongsByArtists() {
        songList.sort(Comparator.comparing(song -> song.get(1)));
    }

    //  add a song to the queue helper
    public static void addSongToQueue(ArrayList<String> song) {
        queue.addToQueue(song);
    }

    //  view songs in queue helper
    public static ArrayList<ArrayList<String>> viewSongQueue() {
        return queue.viewQueue();
    }

    //  check if song is playing helper
    public static boolean isPlaying() {
        return player.isPlaying();
    }

    //  check if song is paused helper
    public static boolean isPaused() {
        return player.isPaused();
    }

    //  play first song in queue helper
    public static void playSong() {
        player.playSong();
    }

    //  pause current song helper
    public static void pauseSong() {
        player.pauseSong();
    }

    //  resume song helper
    public static void resumeSong() {
        player.resumeSong();
    }

    //  skip ssong helper
    public static void skipSong() {
        queue.nextSong();
    }

    //  stop song helper
    public static void stopSong() {
        player.stopSong();
    }

    //  move song to back helper
    public static boolean moveSongToBack(int index) {
        return queue.moveToBack(index);
    }

    //  move song to front helper
    public static boolean moveSongToFront(int index) {
        if (getTotalBalance() < 10) { //    10 cents to move song to front
            return false;
        }

        if (!queue.moveToFront(index)) {
            return false;
        }

        //  deduct funds starting with credit
        int creditUsed = Math.min(creditBox.getBalance(), 10);
        int coinsUsed = 10 - creditUsed;

        creditBox.deductFunds(creditUsed);
        coinBox.deductFunds(coinsUsed);

        return true;
    }

    /**
    ** Our UI menu allowing user to buy songs, add money (coins, credit), get song list, view song queue (can view queue or skip to next song), play songs, (play, pause, resume, stop, or skip songs), or exit menu
    */
    public static void menu() {
        Scanner scanner = new Scanner(System.in);

        //balanceBox coinBox = new balanceBox();
        //balanceBox creditBox = new balanceBox();



        //purchaseQueue queue = new purchaseQueue();

        //songPlayer player = new songPlayer(queue);

        while(true) {
            System.out.println("Would you like to buy a song (song or s), add money (add or a), get song list (list or l), view song queue (queue or q), play songs (play or p) or exit (exit or e): ");
            String menuChoice = scanner.nextLine().trim().toLowerCase();

            if(menuChoice.equals("song")  || menuChoice.equals("s")) { //  SONG PICKER OPTION
                System.out.println("Whats the name of the song you would like to buy: ");
                String songChoice = scanner.nextLine().trim();
                
                for(int row = 0; row < songList.size(); row++) {
                    //  Checks if song name entered by user is in songList (case sensitive)
                    if(songList.get(row).get(0).equals(songChoice)) {
                        int songCost = Integer.valueOf(songList.get(row).get(2));

                        if(songCost < coinBox.getBalance() + creditBox.getBalance()) { //   song cost < your total balance
                            if(coinBox.getBalance() < songCost && creditBox.getBalance() >= songCost) { //  Theres enough credit funds
                                System.out.println("You paid " + songCost + " for " + songChoice + " by " + songList.get(row).get(1));
                                creditBox.deductFunds(songCost);


                            } else if(coinBox.getBalance() >= songCost && creditBox.getBalance() < songCost) { //   Theres enough coin funds
                                System.out.println("You paid " + songCost + " for " + songChoice + " by " + songList.get(row).get(1));
                                coinBox.deductFunds(songCost);

                            } else { // Must deduct from coins and credit. Starting with credit
                                System.out.println("You paid " + songCost + " for " + songChoice + " by " + songList.get(row).get(1));
                                songCost = songCost - creditBox.getBalance();
                                creditBox.deductFunds(creditBox.getBalance());
                                coinBox.deductFunds(songCost);
                            }
                            queue.addToQueue(songList.get(row)); //  Adds song to our queue
                            
                        } else {
                            System.out.println("Not enough funds.");
                        }
                        
                    } 
                    
                }

            } else if(menuChoice.equals("add")  || menuChoice.equals("a")) { // MONEY ADDER OPTION

                while(true) {
                    System.out.println("Would you like to use Coins or Credit?");
                    String paymentChoice = scanner.nextLine().trim().toLowerCase();
                    

                    if(paymentChoice.equals("coins")) { //  COINS
                        paymentCoin.takePayment();
                        break;

                    } else if (paymentChoice.equals("credit")) { // CREDIT
                        paymentCredit.takePayment();
                        break;

                    } else { // EDGE CASE
                        System.out.println("Please enter a valid choice: Either Coins or Credit");
                    }
                    break;
                }

            } else if (menuChoice.equals("list") || menuChoice.equals("l")) {
                printSongs();


                // view queue of songs
            } else if (menuChoice.equals("queue") || menuChoice.equals("q")) {
                System.out.println("Do you wish to view queue (view) or skip to the sext song (next)");
                while(true) {
                    String queueChoice = scanner.nextLine().trim().toLowerCase();
                    if(queueChoice.equals("view")){
                        queue.printQueue();
                        break;
                    } else if (queueChoice.equals("next")) {
                        queue.nextSong();
                        break;
                    } else {
                        System.out.println("Invalid responce. Please enter View or Next");
                    }
                    
                }

                //  Play songs audiobally 
            } else if (menuChoice.equals("play") || menuChoice.equals("p")) {
                System.out.println("Would you like to 'play', 'pause', 'resume', 'stop', or 'skip'");
                while(true) {
                    String playBackChoice = scanner.nextLine().trim().toLowerCase();
                    if(playBackChoice.equals("play")) {
                        player.playSong();
                        break;
                    } else if(playBackChoice.equals("pause")) {

                        break;
                    } else if(playBackChoice.equals("resume")) {

                        break;
                    } else if(playBackChoice.equals("stop")) {

                        break;
                    } else if(playBackChoice.equals("stop")) {

                        break;
                    } else if(playBackChoice.equals("skip")) {

                        break;
                    } else {
                        System.out.println("Invalid responce please enter 'play', 'pause', 'resume', 'stop', or 'skip'");
                    }
                }


            } else if(menuChoice.equals("exit") || menuChoice.equals("e")) { // QUIT PROGRAM OPTION
                //  Return remaining coins and credit not used
                if (creditBox.getBalance() > 0) {
                    System.out.println(paymentCredit.returnFunds());
                }

                if (coinBox.getBalance() > 0) {
                    System.out.println(paymentCoin.returnFunds());
                }

                System.out.println("Thank you. Come again!");
                player.stopSong();
                Platform.exit();
                break;

            } else {    //  EDGE CASE
                System.out.println("Please enter a valid choice: Either Song, Add, list, Queue, Play or Exit");
            }

            //  This will get remaining coins, credit amounts
            System.out.println("\n");
            System.out.println("Coin balance: " + coinBox.getBalance());
            System.out.println("Credit balance: " + creditBox.getBalance());
            System.out.println("Total balance: " + (coinBox.getBalance() + creditBox.getBalance()));
        }
    }

    
    public static void main(String[] args) throws Exception {
        //Platform.startup(() -> {}); //  initalizing javaFX
        Scanner scanner = new Scanner(System.in);

        System.out.println("Working directory: " + System.getProperty("user.dir"));
        InputStream input = songList.class.getResourceAsStream("/datafile.txt");


        if (input == null) {
            System.out.println("ERROR: datafile.txt not found inside JAR.");
            scanner.close();
            return;
        }

        //  gets contents from dataFile.txt
        try (Scanner myReader = new Scanner(input)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                data = data.replace(" ", "");
                String[] insertingData = data.split(",");

                String songTitle = insertingData[0];
                String artist = insertingData[1];
                String cost = insertingData[2];
                String fileLocation = insertingData[3];

                insertData(songTitle, artist, cost, fileLocation);
            }
        }

        printSongs();
        Platform.startup(() -> {graphicInterface.startScreen();});
        menu();

        
        
        scanner.close();
    }
}
