import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import java.util.ArrayList;

import javafx.util.Duration;

/**
 * Project B: Jukebox
 * Handles the graphical user interface for the jukebox using JavaFX.
 * Displays the main menu, payment screens, song list, song queue,
 * and music player controls.
 * @author Alexander Michelman
 */

public class graphicInterface {

    
    /**
     * Initializes the GUI, creates the main stage, and displays the main menu
     */
    public static void startScreen() {
        
        Stage stage = new Stage();

        stage.setTitle("Jukebox");

        mainScreen(stage);

        stage.show();
    }

    /**
     * Displays main menu giving options to traverse to, Song buyer, Money adder, Song queuer, music player and exit
     * @param stage current stage of the jukebox
     */
    public static void mainScreen(Stage stage) {
        Label title = new Label("Jukebox");
        Label balance = new Label("Current Money: " + songList.getTotalBalance());

        Button buySong = new Button("Buy Song");
        Button addMoney = new Button("Add Money");
        Button songQueue = new Button("Song Queue");
        Button playMusic = new Button("Play Music");
        Button exit = new Button("Exit");

        // add button functionallity here
        buySong.setOnAction(e -> buySongScreen(stage)); //          Buy song functionallity
        addMoney.setOnAction(e -> addMoneyScreen(stage)); //        add money functionallity
        songQueue.setOnAction(e -> viewSongQueue(stage)); //        view song queue functionallity
        playMusic.setOnAction(e -> musicPlayerScreen(stage)); //    play music functionallity
        exit.setOnAction(e -> endScreen(stage));

        //  END button functionallity

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll( // Display song buttons
            title, balance, buySong, addMoney, songQueue, playMusic, exit
        );

        //  Start scene (creat window)
        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * Returns the remaining credit and coins to the user and display the closing screen for five seconds before exiting the program
     * @param stage current stage of the jukebox
     */
    public static void endScreen(Stage stage) {
        Label thankYouLabel = new Label("Thank you. Come again!");
        Label creditReturnedLabel = new Label(songList.returnCredit());
        Label coinsReturnedLabel = new Label("Coins returned:\n" + songList.returnCoins());
        Label closingLabel = new Label("Closing in 5 seconds...");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(10));

        layout.getChildren().addAll(
            thankYouLabel,
            creditReturnedLabel,
            coinsReturnedLabel,
            closingLabel
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);

        //  5 sec delay before close 
        PauseTransition pause = new PauseTransition(Duration.seconds(5));

        pause.setOnFinished(e -> {
            Platform.exit();
        });

        pause.play();
    }


    /**
     * Creates the list of songs with their details and Buy buttons. Can be called again to refresh the list after sorting. purchas a song deducts funds starting with credit and adds the song to the queue
     * @param balanceLable label displaying the current balance
     * @param boughtSongLabel label displaying the result of a purchase
     * @return VBox containing the list of songs and Buy buttons
     */
    public static VBox displaySongs(Label balanceLable, Label boughtSongLabel) {
        //  Dynamic placing of songs -------------------------
        //  Container for all songs
        VBox songContainer = new VBox(10);
        songContainer.setPadding(new Insets(10));

        for(ArrayList<String> song : songList.getSongs()) { //  need getter
            Label songName = new Label(song.get(0));
            Label artistName = new Label(song.get(1));
            Label cost = new Label(song.get(2) + " cents");
            

            Button buyButton = new Button("Buy");

            //  Column width
            songName.setPrefWidth(110);
            artistName.setPrefWidth(140);
            cost.setPrefWidth(65);

            //  Buy button functionality*+*+*+*+*+*+*+*+*
            buyButton.setOnAction(e -> {
                
                int songCost = Integer.parseInt(song.get(2));
                if (songCost <= songList.getTotalBalance()) {

                    int creditPayment = Math.min(songCost, songList.getCreditBalance());

                    int coinPayment = songCost - creditPayment;

                    songList.duductCreditBalance(creditPayment);
                    songList.duductCoinBalance(coinPayment);

                    songList.addSongToQueue(song);

                    boughtSongLabel.setText("You purchased " + song.get(0) + " for " + song.get(2) + " cents");

                } else {
                    boughtSongLabel.setText("Not enough money");
                }

                //  update the displayed balance
                balanceLable.setText("Balance: " + songList.getTotalBalance() + " cents");

            });
            HBox songRow = new HBox(10);
            songRow.setAlignment(Pos.CENTER_LEFT);

            songRow.getChildren().addAll(
                songName, artistName, cost, buyButton
            );

            songContainer.getChildren().add(songRow);
        }

        //  Allow scrolling through songs
        return songContainer;

        //  END Dynamic placing of songs -------------------------
    }

