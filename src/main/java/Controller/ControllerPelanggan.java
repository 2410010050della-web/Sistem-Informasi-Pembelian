package Controller;

import Koneksi.koneksi;
import Model.ModelPelanggan;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPelanggan {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPelanggan pelanggan) {

        try {

            String sql = "INSERT INTO pelanggan(id_pelanggan,nama,alamat,telp) VALUES('"
                    + pelanggan.getId_pelanggan() + "','"
                    + pelanggan.getNama() + "','"
                    + pelanggan.getAlamat() + "','"
                    + pelanggan.getTelp() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void edit(ModelPelanggan pelanggan) {

        try {

            String sql = "UPDATE pelanggan SET "
                    + "nama='" + pelanggan.getNama() + "', "
                    + "alamat='" + pelanggan.getAlamat() + "', "
                    + "telp='" + pelanggan.getTelp() + "' "
                    + "WHERE id_pelanggan='" + pelanggan.getId_pelanggan() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil diubah"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void hapus(String id_pelanggan) {

        try {

            String sql = "DELETE FROM pelanggan "
                    + "WHERE id_pelanggan='" + id_pelanggan + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil dihapus"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM pelanggan";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_pelanggan"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telp")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public ResultSet getPelanggan() {

        try {

            String sql = "SELECT id_pelanggan, nama FROM pelanggan";

            return cn.createStatement().executeQuery(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }

        return null;
    }
}