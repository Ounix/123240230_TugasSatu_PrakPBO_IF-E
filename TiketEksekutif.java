/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240230_tugassatu_prakpbo_if.e;

/**
 *
 * @author User
 */
public class TiketEksekutif extends Tiket implements LayananEksklusif {

    public TiketEksekutif(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    // Menjawab paksaan dari Bapak (kelas Tiket)
    @Override
    public double hitungHarga() {
        return hargaDasar + 50000; // Harga dasar ditambah biaya eksekutif
    }

    // Menjawab paksaan dari Kontrak (interface LayananEksklusif)
    @Override
    public String getFasilitasTambahan() {
        return "Makan Siang";
    }
}