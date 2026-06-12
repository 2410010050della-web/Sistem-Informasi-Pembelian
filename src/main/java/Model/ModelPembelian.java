/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author della
 */
public class ModelPembelian {
    
    private String no_beli;
    private Date tgl_beli;
    private String id_pelanggan;
    
    public String getNo_beli(){
        return no_beli;
    }
    
    public Date getTgl_beli(){
        return tgl_beli;
    }
    
    public String getId_pelanggan(){
        return id_pelanggan;
    }
    
    public void setNo_beli(String no_beli){
        this.no_beli = no_beli;
    }
    
    public void setTgl_beli(Date tgl_beli){
        this.tgl_beli = tgl_beli;
    }
    
    public void setId_pelanggan(String id_pelanggan){
        this.id_pelanggan = id_pelanggan;
    }
    
    
}
