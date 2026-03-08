/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240230_tugassatu_prakpbo_if.e;

/**
 *
 * @author User
 */
public abstract class Tiket {
    // 1. Data rahasia (Aturan 2)
    private String kodeTiket;
    private Jadwal jadwal; 
    protected double hargaDasar;

    // 2. Constructor & Pemasangan Alarm Error (Aturan 5)
    public Tiket(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        // Ngecek apakah kode tiket TIDAK diawali "TIX"
        if (!kodeTiket.startsWith("TIX")) {
            throw new DataTiketInvalidException("[DITOLAK] Kode booking wajib diawali 'TIX'.");
        }
        
        // Ngecek apakah harga dasar nol atau minus
        if (hargaDasar <= 0) {
            throw new DataTiketInvalidException("[DITOLAK] Harga dasar harus lebih dari 0.");
        }
        
        // Kalau aman (tidak error), masukkan datanya ke dalam brankas
        this.kodeTiket = kodeTiket;
        this.jadwal = jadwal;
        this.hargaDasar = hargaDasar;
    }

    // 3. Deklarasi fungsi hitungHarga (Aturan 2)
    public abstract double hitungHarga();

    // Fungsi untuk mengambil data (karena datanya di-private)
    public String getKodeTiket() { 
        return kodeTiket; 
    }
    
    public Jadwal getJadwal() { 
        return jadwal; 
    }
}
