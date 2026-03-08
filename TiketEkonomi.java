/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240230_tugassatu_prakpbo_if.e;

/**
 *
 * @author User
 */
public class TiketEkonomi extends Tiket {

    // Constructor: Menerima data dari loket, lalu melemparnya ke Bapak (kelas Tiket)
    public TiketEkonomi(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    // Menjawab paksaan dari Bapak untuk membuat rumus harga
    @Override
    public double hitungHarga() {
        return hargaDasar; // Sesuai aturan, harganya tetap
    }
}
