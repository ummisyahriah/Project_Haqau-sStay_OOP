
package com.mycompany.manajemenpenginapan.dao;

import com.mycompany.manajemenpenginapan.config.databaseConnection;
import com.mycompany.manajemenpenginapan.model.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class reservasiDAO {

    private reservasi buatObjek(ResultSet rs) throws SQLException {
        tamuDAO tamuDAO = new tamuDAO();
        kamarDAO kamarDAO = new kamarDAO();

        tamu t = tamuDAO.getById(rs.getString("id_tamu"));
        kamar k = kamarDAO.getById(rs.getString("id_kamar"));

        if (t == null || k == null) {
            return null;
        }

        reservasi r = new reservasi(
            rs.getString("id_reservasi"),
            t,
            k,
            LocalDate.parse(rs.getString("tanggal_checkin")),
            LocalDate.parse(rs.getString("tanggal_checkout")),
            rs.getInt("jumlah_tamu")
        );

        r.setTotalHarga(rs.getInt("total_harga"));
        r.setStatusReservasi(rs.getString("status_reservasi"));

        return r;
    }

    public List<reservasi> getAll() {
        List<reservasi> list = new ArrayList<>();
        String sql = "SELECT * FROM reservasi ORDER BY rowid DESC";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reservasi r = buatObjek(rs);
                if (r != null) {
                    list.add(r);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<reservasi> getReservasiTerbaru(int batas) {
        List<reservasi> list = new ArrayList<>();
        String sql = "SELECT * FROM reservasi ORDER BY rowid DESC LIMIT ?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, batas);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    reservasi r = buatObjek(rs);
                    if (r != null) {
                        list.add(r);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getJumlahReservasi() {
        String sql = "SELECT COUNT(*) FROM reservasi";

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

    public boolean insert(reservasi r) {
        String sql = "INSERT INTO reservasi "
                + "(id_reservasi, id_tamu, id_kamar, tanggal_checkin, "
                + "tanggal_checkout, jumlah_tamu, total_harga, status_reservasi) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getIdReservasi());
            ps.setString(2, r.getTamu().getIdTamu());
            ps.setString(3, r.getKamar().getIdKamar());
            ps.setString(4, r.getTanggalCheckin().toString());
            ps.setString(5, r.getTanggalCheckout().toString());
            ps.setInt(6, r.getJumlahTamu());
            ps.setInt(7, r.getTotalHarga());
            ps.setString(8, r.getStatusReservasi());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(reservasi r) {
        String sql = "UPDATE reservasi SET id_tamu=?, id_kamar=?, "
                + "tanggal_checkin=?, tanggal_checkout=?, jumlah_tamu=?, "
                + "total_harga=?, status_reservasi=? WHERE id_reservasi=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getTamu().getIdTamu());
            ps.setString(2, r.getKamar().getIdKamar());
            ps.setString(3, r.getTanggalCheckin().toString());
            ps.setString(4, r.getTanggalCheckout().toString());
            ps.setInt(5, r.getJumlahTamu());
            ps.setInt(6, r.getTotalHarga());
            ps.setString(7, r.getStatusReservasi());
            ps.setString(8, r.getIdReservasi());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM reservasi WHERE id_reservasi=?";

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
