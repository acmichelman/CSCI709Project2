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
        

        
        
        scanner.close();
    }
}
