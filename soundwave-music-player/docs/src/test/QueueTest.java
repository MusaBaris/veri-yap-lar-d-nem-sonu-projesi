package test;

import datastructures.PlaybackQueue;
import model.Song;

/**
 * PlaybackQueue (Hibrit Kuyruk) veri yapısının tüm fonksiyonlarını doğrulayan birim test sınıfı.
 */
public class QueueTest {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("   SOUNDWAVE - PLAYBACK QUEUE (HİBRİT) TESTİ");
        System.out.println("====================================================\n");

        PlaybackQueue queue = new PlaybackQueue();

        // 1. Boş Kuyruk Güvenlik Testi (Edge Case)
        System.out.println("[1] Boş Kuyruk Kontrolü:");
        System.out.println("Sıra boş mu? " + queue.isEmpty());
        System.out.println("Boş kuyruktan dequeue sonucu: " + queue.dequeue()); // null dönmeli

        // Örnek Şarkılar (Song.java yapısına birebir uygun)
        Song s1 = new Song("Bohemian Rhapsody", "Queen");
        Song s2 = new Song("Hotel California", "Eagles");
        Song s3 = new Song("Shape of You", "Ed Sheeran");
        Song s4 = new Song("Starboy", "The Weeknd");

        // 2. Standart Ekleme (FIFO) Testi
        System.out.println("\n[2] Standart Ekleme (FIFO - enqueue) Testi:");
        queue.enqueue(s1);
        queue.enqueue(s2);
        queue.enqueue(s3);
        queue.printQueue();
        System.out.println("Toplam Parça Sayısı: " + queue.getSize());

        // 3. Öncelikli Ekleme (LIFO - playNext) Testi
        System.out.println("\n[3] Öncelikli Ekleme (LIFO - playNext) Testi (Starboy en başa gelmeli):");
        queue.playNext(s4);
        queue.printQueue();

        // 4. Peek ve Dequeue Testi
        System.out.println("\n[4] Sıradaki Parçayı Çalma (peek & dequeue):");
        System.out.println("Sıradaki parça (Peek): " + queue.peek().getTitle());
        System.out.println("Çalınan parça (Dequeue): " + queue.dequeue().getTitle());
        System.out.println("Kalan Liste:");
        queue.printQueue();

        // 5. Arama (contains) ve Aradan Silme (removeByTitle) Testi
        System.out.println("\n[5] Arama ve Belirli Şarkıyı Sıradan Çıkarma Testi:");
        System.out.println("'Hotel California' sırada var mı? " + queue.contains("Hotel California"));
        System.out.println("'Hotel California' sıradan çıkarılıyor... Sonuç: " + queue.removeByTitle("Hotel California"));
        System.out.println("'Hotel California' hala sırada var mı? " + queue.contains("Hotel California"));
        queue.printQueue();

        // 6. Sıfırlama (clear) Testi
        System.out.println("\n[6] Kuyruğu Sıfırlama (clear) Testi:");
        queue.clear();
        System.out.println("Temizlendikten sonra sıra boş mu? " + queue.isEmpty());
        queue.printQueue();
    }
}