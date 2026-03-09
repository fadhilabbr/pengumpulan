import java.util.Scanner;

public class CuciMobil {
    private Mobil mobil;
    private Motor motor;

    public CuciMobil(Mobil mobil, Motor motor) {
        this.mobil = mobil;
        this.motor = motor;
    }

    public int biayaCuci(Kendaraan kendaraan) {
        int biaya = 0;
        if (kendaraan instanceof Mobil) {
            biaya = 40000;
        } else if (kendaraan instanceof Motor) {
            biaya = 10000;
        }
        return biaya;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Motor motor = new Motor(2);
        Mobil mobil = new Mobil(4);
        
        CuciMobil cuciMobil = new CuciMobil(mobil, motor);
        
        System.out.println("===== SISTEM CUCI MOBIL =====\n");
        System.out.println("Pilih tipe kendaraan:");
        System.out.println("1. Mobil");
        System.out.println("2. Motor");
        System.out.print("Pilihan Anda (1-2): ");
        int pilihKendaraan = scanner.nextInt();
        
        Kendaraan kendaraanTerpilih = null;
        int biaya = 0;
        
        if (pilihKendaraan == 1) {
            kendaraanTerpilih = mobil;
            biaya = cuciMobil.biayaCuci(mobil);
            System.out.println("\nAnda memilih: Mobil");
        } else if (pilihKendaraan == 2) {
            kendaraanTerpilih = motor;
            biaya = cuciMobil.biayaCuci(motor);
            System.out.println("\nAnda memilih: Motor");
        } else {
            System.out.println("Pilihan tidak valid");
            scanner.close();
            return;
        }
        
        System.out.println("Biaya cuci: Rp " + biaya);
        
        System.out.println("\nPilih metode pembayaran:");
        System.out.println("1. Cash (Tunai)");
        System.out.println("2. Credit (Kartu Kredit)");
        System.out.print("Pilihan Anda (1-2): ");
        int pilihPembayaran = scanner.nextInt();
        
        boolean transaksiSukses = false;
        
        if (pilihPembayaran == 1) {
            System.out.print("\nMasukkan jumlah uang tunai: Rp ");
            float jumlahUang = scanner.nextFloat();
            
            Cash cash = new Cash(biaya, jumlahUang);
            transaksiSukses = cash.authorized();
            
        } else if (pilihPembayaran == 2) {
            scanner.nextLine(); 
            System.out.print("\nMasukkan nomor kartu kredit (16 digit): ");
            String noKartu = scanner.nextLine();
            
            Credit credit = new Credit(biaya, noKartu);
            transaksiSukses = credit.authorized();
                        
        } else {
            System.out.println("Pilihan pembayaran tidak valid");
        }
        
        if (transaksiSukses) {
            System.out.println("\n========== TRANSAKSI BERHASIL ==========");
        } else if (pilihPembayaran <= 3 && pilihPembayaran > 0) {
            System.out.println("\n========== TRANSAKSI GAGAL ==========");
        }
        
        scanner.close();
    }
}