    /**
     * Displays the available songs, current balance, and options to purchase songs or sort them by song name or artist
     * @param stage current stage of the jukebox
     */
    public static void buySongScreen(Stage stage) {
        Label whichSongToBuyLabel = new Label("Which song would you like to buy");
        Label balanceLable = new Label("Balance: " + songList.getTotalBalance() + " cents");
        Label boughtSongLabel = new Label();

        Button sortByArtistButton = new Button("Sort By Artist");
        Button sortBySongButton = new Button("Sort By Song");
        Button backButton = new Button("Back");

        //  display songs inside ScrollPane
        ScrollPane scrollPane = new ScrollPane(
            displaySongs(balanceLable, boughtSongLabel)
        );
        scrollPane.setFitToWidth(true);

        backButton.setOnAction(e -> mainScreen(stage));

        //  sort by artit button
        sortByArtistButton.setOnAction(e -> {
            songList.sortSongsByArtists(); 
            scrollPane.setContent(displaySongs(balanceLable, boughtSongLabel));
        });

        //sort by song button
        sortBySongButton.setOnAction(e -> {
            songList.sortSongsByName(); 
            scrollPane.setContent(displaySongs(balanceLable, boughtSongLabel));
        });

        //  sort song name, artist buttons
        HBox sortButtons = new HBox(15);
        sortButtons.setAlignment(Pos.CENTER);
        sortButtons.getChildren().addAll(
            sortByArtistButton, sortBySongButton
        );

        //  set vertical dimensions
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(10));

