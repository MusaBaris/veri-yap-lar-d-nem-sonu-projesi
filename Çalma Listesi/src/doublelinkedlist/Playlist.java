package doublelinkedlist;

//SON HAL PLAYLİST(ASIL KISIM)
public class Playlist {

    // Düğüm (Node) sınıfı
    private class Node {
        Song data;
        Node prev;
        Node next;

        Node(Song data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Listenin temel değişkenleri
    private Node head;
    private Node tail;
    private Node current;
    private int size;

    // Constructor
    public Playlist() {
        head = null;
        tail = null;
        current = null;
        size = 0;
    }

    // Burada Listenin boş olup olmadığını kontrol ediyoruz.
    public boolean isEmpty() {
        return head == null;
    }

    // Listeye şarkı ekleme (sona)
    public void addSong(Song song) {

        Node newNode = new Node(song);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            current = newNode;
        } 
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;

        System.out.println(song.getSongName() + " listeye eklendi.");
    }

    // SONRAKİ ŞARKIYA GEÇİŞ
    public Song nextSong() {

        if (isEmpty()) {
            System.out.println("Çalma listesi boş!");
            return null;
        }

        if (current.next == null) {
            System.out.println("Son şarkıdasınız. Sonraki şarkı yok.");
            return current.data;
        }

        current = current.next;

        System.out.println("Sonraki şarkı: " + current.data);

        return current.data;
    }

    // ÖNCEKİ ŞARKIYA GEÇİŞ
    public Song previousSong() {

        if (isEmpty()) {
            System.out.println("Çalma listesi boş!");
            return null;
        }

        if (current.prev == null) {
            System.out.println("İlk şarkıdasınız. Önceki şarkı yok.");
            return current.data;
        }

        current = current.prev;

        System.out.println("Önceki şarkı: " + current.data);

        return current.data;
    }

    // ŞARKI SİLME
    // Index: Şarkının listedeki sırası (0'dan başlar)
    public boolean removeSong(int index) {

        if (isEmpty()) {
            System.out.println("Çalma listesi boş! Silinecek şarkı yok.");
            return false;
        }

        if (index < 0 || index >= size) {
            System.out.println("Geçersiz şarkı numarası!");
            return false;
        }

        Node temp = getNode(index);

        // Silinen şarkı o anki şarkıysa
        if (current == temp) {
            if (temp.next != null) {
                current = temp.next;
            } 
            else {
                current = temp.prev;
            }
        }

        // İlk düğüm siliniyorsa
        if (temp.prev == null) {
            head = temp.next;
        } 
        else {
            temp.prev.next = temp.next;
        }

        // Son düğüm siliniyorsa
        if (temp.next == null) {
            tail = temp.prev;
        } 
        else {
            temp.next.prev = temp.prev;
        }

        System.out.println(temp.data.getSongName() + " silindi.");

        size--;

        // Liste tamamen boşaldıysa
        if (size == 0) {
            head = null;
            tail = null;
            current = null;
            System.out.println("Çalma listesi artık boş.");
        }

        return true;
    }

    // İndekse göre düğümü bulma
    private Node getNode(int index) {

        Node temp;

        // Baştan veya sondan arama
        if (index < size / 2) {
            temp = head;

            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
        } 
        else {
            temp = tail;

            for (int i = size - 1; i > index; i--) {
                temp = temp.prev;
            }
        }

        return temp;
    }

    // ŞARKI SIRASINI DEĞİŞTİRME
    // fromIndex: Eski konum
    // toIndex: Yeni konum
    public boolean moveSong(int fromIndex, int toIndex) {

        if (isEmpty()) {
            System.out.println("Çalma listesi boş! Sıralama yapılamaz.");
            return false;
        }

        if (fromIndex < 0 || fromIndex >= size ||
            toIndex < 0 || toIndex >= size) {

            System.out.println("Geçersiz şarkı konumu!");
            return false;
        }

        if (fromIndex == toIndex) {
            System.out.println("Şarkı zaten bu konumda.");
            return true;
        }

        // Taşınacak düğümü bul
        Node movingNode = getNode(fromIndex);

        // Düğümü eski konumundan çıkar
        if (movingNode.prev != null) {
            movingNode.prev.next = movingNode.next;
        } 
        else {
            head = movingNode.next;
        }

        if (movingNode.next != null) {
            movingNode.next.prev = movingNode.prev;
        } 
        else {
            tail = movingNode.prev;
        }

        size--;

        // Yeni konuma yerleştir
        if (toIndex == size) {
            movingNode.prev = tail;
            movingNode.next = null;

            if (tail != null) {
                tail.next = movingNode;
            } 
            else {
                head = movingNode;
            }

            tail = movingNode;
        } 
        else {
            Node target = getNode(toIndex);

            movingNode.next = target;
            movingNode.prev = target.prev;

            if (target.prev != null) {
                target.prev.next = movingNode;
            } 
            else {
                head = movingNode;
            }

            target.prev = movingNode;
        }

        size++;

        System.out.println("Şarkının yeni konumu: " + (toIndex + 1));

        return true;
    }

    // O anki şarkıyı gösterme
    public Song getCurrentSong() {

        if (isEmpty()) {
            System.out.println("Çalma listesi boş!");
            return null;
        }

        return current.data;
    }

    // Çalma listesindeki bütün şarkıları gösterme
    public void displayPlaylist() {

        if (isEmpty()) {
            System.out.println("Çalma listesi boş!");
            return;
        }

        Node temp = head;
        int number = 1;

        System.out.println("\n--- ÇALMA LİSTESİ ---");

        while (temp != null) {

            String marker = (temp == current) ? " <-- Şu anki şarkı" : "";

            System.out.println(number + ". " + temp.data + marker);

            temp = temp.next;
            number++;
        }

        System.out.println("--------------------");
    }
}
