package datastructures;

import java.util.Objects;
import model.Song;

public class SongBST {

    private static class TreeNode {
        Song song;
        TreeNode left;
        TreeNode right;

        TreeNode(Song song) {
            this.song = song;
        }
    }

    private TreeNode root;
    private int count;

    public SongBST() {
        this.root = null;
        this.count = 0;
    }

    public void insert(Song song) {
        if (song == null || song.getTitle() == null || song.getTitle().trim().isEmpty()) {
            return;
        }
        root = insertRec(root, song);
    }

    private TreeNode insertRec(TreeNode curr, Song song) {
        if (curr == null) {
            count++;
            return new TreeNode(song);
        }
        int cmp = song.getTitle().trim().compareToIgnoreCase(curr.song.getTitle().trim());
        if (cmp < 0) {
            curr.left = insertRec(curr.left, song);
        } else if (cmp > 0) {
            curr.right = insertRec(curr.right, song);
        } else {
            String newId = song.getId() != null ? song.getId().toLowerCase() : "";
            String oldId = curr.song.getId() != null ? curr.song.getId().toLowerCase() : "";
            if (!Objects.equals(newId, oldId)) {
                curr.right = insertRec(curr.right, song);
            } else {
                curr.song = song;
            }
        }
        return curr;
    }

    public Song searchByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return null;
        }
        return searchRec(root, title.trim());
    }

    private Song searchRec(TreeNode curr, String title) {
        if (curr == null) {
            return null;
        }
        int cmp = title.compareToIgnoreCase(curr.song.getTitle().trim());
        if (cmp == 0) {
            return curr.song;
        } else if (cmp < 0) {
            return searchRec(curr.left, title);
        } else {
            return searchRec(curr.right, title);
        }
    }

    public void printInOrder() {
        if (root == null) {
            System.out.println("Müzik arşivi (BST) boş.");
            return;
        }
        System.out.println("=== Müzik Arşivi - Alfabetik Sıra (BST In-Order) ===");
        inOrderRec(root);
    }

    private void inOrderRec(TreeNode curr) {
        if (curr == null) {
            return;
        }
        inOrderRec(curr.left);
        System.out.println("- " + curr.song);
        inOrderRec(curr.right);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return count;
    }
}
