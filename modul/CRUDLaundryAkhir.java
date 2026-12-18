/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul;

import java.util.ArrayList;
/**
 *
 * @author Zera
 */
public interface CRUDLaundryAkhir {
    public void simpan(LaundryAkhir laundry);

    public void ubah(LaundryAkhir laundry);

    public void hapus(int idTransaksi);

    public LaundryAkhir cari(int idTransaksi);

    public ArrayList<LaundryAkhir> tampilSemua();
}
