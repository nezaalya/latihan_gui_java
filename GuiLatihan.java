import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GuiLatihan {

    public static void main(String[] args) {
        // Semua GUI Swing sebaiknya dijalankan di Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                buatGui();
            }
        });
    }

    private static void buatGui() {
        // ===== 1. TOP-LEVEL CONTAINER =====
        JFrame frame = new JFrame("Latihan GUI Java - Swing");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setSize(450, 420);
        frame.setLocationRelativeTo(null); // tampil di tengah layar

        // ===== LAYOUT 1: BorderLayout (untuk frame) =====
        frame.setLayout(new BorderLayout(10, 10));

        // ===== ATOMIC COMPONENT: judul =====
        JLabel judul = new JLabel("Form Biodata Mahasiswa", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 20));
        judul.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        frame.add(judul, BorderLayout.NORTH);

        // ===== 2. INTERMEDIATE CONTAINER: JPanel form =====
        // ===== LAYOUT 2: GridLayout (4 baris, 2 kolom) =====
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel lblNama = new JLabel("Nama:");
        JTextField txtNama = new JTextField();

        JLabel lblNim = new JLabel("NIM:");
        JTextField txtNim = new JTextField();

        JLabel lblJurusan = new JLabel("Program Studi:");
        String[] daftarJurusan = {"Informatika", "Sipil", "Elektro", "Mesin"};
        JComboBox<String> cmbJurusan = new JComboBox<String>(daftarJurusan);

        JLabel lblStatus = new JLabel("Status:");
        JCheckBox chkAktif = new JCheckBox("Mahasiswa aktif");

        panelForm.add(lblNama);
        panelForm.add(txtNama);
        panelForm.add(lblNim);
        panelForm.add(txtNim);
        panelForm.add(lblJurusan);
        panelForm.add(cmbJurusan);
        panelForm.add(lblStatus);
        panelForm.add(chkAktif);

        frame.add(panelForm, BorderLayout.CENTER);

        // ===== Panel bawah: tombol + hasil =====
        JPanel panelBawah = new JPanel(new BorderLayout(5, 5));
        panelBawah.setBorder(BorderFactory.createEmptyBorder(0, 20, 15, 20));

        // ===== LAYOUT 3: FlowLayout (untuk tombol) =====
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JButton btnTampilkan = new JButton("Tampilkan");
        JButton btnReset = new JButton("Reset");
        panelTombol.add(btnTampilkan);
        panelTombol.add(btnReset);

        // Area hasil di dalam JScrollPane (intermediate container juga)
        JTextArea areaHasil = new JTextArea(5, 20);
        areaHasil.setEditable(false);
        areaHasil.setText("Hasil akan tampil di sini...");
        JScrollPane scrollHasil = new JScrollPane(areaHasil);

        panelBawah.add(panelTombol, BorderLayout.NORTH);
        panelBawah.add(scrollHasil, BorderLayout.CENTER);
        frame.add(panelBawah, BorderLayout.SOUTH);

        // ===== 5. EVENT LISTENER =====

        // (a) ActionListener = EVENT LISTENER INTERFACE -> override actionPerformed
        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nama = txtNama.getText().trim();
                String nim = txtNim.getText().trim();

                if (nama.isEmpty() || nim.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Nama dan NIM tidak boleh kosong!",
                            "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String status = chkAktif.isSelected() ? "Aktif" : "Tidak aktif";
                areaHasil.setText(
                        "Nama           : " + nama + "\n" +
                        "NIM            : " + nim + "\n" +
                        "Program Studi  : " + cmbJurusan.getSelectedItem() + "\n" +
                        "Status         : " + status);
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNama.setText("");
                txtNim.setText("");
                cmbJurusan.setSelectedIndex(0);
                chkAktif.setSelected(false);
                areaHasil.setText("Hasil akan tampil di sini...");
            }
        });

        // (b) MouseAdapter = EVENT ADAPTER CLASS -> cukup override method yang dibutuhkan
        btnTampilkan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnTampilkan.setBackground(Color.CYAN);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnTampilkan.setBackground(null);
            }
        });

        // (c) WindowAdapter -> konfirmasi sebelum menutup jendela
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int pilihan = JOptionPane.showConfirmDialog(frame,
                        "Yakin ingin keluar?", "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);
                if (pilihan == JOptionPane.YES_OPTION) {
                    frame.dispose();
                    System.exit(0);
                }
            }
        });

        frame.setVisible(true);
    }
}