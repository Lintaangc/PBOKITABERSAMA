package geometri3d;

public class KerucutTerpancungThread extends Thread {
    private final KerucutTerpancung kt;
    private final int nomorThread;

    public KerucutTerpancungThread(KerucutTerpancung kt, int nomorThread) {
        this.kt = kt;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + getName() + ") → " + kt);
    }
}