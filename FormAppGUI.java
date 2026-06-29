
// 1. IMPORT MAGIC: Bawa semua alat lukis Java Swing
import java.awt.*;
import javax.swing.*;

public class FormAppGUI {
    public static void main(String[] args) {

        // 2. MENCETAK KANVAS (JFrame)
        JFrame jendela = new JFrame("Aplikasi Register Guild");

        // 3. MENGATUR UKURAN JENDELA (Width x Height pixel)
        jendela.setSize(400, 250);

        // 4. KODE SAKTI ANTI ZOMBIE!
        // Kalau ini nggak diketik, pas jendela di-Close (X),
        // program masih diam-diam nyedot RAM di background!
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- KETIK DI SINI (Di atas setVisible) ---

        // A. Membuat Tulisan Statis (JLabel)
        JLabel lblNama = new JLabel("Masukkan Nama Anda:");
        JLabel lblLevel = new JLabel("Masukkan Level:");

        // B. Membuat Kolom Isian (JTextField) untuk diketik user
        // Angka 15 berarti kita menyiapkan kapasitas pandangan 15 karakter
        JTextField txtNama = new JTextField(15);
        JTextField txtLevel = new JTextField(15);

        // C. Membuat Tombol Eksekusi (JButton)
        JButton btnSubmit = new JButton("Daftar Sekarang!");

        // --- KETIK DI BAWAH jendela.add(panelForm) ---

        // Menambahkan Listener (Telinga) ke tombol
        // e -> { ... } adalah cara instan menulis fungsi Override di Java modern!
        btnSubmit.addActionListener(e -> {

            // 1. MENARIK DATA: Menyedot teks yang diketik user di form
            String namaUser = txtNama.getText();
            String levelUser = txtLevel.getText();

            // 2. MUNCULKAN POP-UP MESSAGE! (Dialog Box)
            // Parameter null = Pop-up akan muncul di tengah layar monitor
            JOptionPane.showMessageDialog(null,
                    "SELAMAT! Pendaftaran Sukses!\n" +
                            "Nama Pahlawan : " + namaUser + "\n" +
                            "Level Anda    : " + levelUser);

            // 3. MEMBERSIHKAN KOLOM (Mengosongkan form otomatis setelah sukses)
            txtNama.setText("");
            txtLevel.setText("");

        });
        // Ingat! Baris jendela.setVisible(true); HARUS TETAP ADA DI PALING BAWAH.

        // 1. Bikin Kardus Penampung (JPanel)
        JPanel panelForm = new JPanel();

        // 2. Set Pola Susunan: GridLayout(Baris, Kolom)
        // Kita butuh 3 baris ke bawah, dan 2 kolom ke kanan.
        panelForm.setLayout(new GridLayout(3, 2, 10, 10)); // 10 = spasi/jarak gap

        // 3. Masukkan komponen ke dalam Kardus SATU PER SATU urut dari kiri atas!
        panelForm.add(lblNama); // Baris 1, Kolom 1
        panelForm.add(txtNama); // Baris 1, Kolom 2

        panelForm.add(lblLevel); // Baris 2, Kolom 1
        panelForm.add(txtLevel); // Baris 2, Kolom 2

        panelForm.add(new JLabel("")); // Baris 3, Kolom 1 (Dikosongkan biar rapi)
        panelForm.add(btnSubmit); // Baris 3, Kolom 2

        // 4. Terakhir, tempel Kardus (Panel) yang udah dirakit ke Jendela Utama!
        jendela.add(panelForm);

        // 5. MUNCULKAN JENDELANYA! (Wajib ditaruh paling bawah nanti)
        jendela.setVisible(true);
    }
}