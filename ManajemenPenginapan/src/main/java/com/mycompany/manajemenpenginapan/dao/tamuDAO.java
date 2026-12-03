
package com.mycompany.manajemenpenginapan.dao;

import com.mycompany.manajemenpenginapan.config.databaseConnection;
import com.mycompany.manajemenpenginapan.model.tamu;
import java.sql.*;
import java.util.*;

public class tamuDAO {

    public List<tamu> getAll() {
        List<tamu> list = new ArrayList<>();
        String sql = "SELECT * FROM tamu ORDER BY nama_tamu";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new tamu(
                    rs.getString("id_tamu"),
                    rs.getString("nama_tamu"),
                    rs.getString("no_hp"),
                    rs.getString("alamat")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public tamu getById(String id) {
        String sql = "SELECT * FROM tamu WHERE id_tamu=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new tamu(
                        rs.getString("id_tamu"),
                        rs.getString("nama_tamu"),
                        rs.getString("no_hp"),
                        rs.getString("alamat")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(tamu t) {
        String sql = "INSERT INTO tamu (id_tamu, nama_tamu, no_hp, alamat) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getIdTamu());
            ps.setString(2, t.getNamaTamu());
            ps.setString(3, t.getNoHp());
            ps.setString(4, t.getAlamat());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(tamu t) {
        String sql = "UPDATE tamu SET nama_tamu=?, no_hp=?, alamat=? "
                + "WHERE id_tamu=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getNamaTamu());
            ps.setString(2, t.getNoHp());
            ps.setString(3, t.getAlamat());
            ps.setString(4, t.getIdTamu());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM tamu WHERE id_tamu=?";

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
