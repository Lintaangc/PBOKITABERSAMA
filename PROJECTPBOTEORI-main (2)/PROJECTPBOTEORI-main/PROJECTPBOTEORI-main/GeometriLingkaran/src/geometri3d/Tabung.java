package geometri3d;
import geometri2d.Lingkaran;

public class Tabung extends Lingkaran implements Geometri3d {
    private double tinggi;

    public Tabung(double jariJari, double tinggi) {
        super(jariJari);
        this.tinggi = tinggi;
    }

    public double getTinggi() { return tinggi; }

    @Override
    public double hitungLuasPermukaan() {
        return 2 * Math.PI * getJariJari() * (getJariJari() + tinggi);
    }

    @Override
    public double hitungVolume() {
        return Math.PI * getJariJari() * getJariJari() * tinggi;
    }
}