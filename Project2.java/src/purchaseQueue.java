import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class purchaseQueue {

    private Deque<ArrayList<String>> songQueue = new ArrayDeque<>();

    //  Add song to queue
    public void addToQueue(ArrayList<String> songAdded) {
        songQueue.add(new ArrayList<>(songAdded));
    }

    //  Skip to next song in queue
    public void nextSong() {
        System.out.println(songQueue.pollFirst());
    }

    //  Removes song next in line
    public void removeNextSong() {
        System.out.println(songQueue.pollFirst() + " removed");
    }

    //  Gets URI of first song in queue
    public String getFirst() {
        if (songQueue.isEmpty()) {
            return null;
        }

        return songQueue.peekFirst().get(3);
    }

    //  Checks if queue is empty
    public boolean queueEmpty() {
        return songQueue.isEmpty();
    }

    //  Prints all elements in queue
    public void printQueue() {
        System.out.println(songQueue);
    }

    //  Returns all queued songs and their details
    public ArrayList<ArrayList<String>> viewQueue() {
        return new ArrayList<>(songQueue);
    }
}
