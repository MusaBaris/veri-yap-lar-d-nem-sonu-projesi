package test;

import datastructures.HistoryStack;
import model.Song;

public class HistoryTest {

    public static void main(String[] args) {
        HistoryStack history = new HistoryStack();

        System.out.println("Başlangıçta boş mu? " + history.isEmpty());
        System.out.println("Boş yığından pop: " + history.pop());

        Song s1 = new Song("1", "Parça 1", "Sanatçı 1", 180);
        Song s2 = new Song("2", "Parça 2", "Sanatçı 2", 200);
        Song s3 = new Song("3", "Parça 3", "Sanatçı 3", 220);

        history.push(s1);
        history.push(s2);
        history.push(s3);

        System.out.println("En üstteki şarkı (peek): " + history.peek());
        System.out.println("Toplam eleman sayısı: " + history.size());
        history.printHistory();

        System.out.println("Pop edilen şarkı: " + history.pop());
        System.out.println("Pop sonrası en üstteki şarkı: " + history.peek());

        history.clear();
        System.out.println("Temizlendikten sonra boş mu? " + history.isEmpty());
    }
}