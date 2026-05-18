package benchmark;

import geometri3d.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {

    public static List<Geometri3d> generate(int jumlah) {
        List<Geometri3d> list = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < jumlah; i++) {
            double r = 5 + rand.nextDouble() * 20;
            int tipe = rand.nextInt(7);

            switch (tipe) {
                case 0:
                    list.add(new Bola(r));
                    break;
                case 1:
                    list.add(new Tabung(r, 10 + rand.nextDouble() * 30));
                    break;
                case 2:
                    list.add(new Kerucut(r, 10 + rand.nextDouble() * 30));
                    break;
                case 3:
                    list.add(new CincinBola(r, 10 + rand.nextDouble() * 30));
                    break; 
                case 4:
                    list.add(new JuringBola(r, 10 + rand.nextDouble() * 30));
                    break;   
                case 5:
                    list.add(new TemberengBola(r, 10 + rand.nextDouble() * 30));
                    break;
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
            }
        }
        return list;
    }
}