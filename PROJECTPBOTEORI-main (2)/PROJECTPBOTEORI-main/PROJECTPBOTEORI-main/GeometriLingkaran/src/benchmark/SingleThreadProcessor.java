package benchmark;
import geometri3d.Geometri3d;
import java.util.List;

public class SingleThreadProcessor {
    public static long process(List<Geometri3d> data) {
        long start = System.nanoTime();
        for (Geometri3d g : data) {
            g.hitungLuasPermukaan();
            g.hitungVolume();
        }
        return System.nanoTime() - start;
    }
}