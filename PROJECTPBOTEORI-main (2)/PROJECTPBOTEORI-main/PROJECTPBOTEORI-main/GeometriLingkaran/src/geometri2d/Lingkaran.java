package geometri2d;

public class Lingkaran extends BendaGeometri implements Geometri2d {
    private double jariJari;

    public Lingkaran(double jariJari) {
        if (jariJari <= 0) throw new IllegalArgumentException("Jari-jari harus > 0");
        this.jariJari = jariJari;
    }

    public double getJariJari() { return jariJari; }
    public void setJariJari(double jariJari) { this.jariJari = jariJari; }

    @Override
    public double hitungKeliling() { return 2 * Math.PI * jariJari; }
    @Override
    public double hitungLuas() { return Math.PI * jariJari * jariJari; }
    @Override
    public double hitungVolume() { return 0; }
    @Override
    public double hitungLuasPermukaan() { return 0; }

    @Override
    public String toString() {
        return String.format("Lingkaran (r = %.2f)", jariJari);
    }
}