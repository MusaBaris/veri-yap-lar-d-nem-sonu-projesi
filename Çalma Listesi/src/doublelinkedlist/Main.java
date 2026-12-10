package doublelinkedlist;

//SON HAL MAİN(TEST)
public class Main {

    public static void main(String[] args) {

        // Playlist oluştur
        Playlist playlist = new Playlist();

        // Şarkıları oluştur
        Song s1 = new Song("Housewife", "Tate McRae", 210);
        Song s2 = new Song("Bihaber", "Vega", 260);
        Song s3 = new Song("Blue Hotel", "Joe Cocker", 304);
        Song s4 = new Song("Exile", "Taylor Swift", 285);
        Song s5 = new Song("Amatör", "Manifest", 163);

        // 1. ŞARKI EKLEME
        playlist.addSong(s1);
        playlist.addSong(s2);
        playlist.addSong(s3);
        playlist.addSong(s4);
        playlist.addSong(s5);

        // Listeyi göster
        playlist.displayPlaylist();

        // 2. SONRAKİ ŞARKIYA GEÇİŞ
        System.out.println("\n--- SONRAKİ ŞARKI ---");
        playlist.nextSong();
        playlist.nextSong();

        // 3. ÖNCEKİ ŞARKIYA GEÇİŞ
        System.out.println("\n--- ÖNCEKİ ŞARKI ---");
        playlist.previousSong();

        // 4. ŞARKI SİLME
        System.out.println("\n--- ŞARKI SİLME ---");
        playlist.removeSong(1);

        playlist.displayPlaylist();

        // 5. ŞARKI SIRASINI DEĞİŞTİRME
        System.out.println("\n--- ŞARKI SIRALAMA ---");

        // 1. sıradaki şarkıyı 3. sıraya taşı
        playlist.moveSong(0, 2);

        playlist.displayPlaylist();

        // 6. BOŞ LİSTE KONTROLÜ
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
