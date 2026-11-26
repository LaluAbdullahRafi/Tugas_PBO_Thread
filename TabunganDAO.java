import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TabunganDAO {

    // CREATE + TRANSACTION (Insert dengan commit/rollback)
    public void tambahTransaksi(String keterangan, int nominal, String tipe) throws SQLException {
        String sql = "INSERT INTO tabungan (keterangan, nominal, tipe) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false); // Mulai transaksi
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, keterangan);
                ps.setInt(2, nominal);
                ps.setString(3, tipe);
                ps.executeUpdate();
                conn.commit(); // Simpan permanen jika sukses
            } catch (SQLException ex) {
                conn.rollback(); // Batalkan jika terjadi error
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    // READ (Ambil semua data + hitung saldo pakai ResultSet)
    public List<String> ambilRiwayat() throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, keterangan, nominal, tipe FROM tabungan ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String ket = rs.getString("keterangan");
                int nom = rs.getInt("nominal");
                String tipe = rs.getString("tipe");
                list.add("#" + id + " [" + tipe + "] " + ket + " : Rp " + nom);
            }
        }
        return list;
    }

    // UPDATE (Ubah nominal berdasarkan ID)
    public void updateNominal(int id, int nominalBaru) throws SQLException {
        String sql = "UPDATE tabungan SET nominal = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nominalBaru);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    // DELETE (Hapus data berdasarkan ID)
    public void hapusTransaksi(int id) throws SQLException {
        String sql = "DELETE FROM tabungan WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}