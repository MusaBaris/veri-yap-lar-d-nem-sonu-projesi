package test;

import datastructures.Playlist;
import model.Song;

public class PlaylistTest {

    public static void main(String[] args) {

        Playlist playlist = new Playlist();

        Song s1 = new Song("Housewife", "Tate McRae", 210);
        Song s2 = new Song("Bihaber", "Vega", 260);
        Song s3 = new Song("Blue Hotel", "Joe Cocker", 304);
        Song s4 = new Song("Exile", "Taylor Swift", 285);
        Song s5 = new Song("Amatör", "Manifest", 163);

        playlist.addSong(s1);
        playlist.addSong(s2);
        playlist.addSong(s3);
        playlist.addSong(s4);
        playlist.addSong(s5);

        playlist.displayPlaylist();

        System.out.println("\n--- SONRAKİ ŞARKI ---");
        playlist.nextSong();
        playlist.nextSong();

        System.out.println("\n--- ÖNCEKİ ŞARKI ---");
        playlist.previousSong();

        System.out.println("\n--- ŞARKI SİLME ---");
        playlist.removeSong(1);

        playlist.displayPlaylist();

        System.out.println("\n--- ŞARKI SIRALAMA ---");
        playlist.moveSong(0, 2);

        playlist.displayPlaylist();

        System.out.println("\n--- BOŞ LİSTE TESTİ ---");
        playlist.removeSong(0);
        playlist.removeSong(0);
        playlist.removeSong(0);
        playlist.removeSong(0);

        playlist.displayPlaylist();

        playlist.nextSong();
        playlist.previousSong();
    }
}