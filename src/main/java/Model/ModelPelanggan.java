/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Della
 */
public class ModelPelanggan {
    
    private String id_pelanggan;
    private String nama;
    private String alamat;
    private String telp;
    
    public String getId_pelanggan(){
        return id_pelanggan;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getAlamat(){
        return alamat;
    }
    
    public String getTelp(){
        return telp;
    }
    
    public void setId_pelanggan(String id_pelanggan){
        this.id_pelanggan = id_pelanggan;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public void setAlamat(String alamat){
        this.alamat = alamat;
    }
    
    public void setTelp(String telp){
        this.telp = telp;
    }
     
}
