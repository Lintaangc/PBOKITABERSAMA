package geometri3d;

public class JuringBolaThread extends Thread {
    private final JuringBola jb;
    private final int nomorThread;

    public JuringBolaThread(JuringBola jb, int nomorThread) {
        this.jb = jb;
        this.nomorThread = nomorThread;
    }

    @Override
    public void run() {
        System.out.println("Thread-" + nomorThread + " (" + getName() + ") → " + jb +
                " | Volume = " + String.format("%.4f", jb.hitungVolume()));
    }
}