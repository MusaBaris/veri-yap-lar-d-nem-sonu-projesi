package test;

import datastructures.SongBST;
import model.Song;

public class BSTTest {

    public static void main(String[] args) {
        SongBST bst = new SongBST();
        Song s1 = new Song("1", "Zebra", "A", 160);
        Song s2 = new Song("2", "Alfa", "B", 170);
        Song s3 = new Song("3", "Martı", "C", 180);

        bst.insert(s1);
        bst.insert(s2);
        bst.insert(s3);

        assertTrue(bst.size() == 3, "BST boyutunun 3 olması gerekir.");
        assertTrue(s2.equals(bst.searchByTitle("alfa")), "Büyük/küçük harf duyarsız arama Alfa'yı bulmalı.");
        assertTrue(bst.searchByTitle("Yok") == null, "Olmayan şarkı null döndürmeli.");

        System.out.println("BSTTest başarılı.");
    }

    private static void assertTrue(boolean ok, String msg) {
        if (!ok) {
            throw new AssertionError("Hata: " + msg);
        }
    }
}
