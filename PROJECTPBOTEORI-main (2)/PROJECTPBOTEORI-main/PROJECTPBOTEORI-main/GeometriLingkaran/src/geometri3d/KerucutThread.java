package geometri3d;

public class KerucutThread extends Thread {
    private final Kerucut kerucut;
    private final int nomorThread;

    public KerucutThread(Kerucut kerucut, int nomorThread) {
        this.kerucut = kerucut;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + getName() + ") → " + kerucut +
                " | Volume = " + String.format("%.4f", kerucut.hitungVolume()));
    }
}