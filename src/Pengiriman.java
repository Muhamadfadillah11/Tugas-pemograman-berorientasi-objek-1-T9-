public abstract class Pengiriman {
    protected double berat; // dalam kg
    protected double jarak; // dalam km

    // Constructor untuk menginisialisasi berat dan jarak
    public Pengiriman(double berat, double jarak) {
        this.berat = berat;
        this.jarak = jarak;
    }

    // Method abstrak untuk menghitung ongkir (wajib diimplementasikan oleh class anak)
    public abstract double hitungOngkir();

    // Method abstrak untuk mendapatkan estimasi (wajib diimplementasikan oleh class anak)
    public abstract String getEstimasi();

    // Method umum untuk menampilkan rincian
    public void tampilkanRincian() {
        System.out.println("--- Rincian Pengiriman ---");
        System.out.println("Layanan dipilih: " + this.getNamaLayanan());
        System.out.println("Berat paket: " + berat + " kg");
        System.out.println("Jarak kirim: " + jarak + " km");
        System.out.printf("Ongkir: Rp %,.0f%n", hitungOngkir());
        System.out.println("Estimasi Tiba: " + getEstimasi());
        System.out.println("--------------------------");
    }

    // Method bantuan untuk mendapatkan nama layanan (akan di-override di class anak)
    public String getNamaLayanan() {
        return "Layanan Umum";
    }
}