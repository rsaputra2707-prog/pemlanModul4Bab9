import javax.swing.*;

public class DataMahasiswa extends JFrame {

    JTextArea hasil;

    public DataMahasiswa(String nama,
                          String tgl,
                          String noDaftar,
                          String telp,
                          String alamat,
                          String email) {

        setTitle("Data Mahasiswa");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(null);

        hasil = new JTextArea();

        hasil.setBounds(30, 30, 320, 220);

        hasil.setText(
                "Nama           : " + nama +
                "\nTanggal Lahir : " + tgl +
                "\nNo. Pendaftaran : " + noDaftar +
                "\nNo. Telp      : " + telp +
                "\nAlamat        : " + alamat +
                "\nE-mail        : " + email
        );

        hasil.setEditable(false);

        add(hasil);

        setVisible(true);
    }
}