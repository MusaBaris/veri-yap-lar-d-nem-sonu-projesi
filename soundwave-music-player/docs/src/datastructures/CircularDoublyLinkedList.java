package datastructures;

import model.Song;

public class CircularDoublyLinkedList {

    private static class Node {
        Song data;
        Node prev;
        Node next;

        Node(Song data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private Node current;
    private int size;

    public CircularDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.current = null;
        this.size = 0;
    }

    public void addSong(Song song) {
        if (song == null) {
            return;
        }
        Node newNode = new Node(song);
        if (head == null) {
            head = tail = current = newNode;
            newNode.next = newNode;
            newNode.prev = newNode;
        } else {
            newNode.prev = tail;
            newNode.next = head;
            tail.next = newNode;
            head.prev = newNode;
            tail = newNode;
        }
        size++;
    }

    public Song getCurrentSong() {
        return current != null ? current.data : null;
    }

    public Song nextSong() {
        if (current == null) {
            return null;
        }
        current = current.next;
        return current.data;
    }

    public Song previousSong() {
        if (current == null) {
            return null;
        }
        current = current.prev;
        return current.data;
    }

    public boolean removeById(String songId) {
        if (head == null || songId == null) {
            return false;
        }

        Node target = head;
        int steps = 0;
        while (steps < size && !songId.equalsIgnoreCase(target.data.getId())) {
            target = target.next;
            steps++;
        }
        if (steps == size) {
            return false;
        }

        if (size == 1) {
            head = tail = current = null;
            size = 0;
            return true;
        }

        if (target == current) {
            current = target.next;
        }

        target.prev.next = target.next;
        target.next.prev = target.prev;

        if (target == head) {
            head = target.next;
        }
        if (target == tail) {
            tail = target.prev;
        }

        target.prev = null;
        target.next = null;
        size--;
        return true;
    }

    public boolean moveUp(int oneBasedIndex) {
        if (oneBasedIndex <= 1 || oneBasedIndex > size) {
            return false;
        }
        Node node = getNodeAt(oneBasedIndex - 1);
        if (node == null || node.prev == null) {
            return false;
        }
        Song temp = node.data;
        node.data = node.prev.data;
        node.prev.data = temp;
        return true;
    }

    private Node getNodeAt(int index) {
        if (head == null || index < 0 || index >= size) {
            return null;
        }
        Node curr = head;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        return curr;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void printPlaylist() {
        if (isEmpty()) {
            System.out.println("Çalma listesi boş.");
            return;
        }
        System.out.println("=== Çalma Listesi (Circular Doubly Linked List) ===");
        Node curr = head;
        for (int idx = 1; idx <= size; idx++) {
            String marker = (curr == current) ? " [SEÇİLİ]" : "";
            System.out.println(idx + ". " + curr.data + marker);
            curr = curr.next;
        }
    }
}
