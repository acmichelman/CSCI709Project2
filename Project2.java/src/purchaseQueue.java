import java.util.ArrayDeque;
import java.util.Deque;

public class purchaseQueue {
    Deque<String> songQueue = new ArrayDeque<>(); //    song queue

    //  Add song to queue
    public void addToQueue(String songAdded) {
        songQueue.add(songAdded);
    }

    //  Skip to next song in queue
    public void nextSong() {
        System.out.println(songQueue.pollFirst());
    }

    //  Removes song next in line
    public void removeNextSong() {
        System.out.println(songQueue.pollFirst() + "removed");
    }

    //  Gets first song in queue
    public String getFirst() {
        return songQueue.peekFirst();
    }

    //  Checks if queue is empty
    public boolean queueEmpty() {
        return songQueue.isEmpty();
    }

    //  Prints all elements in queue
    public void printQueue() {
        System.out.println(songQueue);
    }
}
