package geometri3d;
import geometri2d.Lingkaran;

public class Bola extends Lingkaran implements Geometri3d {
    public Bola(double jariJari) { super(jariJari); }

    @Override
    public double hitungLuasPermukaan() {
        return 4 * Math.PI * getJariJari() * getJariJari();
    }

    @Override
    public double hitungVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(getJariJari(), 3);
    }

    @Override
    public String toString() {
        return String.format("Bola (r = %.2f)", getJariJari());
    }
}