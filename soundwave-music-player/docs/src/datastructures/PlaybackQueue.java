package datastructures;

import model.Song;

public class PlaybackQueue {

    private static class QueueNode {
        Song song;
        QueueNode next;

        QueueNode(Song song) {
            this.song = song;
        }
    }

    private QueueNode front;
    private QueueNode rear;
    private int size;

    public PlaybackQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(Song song) {
        if (song == null) {
            return;
        }
        QueueNode node = new QueueNode(song);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size++;
    }

    public void playNext(Song song) {
        if (song == null) {
            return;
        }
        QueueNode node = new QueueNode(song);
        if (front == null) {
            front = rear = node;
        } else {
            node.next = front;
            front = node;
        }
        size++;
    }

    public Song dequeue() {
        if (isEmpty()) {
            return null;
        }
        Song removed = front.song;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return removed;
    }

    public Song peek() {
        return isEmpty() ? null : front.song;
    }

    public boolean contains(String songId) {
        if (songId == null || songId.isEmpty()) {
            return false;
        }
        QueueNode curr = front;
        while (curr != null) {
            if (songId.equalsIgnoreCase(curr.song.getId())) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Çalma sırası (Up Next) boş.");
            return;
        }
        System.out.println("=== Çalma Sırası / Up Next (Önden Arkaya) ===");
        QueueNode curr = front;
        int idx = 1;
        while (curr != null) {
            System.out.println(idx + ". " + curr.song);
            curr = curr.next;
            idx++;
        }
    }
}
