package geometri3d;

public class CincinBolaThread extends Thread {
    private final CincinBola cincinBola;
    private final int nomorThread;

    public CincinBolaThread(CincinBola cb, int nomorThread) {
        this.cincinBola = cb;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + Thread.currentThread().getName() + 
                ") → " + cincinBola + 
                " | Volume = " + String.format("%.2f", cincinBola.hitungVolume()));
    }
}