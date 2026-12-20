import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Project B: Jukebox
 * Handles music playback using JavaFX MediaPlayer. Plays songs from the purchase queue and manages playback controls
 * @author Alexander Michelman
 */

public class songPlayer {

    private MediaPlayer mediaPlayer;
    private purchaseQueue queue;

    //  Constructor
    public songPlayer(purchaseQueue queue) {
        this.queue = queue;
    }

    /**
     * initalizes javaFX and plays first song in queue
     */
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

        mediaPlayer.setOnEndOfMedia(() -> {queue.nextSong(); playSong();});//   when song ends play next song in queue
 
        mediaPlayer.play();
    }

    /**
     * pause song
     */
    public void pauseSong() {
        mediaPlayer.pause();
    }

    /**
     * resume song
     */
    public void resumeSong() {
        mediaPlayer.play();
    }

    /**
     * stop song
     */
    public void stopSong() {
        mediaPlayer.stop();
    }

    /**
     * check if song is playing
     * @return true or false if song is playing
     */
    public boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING;
    }

    /**
     * check if song is paused
     * @return true or false if song is paused
     */
    public boolean isPaused() {
        return mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PAUSED;
    }
}