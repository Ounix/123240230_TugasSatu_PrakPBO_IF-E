/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240230_tugassatu_prakpbo_if.e;

/**
 *
 * @author User
 */
public class TiketLuxury extends Tiket implements LayananEksklusif {

    public TiketLuxury(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    @Override
    public double hitungHarga() {
        return hargaDasar + 150000;
    }

    @Override
    public String getFasilitasTambahan() {
        return "Makan Siang dan Kursi Sleeper";
    }
}
