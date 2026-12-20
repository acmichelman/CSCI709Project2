# Project B: Jukebox

**Author:** Alexander Michelman  
**Course:** CSCI 709  
**Version:** 6.0

## Project Description

This project is a Java-based jukebox that allows users to purchase songs, manage a song queue, and play music through a JavaFX graphical user interface. The user can add funds using simulated coin or credit payments, select songs from a list, and control music playback. The program reads its song information from a text file and plays local MP3 files using JavaFX MediaPlayer.

## Features

- Add funds using coins or credit.
- View the current balance and purchase songs.
- Sort the available songs by title or artist.
- Add purchased songs to the song queue.
- Play, pause, resume, stop, and skip songs.
- Automatically play the next song when the current song ends.
- Move eligible songs to the back of the queue at no additional cost.
- Move eligible songs to the next position in the queue for 10 cents.
- Return remaining credit and available coin change when exiting.

## Requirements

- Java Development Kit (JDK 25 recommended for this project).
- JavaFX with the `javafx.controls` and `javafx.media` modules.
- A desktop environment capable of displaying JavaFX windows and playing audio.
- Local MP3 files referenced in `datafile.txt`.

## Project Files

| File | Description |
| --- | --- |
| `songList.java` | Main class. Reads song data, manages the song list, connects payments and playback, and starts the GUI. |
| `graphicInterface.java` | Creates the JavaFX screens, buttons, and user interactions. |
| `payments.java` | Interface defining the methods for accepting payments and returning funds. |
| `coinPayments.java` | Handles coin payments, maintains the available coin inventory, and dispenses change. |
| `creditPayments.java` | Handles credit payments and returns remaining credit. |
| `balanceBox.java` | Stores, adds, deducts, and retrieves available funds. |
| `purchaseQueue.java` | Manages purchased songs in a deque and allows songs to be reordered. |
| `songPlayer.java` | Uses JavaFX MediaPlayer to control playback and automatically advance through the queue. |
| `datafile.txt` | Stores each song's title, artist, price, and local file location. |

## Song Data Format

Each line of `datafile.txt` must contain four comma-separated values in the following order. Do not include a header row.

songTitle,artist,cost,fileLocation


Example: ExampleSong, ExampleArtist, 25, ../musicFolder/example.mp3


The cost must be entered as an integer representing cents. The file location can be an accessible absolute path or a path relative to the working directory.

The current implementation removes spaces from each line before reading it. Use file paths without spaces, and avoid blank lines or commas within individual fields. When packaging the program into a JAR, include `datafile.txt` at the root of the JAR. The MP3 files themselves must remain accessible at the locations listed in the file.

## Compiling and Running

Open PowerShell in the directory containing the Java source files and `datafile.txt`.

### Option 1: Using a Separate JavaFX SDK

Set the JavaFX module path to the SDK's `lib` directory. Replace the example path with the location of your installed SDK.

```powershell
$env:PATH_TO_FX = "C:\path\to\javafx-sdk\lib"
```

Compile the source files and copy the song data into the output directory:

```powershell
New-Item -ItemType Directory -Force out
$sourceFiles = (Get-ChildItem -Filter "*.java" -File).FullName
javac --module-path "$env:PATH_TO_FX" --add-modules javafx.controls,javafx.media -d out $sourceFiles
Copy-Item datafile.txt out
```

Create the executable JAR:

```powershell
jar --create --file testGoal3.jar --main-class songList -C out .
```

Run the JAR:

```powershell
java --module-path "$env:PATH_TO_FX" --add-modules javafx.controls,javafx.media -jar testGoal3.jar
```

### Option 2: Using a JDK with JavaFX Included

If JavaFX is already included in your installed JDK, compile and run without a separate module path:

```powershell
New-Item -ItemType Directory -Force out
$sourceFiles = (Get-ChildItem -Filter "*.java" -File).FullName
javac --add-modules javafx.controls,javafx.media -d out $sourceFiles
Copy-Item datafile.txt out
jar --create --file testGoal3.jar --main-class songList -C out .
java --add-modules javafx.controls,javafx.media -jar testGoal3.jar
```

## How to Use the Jukebox

1. Select **Add Money** from the main menu.
2. Choose coins or credit and add the desired amount. All balances are stored in cents.
3. Select **Buy Song** to view the available songs.
4. Sort by song title or artist if desired, then purchase a song.
5. Select **Play Music** to open the music player, then press **Play** to play the first song in the queue.
6. Use the playback buttons to play, pause, resume, stop, or skip songs.
7. Open **Song Queue** from the music player to reorder eligible songs. Moving a song to play next costs 10 cents, while moving a song to the back is free.
8. Select **Exit** from the main menu to return remaining funds and close the program.


## Documentation

The Java source files include JavaDoc comments describing the classes, methods, parameters, return values, and their responsibilities within the project.

## Additional
Readme created with https://readme.so 
All music is taken from https://pmmusic.pro/#about which contains all Public Domain Re_Recorddings or original pieces