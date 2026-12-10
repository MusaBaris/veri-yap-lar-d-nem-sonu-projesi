package doublelinkedlist;

//SON HAL SONG(TEST)
public class Song {

    private String songName;
    private String artist;
    private int duration;

    // Constructor
    public Song(String songName, String artist, int duration) {
        this.songName = songName;
        this.artist = artist;
        this.duration = duration;
    }

    // Getter metotları
    public String getSongName() {
        return songName;
    }

    public String getArtist() {
        return artist;
    }

    public int getDuration() {
        return duration;
    }

    // Şarkı bilgilerini ekrana yazdırma
    @Override
    public String toString() {
        return songName + " - " + artist + " (" + duration + " saniye)";
    }
}
