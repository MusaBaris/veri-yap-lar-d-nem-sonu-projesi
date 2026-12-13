import java.util.ArrayList;
import java.util.List;

public class SongBST {
    private BSTNode root;

    public SongBST() {
        this.root = null;
    }

    public void insert(Song song) {
        if (song == null || song.getTitle() == null) return;
        root = insertRec(root, song);
    }

    private BSTNode insertRec(BSTNode cur, Song song) {
        if (cur == null) return new BSTNode(song);
        if (song.getTitle().compareToIgnoreCase(cur.data.getTitle()) < 0) {
            cur.left = insertRec(cur.left, song);
        } else {
            cur.right = insertRec(cur.right, song);
        }
        return cur;
    }

    public Song searchByTitle(String title) {
        if (title == null || title.trim().isEmpty()) return null;
        return searchRec(root, title.trim());
    }

    private Song searchRec(BSTNode cur, String target) {
        if (cur == null) return null;
        int cmp = target.compareToIgnoreCase(cur.data.getTitle());
        if (cmp == 0) return cur.data;
        if (cmp < 0) return searchRec(cur.left, target);
        return searchRec(cur.right, target);
    }

    public List<Song> getSortedSongsInOrder() {
        List<Song> list = new ArrayList<>();
        inOrderRec(root, list);
        return list;
    }

    private void inOrderRec(BSTNode cur, List<Song> list) {
        if (cur == null) return;
        inOrderRec(cur.left, list);
        list.add(cur.data);
        inOrderRec(cur.right, list);
    }
}
