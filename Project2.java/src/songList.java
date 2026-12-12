import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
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
        System.out.println("Please enter song Title, Artist, Cost, and file location");
        
        String input = scanner.nextLine();
        input = input.replace(" ", "");
        String[] data = input.split(",");

        String songTitle = data[0];
        String artist = data[1];
        String cost = data[2];
        String fileLocation = data[3];

        insertData(songTitle, artist, cost, fileLocation);

        printSongs();

        scanner.close();

        
    }
}
