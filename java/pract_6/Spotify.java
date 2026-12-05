import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public abstract class Spotify {
    static void main(String[] args) {
        Song song1 = new Song("Devil's advocate", List.of("The Neighbourhood"));
        Song song2 = new Song("BoRdErSz", List.of("ZAYN"));
        Song song3 = new Song("Futile Devices", List.of("Sufjan Stevens"));

        Playlist myPlaylist = new Playlist("Любимые");

        myPlaylist.performAction(Action.ADD, song1);
        myPlaylist.performAction(Action.ADD, song2);
        myPlaylist.performAction(Action.ADD, song3);
        myPlaylist.performAction(Action.PLAY, null);
        myPlaylist.performAction(Action.PAUSE, null);

        myPlaylist.getAllPlaylist();

        myPlaylist.sort();
        myPlaylist.getAllPlaylist();
    }
}

record Song(String name, List<String> authors) implements Comparable<Song> {
    public Song(String name, List<String> authors) {
        this.name = name;
        this.authors = new ArrayList<>(authors);
    }

    @Override
    public int compareTo(Song other) {
        // Сортировка по названию песни (лексикографически)
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name + " - " + String.join(", ", authors);
    }
}

class Playlist{
    protected String name;
    protected List<Song> songs;
    private boolean isPlaying;

    private Action lastAction;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
        this.isPlaying = false;
    }

    public void sort() {
        Collections.sort(songs);
    }

    public void performAction(Action action, Song song) {
        this.lastAction = action;
        switch (action) {
            case ADD:
                songs.add(song);
                System.out.println(action.getStatus() + ": " + song.name());
                break;

            case REMOVE:
                songs.remove(song);
                System.out.println(action.getStatus() + ": " + song.name());
                break;

            case PLAY:
                isPlaying = true;
                System.out.println(action.getStatus());
                break;

            case PAUSE:
                isPlaying = false;
                System.out.println(action.getStatus());
                break;

            default:
                System.out.println("Неизвестное действие");
        }
    }

    public void getAllPlaylist() {
        System.out.println("---- " + name + " ----");
        for (Song song: songs) {
            System.out.println(song.name() + " - " + song.authors());
        }
        System.out.println("------------------");
    }

    public Action getLastAction() {
        return lastAction;
    }

    public void addSong(Song song){
        songs.add(song);
    }

    public void removeSong(Song song){
        if (songs.contains(song)){
            songs.remove(song);
        } else {
            System.out.println("Данной песни нет в плэйлисте");
        };
    }
}

enum Action {
    ADD("Песня добавлена", "➕"),
    REMOVE("Песня удалена", "➖"),
    PLAY("Воспроизведение продолжается", "▶️"),
    PAUSE("Воспроизведение остановлено", "⏸️");

    private final String status;
    private final String icon;

    Action(String status, String icon){
        this.status = status;
        this.icon = icon;
    }

    public String getStatus() {
        return status;
    }

    public String getIcon() {
        return icon;
    }
}
