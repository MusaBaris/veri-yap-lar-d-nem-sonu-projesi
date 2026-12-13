import java.util.List;

public class BSTTestMain {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary("test_arsiv.mus");

        library.addSong(new Song("1", "Starboy", "The Weeknd", 230));
        library.addSong(new Song("2", "After Hours", "The Weeknd", 361));
        library.addSong(new Song("3", "Blinding Lights", "The Weeknd", 200));
        library.addSong(new Song("4", "Save Your Tears", "The Weeknd", 215));

        List<Song> sorted = library.getSortedSongsBST();
        System.out.println("Toplam sarki sayisi: " + sorted.size());
        for (Song s : sorted) {
            System.out.println(s);
        }

        String target = "Blinding Lights";
        Song found = library.searchByTitleBST(target);
        if (found != null) {
            System.out.println("Bulundu: " + found);
        } else {
            System.out.println("Bulunamadi: " + target);
        }
    }
}
