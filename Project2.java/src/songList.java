import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.util.Deque;
import java.util.ArrayDeque;
import javafx.application.Platform;
import java.util.Comparator;
import java.io.PrintStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;

/**
 * Project B: Jukebox
 * songList is our Main
 * acts as our interface between most files, translating dataText into proper URL, and run from main
 * @author Alexander Michelman
 * @version 6.0
 */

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

    boolean STATE_payedWithCoins = false;
    boolean STATE_payedWithCredit = false;
 
    /**
     * Small method to insert data into our 2d array songList
     * @param title title of song
     * @param artist song artist
     * @param cost cost of song
     * @param local_file_name song location from datafile.txt
     */
    public static void insertData(String title, String artist,String cost, String local_file_name) {

        ArrayList<String> songs = new ArrayList<>();

        URL songURL = songList.class.getResource("/" + local_file_name);

        if (songURL == null) {
            System.err.println("Song not found: " + local_file_name);
            return;
        }

        songs.add(title);
        songs.add(artist);
        songs.add(cost);
        songs.add(songURL.toExternalForm());

        songList.add(songs);
    }

    /**
     * Converts file name (string) to URI format
     * @param index index in arrayList to get string of file location
     * @return file location converted to URI format
     */
    public static URI getURI(int index) {
        String fileLocation = songList.get(index).get(3);

        File file = new File(fileLocation);

        return file.toURI();
    }   

    /**
     * Test method to print all songs and their details
     */
    public static void printSongs() {
        for (int i = 0; i < songList.size(); i++) {
            System.out.println(songList.get(i));
        }
        System.out.println("\n");
    }

    /**
     * Song list getter
     * @return ArrayList containing all songs and their details
     */
    public static ArrayList<ArrayList<String>> getSongs() {
        return songList;
    }

    /**
     * Inserts a coin into the coin payment system
     * @param coin character representing the inserted coin
     * @return value returned by the coin payment system
     */
    public static int insertCoin(char coin) {
        return paymentCoin.takePayment(coin);
    }

    /**
     * Adds credit to the credit payment system
     * @param amount amount of credit being inserted in cents
     * @return value returned by the credit payment system
     */
    public static int insertCredit(int amount) {
        return paymentCredit.takePayment(amount);
    }

    /**
     * Getter for coin balanceBox
     * @return current coin balance in cents
     */
    public static int getCoinBalance() {
        return coinBox.getBalance();
    }

    /**
     * Getter for credit balanceBox
     * @return current credit balance in cents
     */
    public static int getCreditBalance() {
        return creditBox.getBalance();
    }

    /**
     * Getter for both balanceBoxes
     * @return combined coin and credit balance in cents
     */
    public static int getTotalBalance() {
        return coinBox.getBalance() + creditBox.getBalance();
    }

    /**
     * Helper method to deduct funds from the coin balance
     * @param cost amount to deduct in cents
     * @return value returned by the deductFunds method
     */
    public static int duductCoinBalance(int cost) {
        return coinBox.deductFunds(cost);
    }

    /**
     * Helper method to deduct funds from the credit balance
     * @param cost amount to deduct in cents
     * @return value returned by the deductFunds method
     */
    public static int duductCreditBalance(int cost) {
        return creditBox.deductFunds(cost);
    }

    /**
     * Helper method to return remaining coins to the user
     * @return String describing the coins returned
     */
    public static String returnCoins() {
        return paymentCoin.returnFunds();
    }

    /**
     * Helper method to return remaining credit to the user
     * @return String describing the credit returned
     */
    public static String returnCredit() {
        return paymentCredit.returnFunds();
    }

    /**
     * Sorts the song list alphabetically by song name
     */
    public static void sortSongsByName() {
        songList.sort(Comparator.comparing(song -> song.get(0)));
    }

    /**
     * Sorts the song list alphabetically by artist
     */
    public static void sortSongsByArtists() {
        songList.sort(Comparator.comparing(song -> song.get(1)));
    }

    /**
     * Helper method to add a song to the queue
     * @param song ArrayList containing the song's details
     */
    public static void addSongToQueue(ArrayList<String> song) {
        queue.addToQueue(song);
    }

    /**
     * Helper method to view all songs in the queue
     * @return ArrayList containing the queued songs and their details
     */
    public static ArrayList<ArrayList<String>> viewSongQueue() {
        return queue.viewQueue();
    }

    /**
     * Helper method to check if a song is currently playing
     * @return true if a song is playing, otherwise false
     */
    public static boolean isPlaying() {
        return player.isPlaying();
    }

    /**
     * Helper method to check if a song is currently paused
     * @return true if a song is paused, otherwise false
     */
    public static boolean isPaused() {
        return player.isPaused();
    }

    /**
     * Helper method to play the first song in the queue
     */
    public static void playSong() {
        player.playSong();
    }

    /**
     * Helper method to pause the current song
     */
    public static void pauseSong() {
        player.pauseSong();
    }

    /**
     * Helper method to resume the current song
     */
    public static void resumeSong() {
        player.resumeSong();
    }

    /**
     * Helper method to remove the first ssong from the queue
     */
    public static void skipSong() {
        queue.nextSong();
    }

    /**
     * Helper method to stop the current song
     */
    public static void stopSong() {
        player.stopSong();
    }

    /**
     * Helper method to move a song to the back of the queue
     * @param index index of the song in the queue
     * @return true if the song was successfully moved, otherwise false
     */
    public static boolean moveSongToBack(int index) {
        return queue.moveToBack(index);
    }

    /**
     * Helper method to move a song to the front of the queue
     * Requires a payment of 10 cents, starting with credit funds.
     * @param index index of the song in the queue
     * @return true if the song was successfully moved, otherwise false
     */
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
     * Redirects console output to a log file.
     */
    public static void initializeLogging() {
        try {
            PrintStream log = new PrintStream(
                new FileOutputStream("log.txt", true), true
            );

            System.setOut(log);
            System.setErr(log);

        } catch (IOException e) {
            System.err.println("Unable to create log file.");
        }
    }

    

    /**
     * Main method of the jukebox program
     * Reads song data from datafile.txt, inserts the songs into
     * songList, and starts the JavaFX graphical interface.
     * @param args command line arguments
     * @throws Exception if an exception occurs during program execution
     */
    public static void main(String[] args) throws Exception {
        initializeLogging(); // puts any text from terminal in a txt folder
        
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
        
        scanner.close();
    }
}
