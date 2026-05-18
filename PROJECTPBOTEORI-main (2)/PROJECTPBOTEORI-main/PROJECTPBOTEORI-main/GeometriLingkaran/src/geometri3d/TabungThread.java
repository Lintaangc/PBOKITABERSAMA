package geometri3d;

public class TabungThread extends Thread {
    private final Tabung tabung;
    private final int nomorThread;

    public TabungThread(Tabung tabung, int nomorThread) {
        this.tabung = tabung;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + getName() + ") → " + tabung +
                " | Volume = " + String.format("%.4f", tabung.hitungVolume()));
    }
}