package Controller;

import Koneksi.koneksi;
import Model.ModelPembelian;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPembelian {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPembelian pembelian) {

        try {

            String sql = "INSERT INTO pembelian(no_beli,tgl_beli,id_pelanggan) VALUES('"
                    + pembelian.getNo_beli() + "','"
                    + pembelian.getTgl_beli() + "','"
                    + pembelian.getId_pelanggan() + "')";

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

    public void edit(ModelPembelian pembelian) {

        try {

            String sql = "UPDATE pembelian SET "
                    + "tgl_beli='" + pembelian.getTgl_beli() + "', "
                    + "id_pelanggan='" + pembelian.getId_pelanggan() + "' "
                    + "WHERE no_beli='" + pembelian.getNo_beli() + "'";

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

    public void hapus(String no_beli) {

        try {

            String sql = "DELETE FROM pembelian "
                    + "WHERE no_beli='" + no_beli + "'";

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

            String sql = "SELECT * FROM pembelian";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("no_beli"),
                    rs.getDate("tgl_beli"),
                    rs.getString("id_pelanggan")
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

    public ResultSet getPembelian() {

        try {

            String sql = "SELECT no_beli FROM pembelian";

            return cn.createStatement().executeQuery(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }

        return null;
    }
    
    public ResultSet getBarang() {

    try {

        String sql =
                "SELECT kode_barang,nama_barang "
                + "FROM barang";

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