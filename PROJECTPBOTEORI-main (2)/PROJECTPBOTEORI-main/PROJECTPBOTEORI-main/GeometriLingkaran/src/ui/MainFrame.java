package ui;

import benchmark.DataGenerator;
import benchmark.SingleThreadProcessor;
import benchmark.MultiThreadProcessor;
import geometri2d.Lingkaran;
import geometri3d.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private JComboBox<String> cbBangun;
    private JTextField tfJariJari, tfTinggi;
    private JTextArea taOutput;
    private JButton btnHitung, btnBenchmark, btnDemoThread, btnReset;

    public MainFrame() {
        setTitle("Geometri Lingkaran - OOP & Multithreading");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 10, 10));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Parameter"));

        panelInput.add(new JLabel("Pilih Bangun:"));
        cbBangun = new JComboBox<>(new String[]{"Lingkaran", "Bola", "Tabung", "Kerucut", "Juring Bola"});
        panelInput.add(cbBangun);

        panelInput.add(new JLabel("Jari-jari:"));
        tfJariJari = new JTextField("10");
        panelInput.add(tfJariJari);

        panelInput.add(new JLabel("Tinggi / Sudut:"));
        tfTinggi = new JTextField("15");
        panelInput.add(tfTinggi);

        // Button
        JPanel panelButton = new JPanel();
        btnHitung = new JButton("Hitung");
        btnBenchmark = new JButton("Benchmark 10.000 Data");
        btnDemoThread = new JButton("Demo Thread");
        btnReset = new JButton("Reset");

        panelButton.add(btnHitung);
        panelButton.add(btnBenchmark);
        panelButton.add(btnDemoThread);
        panelButton.add(btnReset);

        taOutput = new JTextArea();
        taOutput.setEditable(false);
        taOutput.setFont(new Font("Consolas", Font.PLAIN, 13));

        add(panelInput, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        add(panelButton, BorderLayout.SOUTH);

        btnHitung.addActionListener(e -> hitung());
        btnBenchmark.addActionListener(e -> runBenchmark());
        btnDemoThread.addActionListener(e -> demoMultithreading());
        btnReset.addActionListener(e -> taOutput.setText(""));
    }

    private void hitung() { /* ... sama seperti sebelumnya ... */ }

    private void runBenchmark() {
        taOutput.append("🚀 MEMULAI BENCHMARK 10.000 DATA...\n\n");
        new Thread(() -> {
            try {
                List<Geometri3d> data = DataGenerator.generate(10000);
                taOutput.append("✓ 10.000 objek berhasil dibuat\n\n");

                // Tampilkan 20 data contoh
                taOutput.append(" CONTOH DATA:\n");
                for (int i = 0; i < Math.min(10000, data.size()); i++) {
                    Geometri3d g = data.get(i);
                    taOutput.append(String.format("%d. %-18s | Volume = %.2f | Luas Permukaan = %.2f\n",
                            i+1, g.getClass().getSimpleName(), g.hitungVolume(), g.hitungLuasPermukaan()));
                }
                taOutput.append("\n");

                long single = SingleThreadProcessor.process(data);
                long multi = MultiThreadProcessor.process(data);

                taOutput.append("🎯 HASIL BENCHMARK\n");
                taOutput.append("Single Thread : " + single + " ms\n");
                taOutput.append("Multi Thread  : " + multi + " ms\n");
                taOutput.append("Speedup       : " + String.format("%.2f", (double) single / multi) + "x\n");
                taOutput.append("=====================================\n\n");
            } catch (Exception e) {
                taOutput.append("❌ ERROR: " + e.getMessage() + "\n");
            }
        }).start();
    }

    private void demoMultithreading() {
        taOutput.append("🔄 Demo Multithreading dijalankan...\n");
        new KerucutThread(new Kerucut(10, 15), 1).start();
        new TabungThread(new Tabung(8, 20), 2).start();
        new JuringBolaThread(new JuringBola(10, 90), 3).start();
    }
}