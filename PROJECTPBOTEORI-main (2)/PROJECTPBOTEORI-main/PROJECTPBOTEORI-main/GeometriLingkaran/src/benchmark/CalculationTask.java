package benchmark;
import geometri3d.Geometri3d;

public class CalculationTask implements Runnable {
    private final Geometri3d shape;

    public CalculationTask(Geometri3d shape) {
        this.shape = shape;
    }

    @Override
    public void run() {
        for (int i = 0; i < 2000; i++) {   // Beban komputasi agar multithreading terlihat
            shape.hitungLuasPermukaan();
            shape.hitungVolume();
        }
    }
}