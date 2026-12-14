import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.InputStream;
import java.net.URI;


public class songList {

    private static ArrayList<ArrayList<String>> songList = new ArrayList<>(); //   0 = title, 1 = artist, 2 = cost, 3 = local_file_name

    //  Small method to insert data into our 2d array songList 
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

    //  converts file name (string) to URI format 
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
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Working directory: " + System.getProperty("user.dir"));
        InputStream input = songList.class.getResourceAsStream("/datafile.txt");

        

        if (input == null) {
            System.out.println("ERROR: datafile.txt not found inside JAR.");
            return;
        }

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

        //  UI for picking payment
        System.out.println("What the name of the song you wih to buy: ");
        String songChoice = scanner.nextLine();
        for (int i = 0; i < songList.size(); i++) {
            if (songList.get(i).get(0).equalsIgnoreCase(songChoice)) {
                System.out.println("Would you like to use Coins or Credit?");
                String paymentChoice = scanner.nextLine();
                paymentChoice = paymentChoice.toLowerCase();

                if(paymentChoice.equals("coins")) {
                    System.out.println("CALL COINPAYMENTS");
                } else if (paymentChoice.equals("credit")) {
                    System.out.println("CALL CREDITPAYMENTS");
                } else {
                    System.out.println("Please enter a valid choice: Either Coins or Credit");
                }
                break;
            }
        }

    }
}
