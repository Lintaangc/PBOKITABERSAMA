package geometri2d;

public class LingkaranThread extends Thread {
    private final Lingkaran lingkaran;
    private final int nomorThread;

    public LingkaranThread(Lingkaran lingkaran, int nomorThread) {
        this.lingkaran = lingkaran;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + Thread.currentThread().getName() + 
                ") menghitung Lingkaran r=" + String.format("%.2f", lingkaran.getJariJari()));
    }
}