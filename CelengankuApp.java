import javax.swing.*;
import java.util.List;

public class CelengankuApp extends CelengankuFrame {
    private final TabunganDAO dao = new TabunganDAO();

    public CelengankuApp() {
        btnSimpan.addActionListener(e -> simpanDataAsync());
        btnMuat.addActionListener(e -> muatDataAsync());
        btnUpdate.addActionListener(e -> updateDataAsync());
        btnHapus.addActionListener(e -> hapusDataAsync());
    }

    private void setLoading(boolean loading, String pesan) {
        btnSimpan.setEnabled(!loading);
        btnMuat.setEnabled(!loading);
        btnUpdate.setEnabled(!loading);
        btnHapus.setEnabled(!loading);
        lblStatus.setText(pesan);
    }

    private void simpanDataAsync() {
        String ket = txtKeterangan.getText().trim();
        int nominal;
        try {
            nominal = Integer.parseInt(txtNominal.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nominal harus berupa angka!");
            return;
        }

        // 1. Click handler -> disable button -> show label "Saving..."
        setLoading(true, "Saving...");

        // 2. DB on a thread
        new Thread(() -> {
            try {
                dao.tambahTransaksi(ket.isEmpty() ? "Tabungan" : ket, nominal, "SETOR");
                List<String> data = dao.ambilRiwayat();

                // 3. invokeLater -> UI/GUI
                SwingUtilities.invokeLater(() -> {
                    tampilkanList(data);
                    txtKeterangan.setText("");
                    txtNominal.setText("");
                    setLoading(false, "Tersimpan!");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setLoading(false, "Error!");
                    JOptionPane.showMessageDialog(this, "Gagal simpan: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void muatDataAsync() {
        setLoading(true, "Loading...");
        new Thread(() -> {
            try {
                List<String> data = dao.ambilRiwayat();
                SwingUtilities.invokeLater(() -> {
                    tampilkanList(data);
                    setLoading(false, "Siap");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setLoading(false, "Error!");
                    JOptionPane.showMessageDialog(this, "Gagal muat: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void updateDataAsync() {
        try {
            int id = Integer.parseInt(txtIdTarget.getText().trim());
            int nomBaru = Integer.parseInt(txtNominal.getText().trim());
            setLoading(true, "Saving...");

            new Thread(() -> {
                try {
                    dao.updateNominal(id, nomBaru);
                    List<String> data = dao.ambilRiwayat();
                    SwingUtilities.invokeLater(() -> {
                        tampilkanList(data);
                        setLoading(false, "Updated!");
                    });
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        setLoading(false, "Error!");
                        JOptionPane.showMessageDialog(this, "Gagal update: " + ex.getMessage());
                    });
                }
            }).start();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Isi ID dan Nominal baru dengan angka!");
        }
    }

    private void hapusDataAsync() {
        try {
            int id = Integer.parseInt(txtIdTarget.getText().trim());
            setLoading(true, "Saving...");

            new Thread(() -> {
                try {
                    dao.hapusTransaksi(id);
                    List<String> data = dao.ambilRiwayat();
                    SwingUtilities.invokeLater(() -> {
                        tampilkanList(data);
                        setLoading(false, "Deleted!");
                    });
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        setLoading(false, "Error!");
                        JOptionPane.showMessageDialog(this, "Gagal hapus: " + ex.getMessage());
                    });
                }
            }).start();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Isi ID yang ingin dihapus!");
        }
    }

    private void tampilkanList(List<String> data) {
        StringBuilder sb = new StringBuilder();
        for (String item : data) {
            sb.append(item).append("\n");
        }
        areaRiwayat.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CelengankuApp().setVisible(true));
    }
}