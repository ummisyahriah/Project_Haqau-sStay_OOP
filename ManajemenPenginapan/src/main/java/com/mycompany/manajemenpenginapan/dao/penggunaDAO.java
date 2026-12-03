
package com.mycompany.manajemenpenginapan.dao;

import com.mycompany.manajemenpenginapan.config.databaseConnection;
import com.mycompany.manajemenpenginapan.model.*;
import java.sql.*;
import java.util.*;

public class penggunaDAO {

    public pengguna login(String username, String password) {

    String sql = "SELECT * FROM pengguna WHERE username = ? AND password = ?";

    Connection conn = databaseConnection.getConnection();

    // Pengecekan koneksi database
    if (conn == null) {
        System.out.println("Koneksi database gagal!");
        return null;
    }

    try (conn;
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, username);
        ps.setString(2, password);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String id = rs.getString("id_pengguna");
                String nama = rs.getString("nama");
                String user = rs.getString("username");
                String pass = rs.getString("password");
                String jabatan = rs.getString("jabatan");

                if (id.startsWith("admin")) {
                    return new admin(id, nama, user, pass);
                } else {
                    return new petugas(id, nama, user, pass, jabatan);
                }
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

    public List<pengguna> getAll() {
        List<pengguna> list = new ArrayList<>();
        String sql = "SELECT * FROM pengguna";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString("id_pengguna");
                String nama = rs.getString("nama");
                String username = rs.getString("username");
                String password = rs.getString("password");
                String jabatan = rs.getString("jabatan");

                if (id.startsWith("admin")) {
                    list.add(new admin(id, nama, username, password));
                } else {
                    list.add(new petugas(id, nama, username, password, jabatan));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(pengguna p) {
        String sql = "INSERT INTO pengguna "
                + "(id_pengguna, nama, username, password, jabatan) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getIdPengguna());
            ps.setString(2, p.getNama());
            ps.setString(3, p.getUsername());
            ps.setString(4, p.getPassword());

            if (p instanceof petugas) {
                ps.setString(5, ((petugas) p).getJabatan());
            } else {
                ps.setNull(5, Types.VARCHAR);
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(pengguna p) {
        String sql = "UPDATE pengguna SET nama=?, username=?, password=?, "
                + "jabatan=? WHERE id_pengguna=?";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getUsername());
            ps.setString(3, p.getPassword());

            if (p instanceof petugas) {
                ps.setString(4, ((petugas) p).getJabatan());
            } else {
                ps.setNull(4, Types.VARCHAR);
            }

            ps.setString(5, p.getIdPengguna());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM pengguna WHERE id_pengguna=?";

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
