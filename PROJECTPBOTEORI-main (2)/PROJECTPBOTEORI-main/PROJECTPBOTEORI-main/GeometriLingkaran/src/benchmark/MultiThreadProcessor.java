package benchmark;
import geometri3d.Geometri3d;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultiThreadProcessor {
    public static long process(List<Geometri3d> data) throws InterruptedException {
        long start = System.nanoTime();
        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(cores);

        for (Geometri3d shape : data) {
            executor.execute(new CalculationTask(shape));
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        return System.nanoTime() - start;
    }
}