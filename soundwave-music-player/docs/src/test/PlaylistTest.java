package test;

import datastructures.CircularDoublyLinkedList;
import model.Song;

public class PlaylistTest {

    public static void main(String[] args) {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        Song s1 = new Song("1", "A Şarkısı", "X", 150);
        Song s2 = new Song("2", "B Şarkısı", "Y", 170);
        Song s3 = new Song("3", "C Şarkısı", "Z", 190);

        list.addSong(s1);
        list.addSong(s2);
        list.addSong(s3);

        assertTrue(list.size() == 3, "Liste boyutu 3 olmalı.");
        assertTrue(s2.equals(list.nextSong()), "Sonraki şarkı B Şarkısı olmalı.");
        assertTrue(s1.equals(list.previousSong()), "Önceki şarkı A Şarkısı olmalı.");
        assertTrue(list.moveUp(2), "2. şarkı 1 üste taşınabilmeli.");
        assertTrue(list.removeById("2"), "ID 2 silinebilmeli.");

        System.out.println("PlaylistTest başarılı.");
    }

    private static void assertTrue(boolean ok, String msg) {
        if (!ok) {
            throw new AssertionError("Hata: " + msg);
        }
    }
}
