import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainAplikasi extends JFrame {
    private final CustomQueue<TiketServis> antreanQueue = new CustomQueue<>();
    private final CustomStack<TiketServis> riwayatStack = new CustomStack<>();
    private int nomorUrut = 1;

    private JTextField txtNama;
    private JTextField txtKeluhan;
    private JTextField txtCariNama;
    private JComboBox<String> comboPerangkat;
    private JRadioButton rbReguler;
    private JRadioButton rbUrgent;
    private JCheckBox cbMember;

    private DefaultTableModel queueModel;
    private DefaultTableModel stackModel;
    private JComboBox<String> comboCariKategori;
    private JLabel lblQueueInfo;
    private JLabel lblStackInfo;
    private JLabel lblStatusBar;

    public MainAplikasi() {
        setTitle("Sistem Antrean & Riwayat Servis IT - Kelompok07 Shift01");
        setSize(940, 610);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(880, 560));

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        root.setBackground(new Color(241, 245, 249));

        root.add(buatHeader(), BorderLayout.NORTH);
        root.add(buatFormPanel(), BorderLayout.WEST);
        root.add(buatDataPanel(), BorderLayout.CENTER);
        root.add(buatFooter(), BorderLayout.SOUTH);

        setContentPane(root);
        perbaruiTampilan();
    }

    private JPanel buatHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15, 23, 42));
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("Sistem Antrean & Riwayat Servis Perangkat IT");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Implementasi OOP, Queue (FIFO), Stack (LIFO) & Java Swing");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(new Color(148, 163, 184));

        JPanel left = new JPanel(new GridLayout(2, 1, 0, 2));
        left.setOpaque(false);
        left.add(title);
        left.add(sub);

        JLabel watermark = new JLabel("Kelompok07 Shift01");
        watermark.setFont(new Font("Segoe UI", Font.BOLD, 14));
        watermark.setForeground(new Color(56, 189, 248));
        watermark.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(56, 189, 248), 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));

        header.add(left, BorderLayout.WEST);
        header.add(watermark, BorderLayout.EAST);
        return header;
    }

    private JPanel buatFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(285, 0));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)),
                "Input Tiket Servis Baru"
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 4, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        int row = 0;
        gbc.gridy = row++;
        panel.add(new JLabel("Nama Pelanggan:"), gbc);
        gbc.gridy = row++;
        txtNama = new JTextField();
        panel.add(txtNama, gbc);

        gbc.gridy = row++;
        panel.add(new JLabel("Jenis Perangkat:"), gbc);
        gbc.gridy = row++;
        comboPerangkat = new JComboBox<>(new String[]{"Laptop", "PC Desktop", "Printer", "Smartphone"});
        panel.add(comboPerangkat, gbc);

        gbc.gridy = row++;
        panel.add(new JLabel("Keluhan Kerusakan:"), gbc);
        gbc.gridy = row++;
        txtKeluhan = new JTextField();
        panel.add(txtKeluhan, gbc);

        gbc.gridy = row++;
        panel.add(new JLabel("Prioritas Layanan:"), gbc);
        gbc.gridy = row++;
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.setBackground(Color.WHITE);
        rbReguler = new JRadioButton("Reguler", true);
        rbUrgent = new JRadioButton("Urgent");
        rbReguler.setBackground(Color.WHITE);
        rbUrgent.setBackground(Color.WHITE);
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbReguler);
        bg.add(rbUrgent);
        radioPanel.add(rbReguler);
        radioPanel.add(Box.createHorizontalStrut(12));
        radioPanel.add(rbUrgent);
        panel.add(radioPanel, gbc);

        gbc.gridy = row++;
        cbMember = new JCheckBox("Pelanggan Member");
        cbMember.setBackground(Color.WHITE);
        panel.add(cbMember, gbc);

        gbc.gridy = row++;
        gbc.insets = new Insets(14, 10, 6, 10);
        JButton btnTambah = new JButton("Enqueue (Masuk Antrean)");
        btnTambah.setBackground(new Color(37, 99, 235));
        btnTambah.setForeground(Color.WHITE);
        btnTambah.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnTambah.setFocusPainted(false);
        btnTambah.addActionListener(e -> tambahAntrean());
        panel.add(btnTambah, gbc);

        gbc.gridy = row++;
        gbc.insets = new Insets(4, 10, 6, 10);
        JButton btnReset = new JButton("Reset Form");
        btnReset.addActionListener(e -> resetForm());
        panel.add(btnReset, gbc);

        gbc.gridy = row;
        gbc.weighty = 1.0;
        panel.add(Box.createVerticalGlue(), gbc);

        return panel;
    }

    private JPanel buatDataPanel() {
        JPanel container = new JPanel(new BorderLayout(0, 8));
        container.setOpaque(false);

        //panel search berdasarkan kategori
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createTitledBorder("Cari berdasarkan kategori perangkat"));
        searchPanel.add(new JLabel("Kategori:"));
        comboCariKategori = new JComboBox<>(new String[]{"Semua Kategori", "Laptop", "PC Desktop", "Printer", "Smartphone"});
        comboCariKategori.addActionListener(e -> perbaruiTampilan());

        //panel nama
        searchPanel.add(comboCariKategori);
        searchPanel.add(new JLabel("Nama:"));
        txtCariNama = new JTextField(12);
        txtCariNama.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { perbaruiTampilan(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { perbaruiTampilan(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { perbaruiTampilan(); }
        });
        searchPanel.add(txtCariNama);
        container.add(searchPanel, BorderLayout.NORTH);

        JPanel tablesPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        tablesPanel.setOpaque(false);

        // Panel Queue (FIFO)
        JPanel queuePanel = new JPanel(new BorderLayout(5, 5));
        queuePanel.setBackground(Color.WHITE);
        queuePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(147, 197, 253)),
                "Antrean Aktif - Queue (FIFO: First-In First-Out)"
        ));

        lblQueueInfo = new JLabel("Total Antrean: 0 | Front: -");
        lblQueueInfo.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
        lblQueueInfo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblQueueInfo.setForeground(new Color(30, 64, 175));
        queuePanel.add(lblQueueInfo, BorderLayout.NORTH);

        queueModel = new DefaultTableModel(
                new String[]{"Urutan", "ID Tiket", "Pelanggan", "Perangkat", "Keluhan", "Prioritas"}, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblQueue = new JTable(queueModel);
        tblQueue.setRowHeight(22);
        queuePanel.add(new JScrollPane(tblQueue), BorderLayout.CENTER);

        JPanel queueBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        queueBtns.setBackground(Color.WHITE);
        JButton btnPeekQ = new JButton("Peek Front");
        JButton btnDequeue = new JButton("Dequeue & Selesaikan -> Stack");
        btnDequeue.setBackground(new Color(22, 163, 74));
        btnDequeue.setForeground(Color.WHITE);
        btnDequeue.setFocusPainted(false);

        btnPeekQ.addActionListener(e -> peekQueue());
        btnDequeue.addActionListener(e -> prosesDequeue());
        queueBtns.add(btnPeekQ);
        queueBtns.add(btnDequeue);
        queuePanel.add(queueBtns, BorderLayout.SOUTH);

        // Panel Stack (LIFO)
        JPanel stackPanel = new JPanel(new BorderLayout(5, 5));
        stackPanel.setBackground(Color.WHITE);
        stackPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(196, 181, 253)),
                "Riwayat Selesai - Stack (LIFO: Last-In First-Out)"
        ));

        lblStackInfo = new JLabel("Total Riwayat: 0 | Top: -");
        lblStackInfo.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
        lblStackInfo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblStackInfo.setForeground(new Color(109, 40, 217));
        stackPanel.add(lblStackInfo, BorderLayout.NORTH);

        stackModel = new DefaultTableModel(
                new String[]{"Posisi", "ID Tiket", "Pelanggan", "Perangkat", "Prioritas", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblStack = new JTable(stackModel);
        tblStack.setRowHeight(22);
        stackPanel.add(new JScrollPane(tblStack), BorderLayout.CENTER);

        JPanel stackBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        stackBtns.setBackground(Color.WHITE);
        JButton btnPeekS = new JButton("Peek Top");
        JButton btnUndo = new JButton("Pop / Undo ke Antrean");
        btnUndo.setBackground(new Color(217, 119, 6));
        btnUndo.setForeground(Color.WHITE);
        btnUndo.setFocusPainted(false);
        JButton btnClearS = new JButton("Clear Stack");

        btnPeekS.addActionListener(e -> peekStack());
        btnUndo.addActionListener(e -> undoStack());
        btnClearS.addActionListener(e -> clearStack());
        stackBtns.add(btnPeekS);
        stackBtns.add(btnUndo);
        stackBtns.add(btnClearS);
        stackPanel.add(stackBtns, BorderLayout.SOUTH);

        tablesPanel.add(queuePanel);
        tablesPanel.add(stackPanel);
        container.add(tablesPanel, BorderLayout.CENTER);
        return container;
    }

    private JPanel buatFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(226, 232, 240));
        footer.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        lblStatusBar = new JLabel("Siap menerima input tiket servis.");
        lblStatusBar.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JLabel wmFooter = new JLabel("Kelompok07 Shift01");
        wmFooter.setFont(new Font("Segoe UI", Font.BOLD, 12));
        wmFooter.setForeground(new Color(30, 41, 59));

        footer.add(lblStatusBar, BorderLayout.WEST);
        footer.add(wmFooter, BorderLayout.EAST);
        return footer;
    }

    private void tambahAntrean() {
        String nama = txtNama.getText().trim();
        String keluhan = txtKeluhan.getText().trim();
        if (nama.isEmpty() || keluhan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pelanggan dan keluhan wajib diisi!",
                    "Validasi Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = String.format("SRV-%03d", nomorUrut++);
        String perangkat = (String) comboPerangkat.getSelectedItem();
        String prioritas = rbUrgent.isSelected() ? "Urgent" : "Reguler";
        boolean member = cbMember.isSelected();

        TiketServis tiket = new TiketServis(id, nama, perangkat, keluhan, prioritas, member);
        antreanQueue.enqueue(tiket);
        lblStatusBar.setText("Enqueue: Tiket " + id + " (" + nama + ") masuk ke Queue.");
        resetForm();
        perbaruiTampilan();
    }

    private void prosesDequeue() {
        try {
            TiketServis tiket = antreanQueue.dequeue();
            tiket.setStatus("Selesai");
            riwayatStack.push(tiket);
            lblStatusBar.setText("Dequeue -> Push: Tiket " + tiket.getIdTiket() + " selesai dan masuk ke Stack.");
            perbaruiTampilan();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Queue Kosong", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void peekQueue() {
        try {
            TiketServis front = antreanQueue.peek();
            JOptionPane.showMessageDialog(this, front.getDetailFormat(),
                    "Antrean Terdepan (Front of Queue)", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Queue Kosong", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void undoStack() {
        try {
            TiketServis top = riwayatStack.pop();
            top.setStatus("Menunggu (Undo)");
            antreanQueue.enqueue(top);
            lblStatusBar.setText("Pop -> Enqueue: Tiket " + top.getIdTiket() + " dikembalikan ke antrean.");
            perbaruiTampilan();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Stack Kosong", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void peekStack() {
        try {
            TiketServis top = riwayatStack.peek();
            JOptionPane.showMessageDialog(this, top.getDetailFormat(),
                    "Riwayat Teratas (Top of Stack)", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Stack Kosong", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void clearStack() {
        if (riwayatStack.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Stack riwayat sudah kosong.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        riwayatStack.clear();
        lblStatusBar.setText("Seluruh riwayat pada Stack telah dibersihkan.");
        perbaruiTampilan();
    }

    private void resetForm() {
        txtNama.setText("");
        txtKeluhan.setText("");
        comboPerangkat.setSelectedIndex(0);
        rbReguler.setSelected(true);
        cbMember.setSelected(false);
        txtNama.requestFocus();
    }

    private void perbaruiTampilan() {
        String kategori = comboCariKategori == null ? "Semua Kategori" : (String) comboCariKategori.getSelectedItem();
        String namaCari = txtCariNama == null ? "" : txtCariNama.getText().trim().toLowerCase();
        queueModel.setRowCount(0);
        List<TiketServis> qList = antreanQueue.toList();
        for (int i = 0; i < qList.size(); i++) {
            TiketServis t = qList.get(i);
            if (!"Semua Kategori".equals(kategori) && !kategori.equals(t.getPerangkat())) continue;
            if (!t.getNamaPelanggan().toLowerCase().contains(namaCari)) continue;
            String labelUrut = (i == 0) ? "1 (FRONT)" : String.valueOf(i + 1);
            queueModel.addRow(new Object[]{
                    labelUrut,
                    t.getIdTiket(),
                    t.getNamaPelanggan() + (t.isMember() ? " *" : ""),
                    t.getPerangkat(),
                    t.getKeluhan(),
                    t.getPrioritas()
            });
        }
        String frontText = antreanQueue.isEmpty() ? "-" : antreanQueue.peek().getIdTiket();
        lblQueueInfo.setText("Total Antrean: " + antreanQueue.size() + " | Front: " + frontText);

        stackModel.setRowCount(0);
        List<TiketServis> sList = riwayatStack.toList();
        for (int i = 0; i < sList.size(); i++) {
            TiketServis t = sList.get(i);
            if (!"Semua Kategori".equals(kategori) && !kategori.equals(t.getPerangkat())) continue;
            if (!t.getNamaPelanggan().toLowerCase().contains(namaCari)) continue;
            String posisi = (i == 0) ? "TOP" : "Level " + (sList.size() - i);
            stackModel.addRow(new Object[]{
                    posisi,
                    t.getIdTiket(),
                    t.getNamaPelanggan() + (t.isMember() ? " *" : ""),
                    t.getPerangkat(),
                    t.getPrioritas(),
                    t.getStatus()
            });
        }
        String topText = riwayatStack.isEmpty() ? "-" : riwayatStack.peek().getIdTiket();
        lblStackInfo.setText("Total Riwayat: " + riwayatStack.size() + " | Top: " + topText);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new MainAplikasi().setVisible(true));
    }
}