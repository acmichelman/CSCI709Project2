import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;


public class songPlayer {

    private MediaPlayer mediaPlayer;
    private purchaseQueue queue;

    //  Constructor
    public songPlayer(purchaseQueue queue) {
        this.queue = queue;
    }

    public void playSong() {
        if (mediaPlayer != null) {
            mediaPlayer.dispose();
            mediaPlayer = null;
        }

        String songURL = queue.getFirst();

        if (songURL == null) {
            return;
        }

        Media media = new Media(songURL);
        mediaPlayer = new MediaPlayer(media);

        mediaPlayer.setOnEndOfMedia(() -> {queue.nextSong(); playSong();});
 
        mediaPlayer.play();
        
    }

    public void pauseSong() {
        mediaPlayer.pause();
    }

    public void resumeSong() {
        mediaPlayer.play();
    }

    public void stopSong() {
        mediaPlayer.stop();
    }
}