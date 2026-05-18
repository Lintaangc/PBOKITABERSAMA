package geometri3d;

public class KerucutTerpancung extends Kerucut {
    private double jariJariBawah;

    public KerucutTerpancung(double jariAtas, double jariBawah, double tinggi) {
        super(jariAtas, tinggi);
        this.jariJariBawah = jariBawah;
    }

    @Override
    public double hitungLuasPermukaan() {
        return super.hitungLuasPermukaan() + Math.PI * (getJariJari() + jariJariBawah) * getTinggi();
    }

    @Override
    public double hitungVolume() {
        return (1.0/3.0) * Math.PI * getTinggi() * 
               (getJariJari()*getJariJari() + jariJariBawah*jariJariBawah + getJariJari()*jariJariBawah);
    }
}