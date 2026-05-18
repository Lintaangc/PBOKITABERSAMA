package geometri3d;

public class JuringBola extends Bola {
    private double sudutDerajat;

    public JuringBola(double jariJari, double sudutDerajat) {
        super(jariJari);
        this.sudutDerajat = sudutDerajat;
    }

    @Override
    public double hitungVolume() {
        return (sudutDerajat / 360.0) * super.hitungVolume();
    }

    @Override
    public double hitungLuasPermukaan() {
        return (sudutDerajat / 360.0) * super.hitungLuasPermukaan();
    }
}