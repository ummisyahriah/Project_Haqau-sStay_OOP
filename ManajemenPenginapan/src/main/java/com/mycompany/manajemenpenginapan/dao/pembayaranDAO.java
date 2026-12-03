
package com.mycompany.manajemenpenginapan.dao;

import com.mycompany.manajemenpenginapan.config.databaseConnection;
import com.mycompany.manajemenpenginapan.model.pembayaran;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class pembayaranDAO {

    public List<pembayaran> getAll() {
        List<pembayaran> list = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran ORDER BY tanggal_pembayaran DESC";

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

    public pembayaran getById(String id) {
        String sql = "SELECT * FROM pembayaran WHERE id_pembayaran=?";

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

    private pembayaran buatObjek(ResultSet rs) throws SQLException {
        return new pembayaran(
            rs.getString("id_pembayaran"),
            rs.getString("id_reservasi"),
            LocalDate.parse(rs.getString("tanggal_pembayaran")),
            rs.getString("metode_pembayaran"),
            rs.getInt("jumlah_bayar"),
            rs.getString("status_pembayaran")
        );
    }

    public boolean insert(pembayaran p) {
        String sql = "INSERT INTO pembayaran "
                + "(id_pembayaran, id_reservasi, tanggal_pembayaran, "
                + "metode_pembayaran, jumlah_bayar, status_pembayaran) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            isiParameter(ps, p);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(pembayaran p) {
        String sql = "UPDATE pembayaran SET id_reservasi=?, "
                + "tanggal_pembayaran=?, metode_pembayaran=?, "
                + "jumlah_bayar=?, status_pembayaran=? "
                + "WHERE id_pembayaran=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getIdReservasi());
            ps.setString(2, p.getTanggalPembayaran().toString());
            ps.setString(3, p.getMetodePembayaran());
            ps.setInt(4, p.getJumlahBayar());
            ps.setString(5, p.getStatusPembayaran());
            ps.setString(6, p.getIdPembayaran());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void isiParameter(PreparedStatement ps, pembayaran p)
            throws SQLException {

        ps.setString(1, p.getIdPembayaran());
        ps.setString(2, p.getIdReservasi());
        ps.setString(3, p.getTanggalPembayaran().toString());
        ps.setString(4, p.getMetodePembayaran());
        ps.setInt(5, p.getJumlahBayar());
        ps.setString(6, p.getStatusPembayaran());
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM pembayaran WHERE id_pembayaran=?";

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
