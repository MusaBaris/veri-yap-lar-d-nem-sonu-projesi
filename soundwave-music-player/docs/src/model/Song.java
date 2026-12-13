package model;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class Song {

    private static final AtomicInteger ID_SEQ = new AtomicInteger(1000);

    private final String id;
    private final String title;
    private final String artist;
    private final int durationSeconds;

    public Song(String title, String artist) {
        this(String.valueOf(ID_SEQ.incrementAndGet()), title, artist, 180);
    }

    public Song(String title, String artist, int durationSeconds) {
        this(String.valueOf(ID_SEQ.incrementAndGet()), title, artist, durationSeconds);
    }

    public Song(String id, String title, String artist, int durationSeconds) {
        this.id = (id != null && !id.trim().isEmpty()) ? id.trim() : String.valueOf(ID_SEQ.incrementAndGet());
        this.title = title != null ? title.trim() : "Bilinmeyen Şarkı";
        this.artist = artist != null ? artist.trim() : "Bilinmeyen Sanatçı";
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSongName() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Song)) {
            return false;
        }
        Song other = (Song) o;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)", id, title, artist, getFormattedDuration());
    }
}