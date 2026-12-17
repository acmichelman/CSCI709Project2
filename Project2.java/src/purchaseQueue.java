import java.util.ArrayDeque;
import java.util.Deque;

public class purchaseQueue {
    Deque<String> songQueue = new ArrayDeque<>(); //    song queue

    //  Add song to queue
    public void addToQueue(String songAdded) {
        songQueue.add(songAdded + "\n");
    }

    //  Skip to next song in queue
    public void nextSong() {
        System.out.println(songQueue.pollFirst());
    }

    //  Removes song next in line
    public void removeNextSong() {
        System.out.println(songQueue.pollFirst() + "removed");
    }

    //  Prints all elements in queue
    public void printQueue() {
        System.out.println(songQueue);
    }
}
