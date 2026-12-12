// Stack testi için 
package test;

import datastructures.HistoryStack;
import model.Song;

public class HistoryTest {

    public static void main(String[] args) {
        HistoryStack history = new HistoryStack();
        assertTrue(history.isEmpty(), "Geçmiş başlangıçta boş olmalı.");
        assertTrue(history.pop() == null, "Boş geçmişten pop null döndürmeli.");

        Song s1 = new Song("1", "Parça 1", "Sanatçı 1", 180);
        Song s2 = new Song("2", "Parça 2", "Sanatçı 2", 200);
        history.push(s1);
        history.push(s2);

        assertTrue(s2.equals(history.peek()), "En üstte Parça 2 olmalı.");
        assertTrue(s2.equals(history.pop()), "İlk pop Parça 2 döndürmeli.");
        assertTrue(s1.equals(history.pop()), "İkinci pop Parça 1 döndürmeli.");
        assertTrue(history.isEmpty(), "Tüm elemanlar çıkınca geçmiş boş olmalı.");

        System.out.println("HistoryTest başarılı.");
    }

    private static void assertTrue(boolean ok, String msg) {
        if (!ok) {
            throw new AssertionError("Hata: " + msg);
        }
    }
}
