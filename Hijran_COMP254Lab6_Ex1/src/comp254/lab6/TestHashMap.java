package comp254.lab6;

import java.util.Random;

public class TestHashMap {
    public static void main(String[] args) {

        double[] loads = {0.5, 0.7, 0.9};  // load factor test
        Random rand = new Random();

        for (double load : loads) {

            // Create maps with load factor
            ProbeHashMap<Integer, Integer> probe = new ProbeHashMap<>(11, load);
            ChainHashMap<Integer, Integer> chain = new ChainHashMap<>(11, load);

            // Measure ProbeHashMap insert time
            long start1 = System.nanoTime();
            for (int i = 0; i < 10000; i++) {
                probe.put(rand.nextInt(100000), i);
            }
            long end1 = System.nanoTime();

            // Measure ChainHashMap insert time
            long start2 = System.nanoTime();
            for (int i = 0; i < 10000; i++) {
                chain.put(rand.nextInt(100000), i);
            }
            long end2 = System.nanoTime();

            // Print results
            System.out.println("Load factor: " + load);
            System.out.println("ProbeHashMap insertion time: " + (end1 - start1) + " ns");
            System.out.println("ChainHashMap insertion time: " + (end2 - start2) + " ns");
            System.out.println("-------------------------");
        }
    }
}