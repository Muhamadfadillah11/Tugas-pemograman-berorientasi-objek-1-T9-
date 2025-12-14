import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("SELAMAT DATANG DI LAYANAN KIRIM TOKO ONLINE PALUGADA");
        System.out.println("=========================================");

        // 1. Menerima Input Data
        System.out.print("Masukkan berat paket (kg): ");
        double berat = scanner.nextDouble();

        System.out.print("Masukkan jarak pengiriman (km): ");
        double jarak = scanner.nextDouble();

        System.out.println("\nPilih Layanan Pengiriman:");
        System.out.println("1. Reguler");
        System.out.println("2. Express");
        System.out.println("3. Same Day");
        System.out.print("Pilihan Anda (1/2/3): ");
        int pilihan = scanner.nextInt();

        // Variabel referensi class induk (Polymorphism)
        Pengiriman layananDipilih = null; 

        // 2. Memilih dan menginisialisasi object sesuai pilihan user
        switch (pilihan) {
            case 1:
                // Menginisialisasi objek class anak, tetapi menyimpannya dalam 
                // referensi class induk (Pengiriman)
                layananDipilih = new LayananReguler(berat, jarak);
                break;
            case 2:
                layananDipilih = new LayananExpress(berat, jarak);
                break;
            case 3:
                layananDipilih = new LayananSameDay(berat, jarak);
                break;
            default:
                System.out.println("\n[!] Pilihan layanan tidak valid. Program dihentikan.");
                scanner.close();
                return;
        }

        System.out.println("\n=========================================");

        // 3. Menjalankan proses layanan (Konsep Polymorphism)
        // Meskipun variabelnya adalah 'Pengiriman', method yang dipanggil
        // adalah implementasi spesifik dari class anak yang diinisialisasi.
        layananDipilih.tampilkanRincian(); 
        
        System.out.println("Terima kasih telah membeli di Palugada.");

        scanner.close();
    }
}