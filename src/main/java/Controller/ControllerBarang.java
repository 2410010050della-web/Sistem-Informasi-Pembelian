package Controller;

//import
import Koneksi.koneksi;
import Model.ModelBarang;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Della
 */
public class ControllerBarang {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelBarang barang) {

        try {

            String sql = "INSERT INTO barang(kode_barang,nama_barang,satuan) VALUES('"
                    + barang.getKode_barang() + "','"
                    + barang.getNama_barang() + "','"
                    + barang.getSatuan() + "')";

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

    public void edit(ModelBarang barang) {

        try {

            String sql = "UPDATE barang SET "
                    + "nama_barang='" + barang.getNama_barang() + "', "
                    + "satuan='" + barang.getSatuan() + "' "
                    + "WHERE kode_barang='" + barang.getKode_barang() + "'";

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

    public void hapus(String kode_barang) {

        try {

            String sql = "DELETE FROM barang "
                    + "WHERE kode_barang='" + kode_barang + "'";

            cn.createStatement().executeUpdate(sql);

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

            String sql = "SELECT * FROM barang";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("kode_barang"),
                    rs.getString("nama_barang"),
                    rs.getString("satuan")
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

    public ResultSet getBarang() {

        try {

            String sql = "SELECT kode_barang, nama_barang FROM barang";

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