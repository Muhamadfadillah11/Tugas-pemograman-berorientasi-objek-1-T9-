public class LayananSameDay extends Pengiriman {

    public LayananSameDay(double berat, double jarak) {
        super(berat, jarak);
    }

    @Override
    public double hitungOngkir() {
        // Rumus Same Day: 20.000 + (4.000 × berat) + (1.200 × jarak)
        return 20000 + (4000 * berat) + (1200 * jarak);
    }

    @Override
    public String getEstimasi() {
        // Estimasi Same Day: 6–10 jam
        return "6 - 10 jam";
    }
    
    @Override
    public String getNamaLayanan() {
        return "Same Day";
    }
}