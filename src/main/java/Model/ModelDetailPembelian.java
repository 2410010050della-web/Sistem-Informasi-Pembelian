/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Della
 */
public class ModelDetailPembelian {
    
    private String no_beli;
    private String kode_barang;
    private int jml_beli;
    
    public String getNo_beli(){
        return no_beli;
    }
    
    public String getKode_barang(){
        return kode_barang;
    }
    
    public int getJml_beli(){
        return jml_beli;
    }
    
    public void setNo_beli(String no_beli){
        this.no_beli = no_beli;
    }
    
     public void setKode_barang(String kode_barang){
        this.kode_barang = kode_barang;
    }
     
      public void setJml_beli(int jml_beli){
        this.jml_beli = jml_beli;
    }

}
