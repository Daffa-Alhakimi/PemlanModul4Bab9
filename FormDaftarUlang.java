import javax.swing.*;
import java.awt.event.*;

public class FormDaftarUlang extends JFrame {

    JLabel lbnama, lblahir, lbdaftar, lbtelp, lbalamat, lbemail;
    JTextField tfnama, tflahir, tfdaftar, tftelp, tfemail;
    JTextArea taalamat;
    JButton submit;

    public FormDaftarUlang() {

        setTitle("Form Daftar Ulang Mahasiswa");
        setSize(500, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lbnama = new JLabel("Nama Lengkap");
        lblahir = new JLabel("Tanggal Lahir");
        lbdaftar = new JLabel("Nomor Pendaftaran");
        lbtelp = new JLabel("No. Telp");
        lbalamat = new JLabel("Alamat");
        lbemail = new JLabel("E-mail");

        tfnama = new JTextField();
        tflahir = new JTextField();
        tfdaftar = new JTextField();
        tftelp = new JTextField();
        tfemail = new JTextField();

        taalamat = new JTextArea();

        submit = new JButton("Submit");

        add(lbnama);
        add(lblahir);
        add(lbdaftar);
        add(lbtelp);
        add(lbalamat);
        add(lbemail);

        add(tfnama);
        add(tflahir);
        add(tfdaftar);
        add(tftelp);
        add(tfemail);

        add(taalamat);

        add(submit);

        lbnama.setBounds(30, 30, 150, 25);
        tfnama.setBounds(180, 30, 250, 25);

        lblahir.setBounds(30, 70, 150, 25);
        tflahir.setBounds(180, 70, 250, 25);

        lbdaftar.setBounds(30, 110, 150, 25);
        tfdaftar.setBounds(180, 110, 250, 25);

        lbtelp.setBounds(30, 150, 150, 25);
        tftelp.setBounds(180, 150, 250, 25);

        lbalamat.setBounds(30, 190, 150, 25);
        taalamat.setBounds(180, 190, 250, 80);

        lbemail.setBounds(30, 290, 150, 25);
        tfemail.setBounds(180, 290, 250, 25);

        submit.setBounds(180, 340, 100, 30);

        submit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (tfnama.getText().isEmpty() ||
                        tflahir.getText().isEmpty() ||
                        tfdaftar.getText().isEmpty() ||
                        tftelp.getText().isEmpty() ||
                        taalamat.getText().isEmpty() ||
                        tfemail.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null,
                            "Semua kolom harus diisi!");

                } else {

                    int pilih = JOptionPane.showConfirmDialog(null,
                            "Apakah anda yakin data yang Anda isi sudah benar?",
                            "Konfirmasi",
                            JOptionPane.OK_CANCEL_OPTION);

                    if (pilih == JOptionPane.OK_OPTION) {

                        JFrame hasil = new JFrame("Data Mahasiswa");

                        hasil.setSize(400, 350);
                        hasil.setLayout(null);

                        JTextArea output = new JTextArea();

                        output.setText(
                                "Nama               : " + tfnama.getText() + "\n" +
                                "Tanggal Lahir      : " + tflahir.getText() + "\n" +
                                "No. Pendaftaran    : " + tfdaftar.getText() + "\n" +
                                "No. Telp           : " + tftelp.getText() + "\n" +
                                "Alamat             : " + taalamat.getText() + "\n" +
                                "E-mail             : " + tfemail.getText()
                        );

                        output.setEditable(false);

                        hasil.add(output);

                        output.setBounds(20, 20, 340, 220);

                        hasil.setVisible(true);
                    }
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {

        new FormDaftarUlang();

    }
}