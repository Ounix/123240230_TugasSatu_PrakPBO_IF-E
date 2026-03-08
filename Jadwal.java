/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240230_tugassatu_prakpbo_if.e;

/**
 *
 * @author User
 */
public class Jadwal {
    // 1. Deklarasi Atribut (Data)
    private String tanggal;
    private String waktu;
    private String stasiunTujuan;

    // 2. Constructor (Pencetak Objek)
    public Jadwal(String tanggal, String waktu, String stasiunTujuan) {
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.stasiunTujuan = stasiunTujuan;
    }

    // 3. Fungsionalitas mengembalikan informasi gabungan (Permintaan Aturan 1)
    public String getInfoJadwal() {
        return tanggal + " " + waktu;
    }

    // Fungsi tambahan untuk mengambil nama stasiun (berguna untuk struk tiket nanti)
    public String getStasiunTujuan() {
        return stasiunTujuan;
    }
}
