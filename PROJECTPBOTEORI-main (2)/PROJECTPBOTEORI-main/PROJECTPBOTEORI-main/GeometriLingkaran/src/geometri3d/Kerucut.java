package geometri3d;
import geometri2d.Lingkaran;

public class Kerucut extends Lingkaran implements Geometri3d {
    private double tinggi;

    public Kerucut(double jariJari, double tinggi) {
        super(jariJari);
        this.tinggi = tinggi;
    }

    public double getTinggi() { return tinggi; }

    @Override
    public double hitungLuasPermukaan() {
        double s = Math.sqrt(getJariJari() * getJariJari() + tinggi * tinggi);
        return Math.PI * getJariJari() * (getJariJari() + s);
    }

    @Override
    public double hitungVolume() {
        return (1.0 / 3.0) * Math.PI * getJariJari() * getJariJari() * tinggi;
    }
}