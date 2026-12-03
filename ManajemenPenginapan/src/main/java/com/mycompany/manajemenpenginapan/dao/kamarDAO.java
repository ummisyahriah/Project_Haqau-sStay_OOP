
package com.mycompany.manajemenpenginapan.dao;

import com.mycompany.manajemenpenginapan.config.databaseConnection;
import com.mycompany.manajemenpenginapan.model.*;
import java.sql.*;
import java.util.*;

public class kamarDAO {

    private kamar buatObjek(ResultSet rs) throws SQLException {
        String id = rs.getString("id_kamar");
        String nomor = rs.getString("nomor_kamar");
        String tipe = rs.getString("tipe_kamar");
        int harga = rs.getInt("harga_per_hari");
        int kapasitas = rs.getInt("kapasitas");
        String status = rs.getString("status_kamar");
        String fasilitas = rs.getString("fasilitas");
        String bed = rs.getString("tipe_bed");

        if ("Deluxe".equalsIgnoreCase(tipe)) {
            return new kamarDeluxe(
                id, nomor, harga, kapasitas, status,
                fasilitas, bed, rs.getString("layanan_tambahan")
            );
        }

        return new kamarStandard(
            id, nomor, harga, kapasitas, status,
            fasilitas, bed
        );
    }

    public List<kamar> getAll() {
        List<kamar> list = new ArrayList<>();
        String sql = "SELECT * FROM kamar ORDER BY nomor_kamar";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(buatObjek(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public kamar getById(String id) {
        String sql = "SELECT * FROM kamar WHERE id_kamar=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatObjek(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int getJumlahTersedia() {
        String sql = "SELECT COUNT(*) FROM kamar WHERE status_kamar='Tersedia'";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean insert(kamar k) {
        String sql = "INSERT INTO kamar "
                + "(id_kamar, nomor_kamar, tipe_kamar, harga_per_hari, "
                + "kapasitas, status_kamar, fasilitas, tipe_bed, layanan_tambahan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            isiParameter(ps, k);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(kamar k) {
        String sql = "UPDATE kamar SET nomor_kamar=?, tipe_kamar=?, "
                + "harga_per_hari=?, kapasitas=?, status_kamar=?, "
                + "fasilitas=?, tipe_bed=?, layanan_tambahan=? "
                + "WHERE id_kamar=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getNomorKamar());
            ps.setString(2, k.getTipeKamar());
            ps.setInt(3, k.getHargaPerHari());
            ps.setInt(4, k.getKapasitas());
            ps.setString(5, k.getStatusKamar());

            isiFasilitas(ps, k, 6);
            ps.setString(9, k.getIdKamar());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void isiParameter(PreparedStatement ps, kamar k)
            throws SQLException {

        ps.setString(1, k.getIdKamar());
        ps.setString(2, k.getNomorKamar());
        ps.setString(3, k.getTipeKamar());
        ps.setInt(4, k.getHargaPerHari());
        ps.setInt(5, k.getKapasitas());
        ps.setString(6, k.getStatusKamar());

        isiFasilitas(ps, k, 7);
    }

    private void isiFasilitas(PreparedStatement ps, kamar k, int awal)
            throws SQLException {

        if (k instanceof kamarDeluxe) {
            kamarDeluxe d = (kamarDeluxe) k;
            ps.setString(awal, d.getFasilitas());
            ps.setString(awal + 1, d.getTipeBed());
            ps.setString(awal + 2, d.getLayananTambahan());
        } else if (k instanceof kamarStandard) {
            kamarStandard s = (kamarStandard) k;
            ps.setString(awal, s.getFasilitas());
            ps.setString(awal + 1, s.getTipeBed());
            ps.setNull(awal + 2, Types.VARCHAR);
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM kamar WHERE id_kamar=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