        layout.getChildren().addAll(
            whichSongToBuyLabel, balanceLable, sortButtons, scrollPane, boughtSongLabel, backButton
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * Displays the coin payment screen/ allow the user to insert coins and view there updated coin balance
     * @param stage current stage of the jukebox
     */
    public static void addCoins(Stage stage) {
        Label title = new Label("Please enter coins");
        Label balance = new Label("Amount inserted: " + songList.getCoinBalance() + " cents");

        Button pennyButton = new Button("Penny");
        Button nickelButton = new Button("Nickel");
        Button dimeButton = new Button("Dime");
        Button quarterButton = new Button("Quarter");
        Button halfDollarButton = new Button("Half-Dollar Coin");
        Button goldDollarCoiButton = new Button("Gold-Dollar Coin");
        Button backButton = new Button("Back");

        pennyButton.setOnAction(e -> {
            songList.insertCoin('p'); 
            balance.setText("Amount inserted: " + songList.getCoinBalance() + " cents");
        });
        nickelButton.setOnAction(e -> {
            songList.insertCoin('n'); 
            balance.setText("Amount inserted: " + songList.getCoinBalance() + " cents");
        });
        dimeButton.setOnAction(e -> {
            songList.insertCoin('d'); 
            balance.setText("Amount inserted: " + songList.getCoinBalance() + " cents");
        });
        quarterButton.setOnAction(e -> {
            songList.insertCoin('q'); 
            balance.setText("Amount inserted: " + songList.getCoinBalance() + " cents");
        });
        halfDollarButton.setOnAction(e -> {
            songList.insertCoin('h'); 
            balance.setText("Amount inserted: " + songList.getCoinBalance() + " cents");
        });
        goldDollarCoiButton.setOnAction(e -> {
            songList.insertCoin('g'); 
            balance.setText("Amount inserted: " + songList.getCoinBalance() + " cents");
        });
        backButton.setOnAction(e -> mainScreen(stage));

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
            title, balance, pennyButton, nickelButton, dimeButton, quarterButton, halfDollarButton, goldDollarCoiButton, backButton
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * Displays the credit payment screen and allows the user to enter an amount in cents and view their updated credit balance after
     * @param stage current stage of the jukebox
     */
    public static void addCredit(Stage stage) {
        Label title = new Label("How much money would you like to enter Via credit");
        Label balance = new Label("Current amount: " + songList.getCreditBalance() + " cents");

        TextField numberField = new TextField();
        numberField.setPromptText("Enter an amount");

        Button enterButton = new Button("Enter");
        Button backButton = new Button("Back");

        //  Reject any change that isnt a digits (0-9)
        numberField.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*")) {
                return change;
            }
            return null; // reject the input
        }));

        enterButton.setOnAction(e -> {
            if (!numberField.getText().isEmpty()) {
                int amount = Integer.parseInt(numberField.getText());

                songList.insertCredit(amount);

                System.out.println(songList.getCreditBalance());

                balance.setText("Current amount: " 
                    + songList.getCreditBalance() + " cents");

                numberField.clear();
            }

        });

        backButton.setOnAction(e -> mainScreen(stage));

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
            title, balance, numberField, enterButton, backButton
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * displays the payment method selection screen allowing the user to choose between adding coins or credit 
     * @param stage current stage of the jukebox
     */
    public static void addMoneyScreen(Stage stage) {
        Label title = new Label("Select Payment Method");

        //  buttons
        Button coins = new Button("Add Coins");
        Button credit = new Button("Add Credit");
        Button back = new Button("Back");

        //  functionallity coins
        coins.setOnAction(e -> {
            System.out.println("Adding coins");
            addCoins(stage);
        });

        //  functionallity credit
        credit.setOnAction(e -> {
            System.out.println("Adding credit");
            addCredit(stage);
        });

        //  back to main menu
        back.setOnAction(e -> mainScreen(stage));

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        //  add displays
        layout.getChildren().addAll(
            title, coins, credit, back
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * Displays the song names and artists of all songs in the queue. Displays "Your song queue is empty" if the queue is empty
     * @param stage current stage of the jukebox
     */
    public static void viewSongQueue(Stage stage) {
        Label songQueuLabel = new Label("");
        ArrayList<ArrayList<String>> songs = songList.viewSongQueue();

        Button backButton = new Button("Back");

        VBox songContainer = new VBox(10);

        if(songs.isEmpty() ){ //    if queue is empty tell user it is
            songQueuLabel = new Label("Your song queue is empty");

        } else { // if queue not empty print out each song in queue (song name/ artist name)
            for(ArrayList<String> song : songs) {
                Label songName = new Label(song.get(0));
                Label artistName = new Label(song.get(1));
                
                songName.setPrefWidth(110);
                artistName.setPrefWidth(140);

                HBox songRow = new HBox(10);
                songRow.setAlignment(Pos.CENTER);

                songRow.getChildren().addAll(
                    songName, artistName
                );

                songContainer.getChildren().add(songRow);
            } 
            
        }

        backButton.setOnAction(e -> mainScreen(stage));
        
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        //  add displays
        layout.getChildren().addAll(
            songQueuLabel, songContainer, backButton
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * Refreshes the song name and artist labels using the first song in the queue. Displays a message and clears the artist label if skipping to end or stopping
     * @param songName label displaying the current song name
     * @param artistName label displaying the current artist name
     */
    public static void refreshCurrentSong(Label songName, Label artistName) {
        ArrayList<ArrayList<String>> songs = songList.viewSongQueue();

        if (songs.isEmpty()) {
            songName.setText("No songs in queue");
            artistName.setText("");
        } else {
            songName.setText(songs.get(0).get(0));
            artistName.setText("By " + songs.get(0).get(1));
        }
    }

    /**
     * Displays the music player screen with the current song and artist. Allows the user to play, pause, resume, stop, or skip songs
     * and navigate to the song queue.
     * @param stage current stage of the jukebox
     */
    public static void musicPlayerScreen(Stage stage) {
        ArrayList<ArrayList<String>> songs = songList.viewSongQueue();

        Label currentSongNameLabel = new Label();
        Label currentArtistNameLabel = new Label();

        Button stopButton = new Button("Stop");
        Button pausePlayButton = new Button(songList.isPlaying() ? "Pause" : "Play"); //    check if song playing to set play/ pause
        Button skipButton = new Button("Skip");
        Button songQueueButton = new Button("Song Queue");
        Button backButton = new Button("Back");

        backButton.setOnAction(e -> mainScreen(stage));
        songQueueButton.setOnAction(e -> currentJukeboxQueue(stage));

        refreshCurrentSong(currentSongNameLabel, currentArtistNameLabel);// refresh is song is playing or not

        //  Checking if any songs in queue
        if(songList.viewSongQueue().isEmpty()) {
            currentSongNameLabel.setText("No songs in queue");
        } else {    //  if in queue display names
            currentSongNameLabel.setText(songs.get(0).get(0)); //           first song in queue getting song name
            currentArtistNameLabel.setText("By " + songs.get(0).get(1)); // getting artist name
        }

        //  Stop song
        stopButton.setOnAction(e -> {
            songList.stopSong();
            //  Checking if any songs in queue
            pausePlayButton.setText("Play");
            refreshCurrentSong(currentSongNameLabel, currentArtistNameLabel);
        });

        //  Plays or pauses song button
        pausePlayButton.setOnAction(e -> { //   need to check if song is playing to properly display (play, pause)
            if (songList.isPlaying()) {
                songList.pauseSong();
                pausePlayButton.setText("Play");

            } else if (songList.isPaused()) {
                songList.resumeSong();
                pausePlayButton.setText("Pause");

            } else if (!songList.viewSongQueue().isEmpty()) {
                songList.playSong();
                pausePlayButton.setText("Pause");
            }
        });

        //  skip button
        skipButton.setOnAction(e -> {
            songList.skipSong();
            songList.playSong();
            //  Checking if any songs in queue

            refreshCurrentSong(currentSongNameLabel, currentArtistNameLabel);

            if(songList.viewSongQueue().isEmpty()) {
                pausePlayButton.setText("Play");
            } else {    //  if in queue display names
                pausePlayButton.setText("Pause");
            }
        });

        //  SONG/ ARTIST NAME
        HBox currentNameAndArtist = new HBox(10);
        currentNameAndArtist.setAlignment(Pos.CENTER);

        currentNameAndArtist.getChildren().addAll( //   Song name and Artist Name grouped together
            currentSongNameLabel, currentArtistNameLabel
        );
        //  END SONG/ ARTIST NAME

        //  STOP, PLAY, PAUSE, SKIP
        HBox stopPlayPauseNext = new HBox(10);
        stopPlayPauseNext.setAlignment(Pos.CENTER);

        stopPlayPauseNext.getChildren().addAll( //  stop, play, skip buttons grouped together
            stopButton, pausePlayButton, skipButton
        );
        //  END STOP, PLAY, PAUSE, SKIP

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        //  displays each item on screen
        layout.getChildren().addAll(
            currentSongNameLabel, currentArtistNameLabel, stopPlayPauseNext, songQueueButton, backButton
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }

    /**
     * Displays the current song queue and allows the user to move songs to the back of the queue or forward for 10 cents (only moving to front is 10 cents). hides the move buttons for the currently playing or paused song
     * @param stage current stage of the jukebox
     */
    public static void currentJukeboxQueue(Stage stage) {
        ArrayList<ArrayList<String>> songs = songList.viewSongQueue();

        Label songsInQueue = new Label("Songs in Queue");
        Label enqueueSongToFrontLabel = new Label("You can move a song to the front for 10 cents");
        Label songQueuLabel = new Label("");
        Label haveBeenChargedForSkippingLabel = new Label("");

        Button backButton = new Button("Back");

        VBox songContainer = new VBox(10);

        if(songs.isEmpty() ){ //    if queue is empty tell user it is
            songQueuLabel.setText("Your song queue is empty");

        } else { // if queue not empty print out each song in queue (song name/ artist name)
            for (int i = 0; i < songs.size(); i++) {
                final int index = i;
                ArrayList<String> song = songs.get(i);
                Label songName = new Label(song.get(0));
                Label artistName = new Label(song.get(1));

                Button moveSongToBackButton = new Button("Send back");
                Button moveSongToFrontButton = new Button("Play next");
                
                songName.setPrefWidth(110);
                artistName.setPrefWidth(140);

                moveSongToBackButton.setOnAction(e -> {
                    if (songList.moveSongToBack(index)) {
                        currentJukeboxQueue(stage);
                    }
                });

                moveSongToFrontButton.setOnAction(e -> {
                    if (songList.getTotalBalance() < 10) {
                        haveBeenChargedForSkippingLabel.setText("Not enough money");

                    } else if (songList.moveSongToFront(index)) {
                        currentJukeboxQueue(stage);
                    }
                });

                HBox songRow = new HBox(10);
                songRow.setAlignment(Pos.CENTER);

                songRow.getChildren().addAll(songName, artistName);
                //  hide buttons for currently playing/ paused song
                if (index == 0 && (songList.isPlaying() || songList.isPaused())) {
                    Label playingLabel = new Label("Current Song");
                    songRow.getChildren().add(playingLabel);

                } else {
                    songRow.getChildren().addAll(
                        moveSongToBackButton, moveSongToFrontButton
                    );
                }

                songContainer.getChildren().add(songRow);
            } 
            
        }

        backButton.setOnAction(e -> musicPlayerScreen(stage));

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        //  displays each item on screen
        layout.getChildren().addAll(
            songsInQueue, songQueuLabel, enqueueSongToFrontLabel, songContainer, haveBeenChargedForSkippingLabel, backButton
        );

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
    }
}
