package geometri3d;

public class CincinBola extends Bola {
    private double jariJariDalam;

    public CincinBola(double jariJariLuar, double jariJariDalam) {
        super(jariJariLuar);
        this.jariJariDalam = jariJariDalam;
    }

    @Override
    public double hitungVolume() {
        return (4.0/3.0) * Math.PI * (Math.pow(getJariJari(), 3) - Math.pow(jariJariDalam, 3));
    }
}