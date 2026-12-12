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
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public Song getCurrentSong() {
        return current != null ? current.data : null;
    }

    public Song nextSong() {
        if (current == null || current.next == null) {
            return null;
        }
        current = current.next;
        return current.data;
    }

    public Song previousSong() {
        if (current == null || current.prev == null) {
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
        while (target != null && !songId.equalsIgnoreCase(target.data.getId())) {
            target = target.next;
        }
        if (target == null) {
            return false;
        }

        if (target == current) {
            if (target.next != null) {
                current = target.next;
            } else if (target.prev != null) {
                current = target.prev;
            } else {
                current = null;
            }
        }

        if (target.prev != null) {
            target.prev.next = target.next;
        } else {
            head = target.next;
        }

        if (target.next != null) {
            target.next.prev = target.prev;
        } else {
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
        Node curr = head;
        int i = 0;
        while (curr != null && i < index) {
            curr = curr.next;
            i++;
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
        System.out.println("=== Çalma Listesi (Doubly Linked List) ===");
        Node curr = head;
        int idx = 1;
        while (curr != null) {
            String marker = (curr == current) ? " [SEÇİLİ]" : "";
            System.out.println(idx + ". " + curr.data + marker);
            curr = curr.next;
            idx++;
        }
    }
}
