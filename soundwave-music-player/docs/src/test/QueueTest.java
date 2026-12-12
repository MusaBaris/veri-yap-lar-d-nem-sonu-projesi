package test;

import datastructures.PlaybackQueue;
import model.Song;

public class QueueTest {

    public static void main(String[] args) {
        PlaybackQueue queue = new PlaybackQueue();
        Song s1 = new Song("1", "FIFO 1", "A", 120);
        Song s2 = new Song("2", "FIFO 2", "B", 130);
        Song s3 = new Song("3", "LIFO Öncelik", "C", 140);

        queue.enqueue(s1);
        queue.enqueue(s2);
        queue.playNext(s3);

        assertTrue(s3.equals(queue.peek()), "playNext ile eklenen şarkı ilk sırada olmalı.");
        assertTrue(s3.equals(queue.dequeue()), "İlk dequeue LIFO öncelikli şarkıyı vermeli.");
        assertTrue(s1.equals(queue.dequeue()), "İkinci dequeue FIFO 1 şarkısını vermeli.");

        System.out.println("QueueTest başarılı.");
    }

    private static void assertTrue(boolean ok, String msg) {
        if (!ok) {
            throw new AssertionError("Hata: " + msg);
        }
    }
}
