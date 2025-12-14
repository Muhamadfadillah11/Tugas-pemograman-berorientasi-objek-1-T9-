public class LayananExpress extends Pengiriman {

    public LayananExpress(double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir() {
        // Rumus Express: 10.000 + (3.000 × berat) + (800 × jarak)
        return 10000 + (3000 * berat) + (800 * jarak);
    }

    @Override
    public String getEstimasi() {
        // Estimasi Express: 1–2 hari
        return "1 - 2 hari";
    }
    
    @Override
    public String getNamaLayanan() {
        return "Express";
    }
}