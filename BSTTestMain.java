import java.util.List;

public class BSTTestMain {
    public static void main(String[] args) {
        SongBST bst = new SongBST();

        // 1. Şarkı ekleme (karışık sırada ekliyoruz)
        bst.insert(new Song("1", "Starboy", "The Weeknd", 230));
        bst.insert(new Song("2", "After Hours", "The Weeknd", 361));
        bst.insert(new Song("3", "Blinding Lights", "The Weeknd", 200));
        bst.insert(new Song("4", "Save Your Tears", "The Weeknd", 215));

        System.out.println("Toplam düğüm sayısı: " + bst.size());

        // 2. In-Order sıralı listeleme (Sol -> Kök -> Sağ => Alfabetik)
        System.out.println("\n--- In-Order Sıralı Şarkılar ---");
        List<Song> sorted = bst.getSortedSongsInOrder();
        for (Song s : sorted) {
            System.out.println(s);
        }

        // 3. Şarkı adına göre arama
        System.out.println("\n--- Arama Testi ---");
        String target = "Blinding Lights";
        Song found = bst.searchByTitle(target);
        if (found != null) {
            System.out.println("Bulundu: " + found);
        } else {
            System.out.println("Bulunamadı: " + target);
        }

        Song notFound = bst.searchByTitle("Olmayan Şarkı");
        System.out.println("Olmayan Şarkı arama sonucu: " + notFound);
    }
}
