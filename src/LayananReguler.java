public class LayananReguler extends Pengiriman {

    public LayananReguler(double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir() {
        // Rumus Reguler: 5.000 + (2.000 × berat) + (500 × jarak)
        return 5000 + (2000 * berat) + (500 * jarak);
    }

    @Override
    public String getEstimasi() {
        // Estimasi Reguler: 3–5 hari
        return "3 - 5 hari";
    }
    
    @Override
    public String getNamaLayanan() {
        return "Reguler";
    }
}