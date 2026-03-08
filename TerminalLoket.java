/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240230_tugassatu_prakpbo_if.e;

/**
 *
 * @author User
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class TerminalLoket {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Membuat wadah untuk menampung maksimal 100 tiket (Polymorphism)
        Tiket[] daftarTiket = new Tiket[100];
        int jumlahTiket = 0;
        boolean lanjut = true;

        System.out.println("=== TERMINAL LOKET OOP TIX ===");

        while (lanjut && jumlahTiket < 100) {
            System.out.println("\nInput Tiket Ke-" + (jumlahTiket + 1));
            
            // TRY: Blok uji coba. Program mencoba menjalankan kode di bawah ini
            try {
                System.out.print("Kode Booking (Awali 'TIX')\t: ");
                String kode = scanner.nextLine();
                System.out.print("Tanggal (DD/MM/YYYY)\t\t: ");
                String tanggal = scanner.nextLine();
                System.out.print("Waktu Keberangkatan\t\t: ");
                String waktu = scanner.nextLine();
                System.out.print("Stasiun Tujuan\t\t\t: ");
                String stasiun = scanner.nextLine();
                
                System.out.print("Harga Dasar (Rp)\t\t: ");
                double hargaDasar = scanner.nextDouble();
                
                System.out.print("Kelas (1=Eko, 2=Eks, 3=Lux)\t: ");
                int kelas = scanner.nextInt();
                scanner.nextLine(); // Membersihkan sisa 'Enter' dari scanner

                // 1. Membuat objek Jadwal (Aturan 1)
                Jadwal jadwal = new Jadwal(tanggal, waktu, stasiun);
                Tiket tiketBaru = null;

                // 2. Memilih jenis tiket berdasarkan input (Aturan 4)
                switch (kelas) {
                    case 1:
                        tiketBaru = new TiketEkonomi(kode, jadwal, hargaDasar);
                        break;
                    case 2:
                        tiketBaru = new TiketEksekutif(kode, jadwal, hargaDasar);
                        break;
                    case 3:
                        tiketBaru = new TiketLuxury(kode, jadwal, hargaDasar);
                        break;
                    default:
                        System.out.println("[DITOLAK] Kelas tidak valid.");
                        continue; // Mengulang loop dari awal
                }

                // 3. Menyimpan tiket ke dalam wadah Array
                daftarTiket[jumlahTiket] = tiketBaru;
                jumlahTiket++;
                System.out.println("[INFO] Tiket berhasil diterbitkan.");

            // CATCH 1: Menangkap Alarm Error buatan kita sendiri (Aturan 5)
            } catch (DataTiketInvalidException e) {
                // Menampilkan pesan error dari super(pesanError) yang kita buat di awal
                System.out.println(e.getMessage());
                
            // CATCH 2: Menangkap Error bawaan Java kalau user salah input (misal harga diisi huruf)
            } catch (InputMismatchException e) {
                System.out.println("[ERROR SISTEM] Input harga/kelas harus berupa angka!");
                scanner.nextLine(); // Membersihkan scanner agar tidak error berulang (infinite loop)
            }

            // Menanyakan apakah ingin lanjut
            System.out.print("Cetak tiket lain? (y/n): ");
            String jawab = scanner.nextLine();
            if (!jawab.equalsIgnoreCase("y")) {
                lanjut = false;
            }
        }

        // ==========================================
        // CETAK REKAPITULASI
        // ==========================================
        System.out.println("\nREKAPITULASI TIKET");
        if (jumlahTiket == 0) {
            System.out.println("Belum ada tiket yang diterbitkan.");
        } else {
            // Melakukan perulangan (looping) sebanyak tiket yang berhasil dibuat
            for (int i = 0; i < jumlahTiket; i++) {
                Tiket t = daftarTiket[i]; // Mengambil tiket dari dalam array
                
                System.out.println("Kode Booking: " + t.getKodeTiket());
                System.out.println("Jadwal      : " + t.getJadwal().getInfoJadwal());
                System.out.println("Tujuan      : " + t.getJadwal().getStasiunTujuan());
                System.out.println("Total Harga : Rp " + t.hitungHarga()); // Menjalankan fungsi polymorphism
                
                // Pengecekan Kontrak (Interface)
                if (t instanceof LayananEksklusif) {
                    // Jika tiket ini menandatangani kontrak, cetak fasilitasnya!
                    System.out.println("Fasilitas   : " + ((LayananEksklusif) t).getFasilitasTambahan());
                }
                System.out.println("-------------------------");
            }
        }
        System.out.println("Sesi loket diakhiri.");
        scanner.close();
    }
}
