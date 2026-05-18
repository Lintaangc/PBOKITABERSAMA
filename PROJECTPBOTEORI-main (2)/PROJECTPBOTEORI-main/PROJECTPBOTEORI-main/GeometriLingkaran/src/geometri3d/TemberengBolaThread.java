package geometri3d;

public class TemberengBolaThread extends Thread {
    private final TemberengBola temberengBola;
    private final int nomorThread;

    public TemberengBolaThread(TemberengBola tb, int nomorThread) {
        this.temberengBola = tb;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + Thread.currentThread().getName() + 
                ") → " + temberengBola + 
                " | Volume = " + String.format("%.2f", temberengBola.hitungVolume()));
    }
}