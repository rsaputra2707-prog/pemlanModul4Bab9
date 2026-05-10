import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormPendaftaran extends JFrame implements ActionListener {

    JLabel lblNama, lblTgl, lblNoDaftar, lblTelp, lblAlamat, lblEmail;
    JTextField tfNama, tfTgl, tfNoDaftar, tfTelp, tfEmail;
    JTextArea taAlamat;
    JButton btnSubmit;

    public FormPendaftaran() {

        setTitle("Form Daftar Ulang Mahasiswa");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        lblNama = new JLabel("Nama Lengkap");
        lblTgl = new JLabel("Tanggal Lahir");
        lblNoDaftar = new JLabel("Nomor Pendaftaran");
        lblTelp = new JLabel("No. Telp");
        lblAlamat = new JLabel("Alamat");
        lblEmail = new JLabel("E-mail");

        tfNama = new JTextField();
        tfTgl = new JTextField();
        tfNoDaftar = new JTextField();
        tfTelp = new JTextField();
        tfEmail = new JTextField();

        taAlamat = new JTextArea();

        btnSubmit = new JButton("Submit");

        lblNama.setBounds(50, 40, 150, 25);
        tfNama.setBounds(220, 40, 200, 25);

        lblTgl.setBounds(50, 80, 150, 25);
        tfTgl.setBounds(220, 80, 200, 25);

        lblNoDaftar.setBounds(50, 120, 150, 25);
        tfNoDaftar.setBounds(220, 120, 200, 25);

        lblTelp.setBounds(50, 160, 150, 25);
        tfTelp.setBounds(220, 160, 200, 25);

        lblAlamat.setBounds(50, 200, 150, 25);
        taAlamat.setBounds(220, 200, 200, 60);

        lblEmail.setBounds(50, 280, 150, 25);
        tfEmail.setBounds(220, 280, 200, 25);

        btnSubmit.setBounds(320, 330, 100, 30);

        add(lblNama);
        add(tfNama);

        add(lblTgl);
        add(tfTgl);

        add(lblNoDaftar);
        add(tfNoDaftar);

        add(lblTelp);
        add(tfTelp);

        add(lblAlamat);
        add(taAlamat);

        add(lblEmail);
        add(tfEmail);

        add(btnSubmit);

        btnSubmit.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (tfNama.getText().isEmpty() ||
            tfTgl.getText().isEmpty() ||
            tfNoDaftar.getText().isEmpty() ||
            tfTelp.getText().isEmpty() ||
            taAlamat.getText().isEmpty() ||
            tfEmail.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Semua kolom harus diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

        } else {

            int pilih = JOptionPane.showConfirmDialog(
                    this,
                    "Apakah anda yakin data yang Anda isi sudah benar?",
                    "Konfirmasi",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (pilih == JOptionPane.OK_OPTION) {

                new DataMahasiswa(
                        tfNama.getText(),
                        tfTgl.getText(),
                        tfNoDaftar.getText(),
                        tfTelp.getText(),
                        taAlamat.getText(),
                        tfEmail.getText()
                );
            }
        }
    }

    public static void main(String[] args) {
        new FormPendaftaran();
    }
}