import javax.swing.*;
import java.awt.*;

public class CelengankuFrame extends JFrame {
    protected JTextField txtKeterangan, txtNominal, txtIdTarget;
    protected JButton btnSimpan, btnMuat, btnUpdate, btnHapus;
    protected JLabel lblStatus;
    protected JTextArea areaRiwayat;

    public CelengankuFrame() {
        setTitle("Celenganku - Thread & JDBC");
        setSize(440, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8)); // Layout 1: BorderLayout

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6)); // Layout 2: FlowLayout
        txtKeterangan = new JTextField(12);
        txtNominal = new JTextField(8);
        btnSimpan = new JButton("Simpan");
        btnMuat = new JButton("Muat Data");

        panelForm.add(new JLabel("Ket:"));
        panelForm.add(txtKeterangan);
        panelForm.add(new JLabel("Rp:"));
        panelForm.add(txtNominal);
        panelForm.add(btnSimpan);
        panelForm.add(btnMuat);

        areaRiwayat = new JTextArea(10, 35);
        areaRiwayat.setEditable(false);

        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        txtIdTarget = new JTextField(5);
        btnUpdate = new JButton("Update ID");
        btnHapus = new JButton("Hapus ID");
        lblStatus = new JLabel("Status: Siap");

        panelBawah.add(new JLabel("ID:"));
        panelBawah.add(txtIdTarget);
        panelBawah.add(btnUpdate);
        panelBawah.add(btnHapus);
        panelBawah.add(lblStatus);

        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(areaRiwayat), BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);
    }
}