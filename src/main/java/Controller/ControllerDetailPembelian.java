package Controller;

import Koneksi.koneksi;
import Model.ModelDetailPembelian;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerDetailPembelian {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelDetailPembelian detail) {

        try {

            String sql = "INSERT INTO detail_pembelian(no_beli,kode_barang,jml_beli) VALUES('"
                    + detail.getNo_beli() + "','"
                    + detail.getKode_barang() + "',"
                    + detail.getJml_beli() + ")";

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

    public void edit(ModelDetailPembelian detail) {

        try {

            String sql = "UPDATE detail_pembelian SET "
                    + "jml_beli=" + detail.getJml_beli() + " "
                    + "WHERE no_beli='" + detail.getNo_beli() + "' "
                    + "AND kode_barang='" + detail.getKode_barang() + "'";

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

public void hapus(String no_beli, String kode_barang) {

    try {

        String sql = "DELETE FROM detail_pembelian "
                + "WHERE no_beli='" + no_beli + "' "
                + "AND kode_barang='" + kode_barang + "'";

        int hasil = cn.createStatement().executeUpdate(sql);

        JOptionPane.showMessageDialog(
                null,
                "Baris terhapus : " + hasil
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

            String sql = "SELECT * FROM detail_pembelian";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("no_beli"),
                    rs.getString("kode_barang"),
                    rs.getInt("jml_beli")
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

    public ResultSet getDetailPembelian() {

        try {

            String sql = "SELECT no_beli, kode_barang FROM detail_pembelian";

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