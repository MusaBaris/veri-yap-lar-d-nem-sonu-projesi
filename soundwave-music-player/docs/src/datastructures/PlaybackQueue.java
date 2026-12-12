// Dinleme sırası / Bekleme Listesi (Up Next) modülü 
package datastructures;

import model.Song;

/**
 * Müzik çalar uygulaması için Tek Yönlü Bağlı Liste (Singly Linked List) tabanlı
 * Hibrit Kuyruk (FIFO + LIFO) veri yapısı implementasyonu.
 * Hazır Java koleksiyonları kullanılmadan özel QueueNode düğümleri ile geliştirilmiştir.
 */
public class PlaybackQueue {

    // Kendi Bağlı Liste Düğüm Yapım
    private static class QueueNode {
        Song song;
        QueueNode next;

        public QueueNode(Song song) {
            this.song = song;
            this.next = null;
        }
    }

    private QueueNode front; // Kuyruğun başı (ilk çalacak şarkı)
    private QueueNode rear;  // Kuyruğun sonu (en arkada bekleyen şarkı)
    private int size;        // Sırada bekleyen toplam şarkı sayısı

    public PlaybackQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /**
     * Standart Ekleme (FIFO - First-In, First-Out):
     * Şarkıyı çalma sırasının en sonuna ekler. İlk eklenen ilk çalar.
     * Zaman Karmaşıklığı: O(1)
     */
    public void enqueue(Song song) {
        if (song == null) return;
        QueueNode newNode = new QueueNode(song);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /**
     * Öncelikli Ekleme / Sırada Çal (LIFO - Last-In, First-Out):
     * Şarkıyı kuyruğun doğrudan en başına (front) ekler. Son eklenen öncelikli şarkı ilk çalar.
     * Zaman Karmaşıklığı: O(1)
     */
    public void playNext(Song song) {
        if (song == null) return;
        QueueNode newNode = new QueueNode(song);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            newNode.next = front;
            front = newNode;
        }
        size++;
    }

    /**
     * Sıradaki şarkıyı çalmak üzere kuyruğun başından çıkarır ve döndürür.
     * Kuyruk boşsa null döndürür.
     * Zaman Karmaşıklığı: O(1)
     */
    public Song dequeue() {
        if (isEmpty()) return null;
        Song songToPlay = front.song;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return songToPlay;
    }

    /**
     * Sıradaki ilk şarkıyı kuyruktan çıkarmadan inceler.
     * Zaman Karmaşıklığı: O(1)
     */
    public Song peek() {
        if (isEmpty()) return null;
        return front.song;
    }

    /**
     * Belirli bir isme sahip şarkının sırada olup olmadığını kontrol eder.
     * Zaman Karmaşıklığı: O(n)
     */
    public boolean contains(String title) {
        if (title == null) return false;
        QueueNode current = front;
        while (current != null) {
            if (current.song.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Kullanıcının sıradan vazgeçtiği belirli bir şarkıyı adına göre listeden çıkarır.
     * Zaman Karmaşıklığı: O(n)
     */
    public boolean removeByTitle(String title) {
        if (isEmpty() || title == null) return false;

        // Silinecek şarkı en baştaysa
        if (front.song.getTitle().equalsIgnoreCase(title)) {
            dequeue();
            return true;
        }

        QueueNode current = front;
        while (current.next != null) {
            if (current.next.song.getTitle().equalsIgnoreCase(title)) {
                if (current.next == rear) {
                    rear = current; // Son eleman siliniyorsa rear güncellenir
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Tüm çalma sırasını tek hamlede sıfırlar.
     * Zaman Karmaşıklığı: O(1)
     */
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getSize() {
        return size;
    }

    /**
     * Kuyruktaki şarkıları baştan sona sırayla konsola yazdırır.
     * Zaman Karmaşıklığı: O(n)
     */
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Çalma sırası şu anda boş.");
            return;
        }
        QueueNode temp = front;
        int index = 1;
        while (temp != null) {
            System.out.println(index + ". Sırada: " + temp.song);
            temp = temp.next;
            index++;
        }
    }
}
