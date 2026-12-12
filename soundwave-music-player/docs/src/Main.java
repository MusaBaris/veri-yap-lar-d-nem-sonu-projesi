// Main burada olucak
import datastructures.CircularDoublyLinkedList;
import datastructures.HistoryStack;
import datastructures.PlaybackQueue;
import datastructures.SongBST;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import model.Song;

public class Main extends JFrame {

    private Song currentSong = null;
    private final HistoryStack historyStack = new HistoryStack();
    private final CircularDoublyLinkedList playlist = new CircularDoublyLinkedList();
    private final PlaybackQueue upNextQueue = new PlaybackQueue();
    private final SongBST archiveBST = new SongBST();

    private final JLabel currentSongLabel = new JLabel("Şu an çalan: Yok");
    private final JTextField idField = new JTextField(10);
    private final JTextField titleField = new JTextField(14);
    private final JTextField artistField = new JTextField(14);
    private final JTextField durationField = new JTextField(8);
    private final JTextField searchTitleField = new JTextField(16);

    private final JTextArea centerViewArea = new JTextArea(12, 34);
    private final JTextArea bottomLogArea = new JTextArea(7, 60);

    public Main() {
        super("VY-033 Soundwave Müzik Oynatıcı (proje101)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 640);
        setLayout(new BorderLayout(10, 10));

        initComponents();
        seedInitialData();
        refreshViews();

        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel northPanel = new JPanel(new BorderLayout(10, 5));
        northPanel.setBorder(BorderFactory.createTitledBorder("Aktif Oynatıcı"));
        currentSongLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        northPanel.add(currentSongLabel, BorderLayout.WEST);

        JPanel transportButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton prevButton = new JButton("Önceki (Stack / Liste)");
        JButton nextButton = new JButton("Sıradaki Çal (Kuyruk / Liste)");
        prevButton.addActionListener(e -> playPreviousSong());
        nextButton.addActionListener(e -> playNextSong());
        transportButtons.add(prevButton);
        transportButtons.add(nextButton);
        northPanel.add(transportButtons, BorderLayout.EAST);
        add(northPanel, BorderLayout.NORTH);

        JPanel westPanel = new JPanel(new GridLayout(0, 1, 6, 6));
        westPanel.setBorder(BorderFactory.createTitledBorder("Arşiv (BST) ve Yeni Şarkı"));

        westPanel.add(new JLabel("Şarkı ID:"));
        westPanel.add(idField);
        westPanel.add(new JLabel("Şarkı Adı:"));
        westPanel.add(titleField);
        westPanel.add(new JLabel("Sanatçı:"));
        westPanel.add(artistField);
        westPanel.add(new JLabel("Süre (sn):"));
        westPanel.add(durationField);

        JButton addSongButton = new JButton("Arşive ve Listeye Ekle");
        addSongButton.addActionListener(e -> handleAddSong());
        westPanel.add(addSongButton);

        westPanel.add(new JLabel("Ada Göre Ara (BST):"));
        westPanel.add(searchTitleField);

        JButton searchButton = new JButton("Şarkı Ara");
        JButton listBstButton = new JButton("Alfabetik Listele (In-Order)");
        searchButton.addActionListener(e -> handleSearchSong());
        listBstButton.addActionListener(e -> showArchiveInOrder());
        westPanel.add(searchButton);
        westPanel.add(listBstButton);

        add(westPanel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel(new BorderLayout(6, 6));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Çalma Listesi ve Çalma Sırası (Up Next)"));

        centerViewArea.setEditable(false);
        centerViewArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        centerPanel.add(new JScrollPane(centerViewArea), BorderLayout.CENTER);

        JPanel centerActions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton enqueueBtn = new JButton("Kuyruğa Ekle (FIFO)");
        JButton playNextBtn = new JButton("Sırada Çal (LIFO)");
        JButton moveUpBtn = new JButton("Listede 1 Üste Taşı");
        JButton removeByIdBtn = new JButton("ID ile Listeden Sil");

        enqueueBtn.addActionListener(e -> handleQueueAdd(false));
        playNextBtn.addActionListener(e -> handleQueueAdd(true));
        moveUpBtn.addActionListener(e -> handleMoveUp());
        removeByIdBtn.addActionListener(e -> handleRemoveById());

        centerActions.add(enqueueBtn);
        centerActions.add(playNextBtn);
        centerActions.add(moveUpBtn);
        centerActions.add(removeByIdBtn);
        centerPanel.add(centerActions, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(4, 4));
        southPanel.setBorder(BorderFactory.createTitledBorder("Çalma Geçmişi (Stack) ve İşlem Kaydı"));
        bottomLogArea.setEditable(false);
        bottomLogArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        southPanel.add(new JScrollPane(bottomLogArea), BorderLayout.CENTER);

        JButton showHistoryBtn = new JButton("Geçmişi Yazdır");
        showHistoryBtn.addActionListener(e -> appendHistorySnapshot());
        southPanel.add(showHistoryBtn, BorderLayout.EAST);

        add(southPanel, BorderLayout.SOUTH);
    }

    private void seedInitialData() {
        Song s1 = new Song("101", "Gece Yolcusu", "Synthwave Lab", 224);
        Song s2 = new Song("102", "Sabah Sisi", "Akustik Oda", 195);
        Song s3 = new Song("103", "Kıyı Rüzgarı", "Deniz Notası", 248);
        Song s4 = new Song("104", "Yıldız Tozu", "Kuzey Hattı", 182);

        for (Song s : new Song[]{s1, s2, s3, s4}) {
            archiveBST.insert(s);
            playlist.addSong(s);
        }
        playSong(s1);
    }

    private void playSong(Song nextSong) {
        if (nextSong == null) {
            log("Çalınacak geçerli şarkı bulunamadı.");
            return;
        }
        if (currentSong != null) {
            historyStack.push(currentSong);
        }
        currentSong = nextSong;
        currentSongLabel.setText("Şu an çalan: " + currentSong);
        log(">> Şimdi çalıyor: " + currentSong);
        refreshViews();
    }

    private void playNextSong() {
        if (!upNextQueue.isEmpty()) {
            playSong(upNextQueue.dequeue());
            return;
        }
        Song nextInList = playlist.nextSong();
        if (nextInList != null) {
            playSong(nextInList);
        } else {
            log("Kuyruk boş ve çalma listesinde sonraki şarkı yok.");
        }
    }

    private void playPreviousSong() {
        if (!historyStack.isEmpty()) {
            currentSong = historyStack.pop();
            currentSongLabel.setText("Şu an çalan: " + currentSong);
            log("<< Geçmişten önceki şarkıya dönüldü: " + currentSong);
            refreshViews();
            return;
        }
        Song prevInList = playlist.previousSong();
        if (prevInList != null) {
            playSong(prevInList);
        } else {
            log("Geri dönülecek şarkı bulunamadı.");
        }
    }

    private void handleAddSong() {
        String id = idField.getText().trim();
        String title = titleField.getText().trim();
        String artist = artistField.getText().trim();
        if (id.isEmpty() || title.isEmpty() || artist.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID, Şarkı Adı ve Sanatçı alanları boş bırakılamaz.");
            return;
        }
        int dur = parseIntOrDefault(durationField.getText().trim(), 180);
        Song created = new Song(id, title, artist, dur);
        archiveBST.insert(created);
        playlist.addSong(created);

        idField.setText("");
        titleField.setText("");
        artistField.setText("");
        durationField.setText("");

        log("Eklendi (BST + Liste): " + created);
        refreshViews();
    }

    private void handleSearchSong() {
        String query = searchTitleField.getText().trim();
        if (query.isEmpty()) {
            log("Aramak için bir şarkı adı girin.");
            return;
        }
        Song found = archiveBST.searchByTitle(query);
        if (found != null) {
            log("BST Arama Sonucu: " + found);
            int opt = JOptionPane.showConfirmDialog(
                    this,
                    "Bulundu: " + found + "\nŞimdi çalmak ister misiniz?",
                    "Şarkı Bulundu",
                    JOptionPane.YES_NO_OPTION
            );
            if (opt == JOptionPane.YES_OPTION) {
                playSong(found);
            }
        } else {
            log("Arşivde bulunamadı: " + query);
        }
    }

    private void showArchiveInOrder() {
        centerViewArea.setText("=== Müzik Arşivi - Alfabetik (BST In-Order) ===\n");
        archiveBST.printInOrder();
        log("BST alfabetik görünümü tazelendi.");
    }

    private void handleQueueAdd(boolean priorityFront) {
        String title = JOptionPane.showInputDialog(this, "Kuyruğa eklenecek şarkı adı:");
        if (title == null || title.trim().isEmpty()) {
            return;
        }
        Song found = archiveBST.searchByTitle(title.trim());
        if (found == null) {
            log("Kuyruğa eklenecek şarkı arşivde bulunamadı: " + title.trim());
            return;
        }
        if (priorityFront) {
            upNextQueue.playNext(found);
            log("Sırada Çal (LIFO öne eklendi): " + found.getTitle());
        } else {
            upNextQueue.enqueue(found);
            log("Kuyruk sonuna eklendi (FIFO): " + found.getTitle());
        }
        refreshViews();
    }

    private void handleMoveUp() {
        String raw = JOptionPane.showInputDialog(this, "1 adım yukarı taşınacak sıra numarası (1..N):");
        if (raw == null) {
            return;
        }
        int idx = parseIntOrDefault(raw.trim(), -1);
        if (playlist.moveUp(idx)) {
            log("Çalma listesinde sıra güncellendi (" + idx + " -> " + (idx - 1) + ").");
            refreshViews();
        } else {
            log("Sıra değiştirilemedi (geçersiz sıra numarası).");
        }
    }

    private void handleRemoveById() {
        String id = JOptionPane.showInputDialog(this, "Çalma listesinden silinecek Şarkı ID:");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        if (playlist.removeById(id.trim())) {
            log("Çalma listesinden silindi (ID: " + id.trim() + ").");
            refreshViews();
        } else {
            log("ID çalma listesinde bulunamadı: " + id.trim());
        }
    }

    private void refreshViews() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- ÇALMA LİSTESİ (Doubly Linked List) ---\n");
        if (playlist.isEmpty()) {
            sb.append("(Boş)\n");
        } else {
            sb.append("Toplam parça: ").append(playlist.size())
              .append(" | Seçili: ").append(playlist.getCurrentSong()).append("\n");
        }
        sb.append("\n--- ÇALMA SIRASI / UP NEXT (Hibrit Kuyruk) ---\n");
        if (upNextQueue.isEmpty()) {
            sb.append("(Kuyruk boş)\n");
        } else {
            sb.append("Bekleyen parça sayısı: ").append(upNextQueue.size())
              .append(" | İlk sıradaki: ").append(upNextQueue.peek()).append("\n");
        }
        sb.append("\n--- ARŞİV ÖZETİ (BST) ---\n");
        sb.append("Arşivdeki toplam şarkı: ").append(archiveBST.size()).append("\n");
        centerViewArea.setText(sb.toString());
    }

    private void appendHistorySnapshot() {
        historyStack.printHistory();
        log("Geçmişteki parça sayısı: " + historyStack.size()
                + (historyStack.peek() != null ? " | En son çalınan: " + historyStack.peek().getTitle() : ""));
    }

    private void log(String message) {
        bottomLogArea.append(message + "\n");
    }

    private static int parseIntOrDefault(String input, int defaultVal) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return defaultVal;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main window = new Main();
            window.setVisible(true);
        });
    }
}
