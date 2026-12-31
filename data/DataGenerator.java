package data;

import java.util.Arrays;

public class DataGenerator {

    public static int[] generateStudentIds(int n, boolean withDuplicate) {
        if (n <= 0) {
            return new int[0];
        }
        int[] ids = new int[n];
        for (int i = 0; i < n; i++) {
            ids[i] = 2620030000 + i + 1;
        }
        if (withDuplicate && n >= 2) {
            ids[n - 1] = ids[0];
        }
        return ids;
    }

    public static double[] generateScores(int n) {
        if (n <= 0) {
            return new double[0];
        }
        double[] scores = new double[n];
        for (int i = 0; i < n; i++) {
            scores[i] = 5.5 + ((i * 37) % 450) / 100.0;
        }
        return scores;
    }

    public static String[] generateInterviewSlots(int k) {
        if (k <= 0) {
            return new String[0];
        }
        String[] slots = new String[k];
        for (int i = 0; i < k; i++) {
            slots[i] = "Slot-" + (i + 1);
        }
        return slots;
    }

    public static void main(String[] args) {
        int[] sampleIds = generateStudentIds(5, true);
        double[] sampleScores = generateScores(5);
        String[] sampleSlots = generateInterviewSlots(3);

        System.out.println("Sample Student IDs (with duplicate): " + Arrays.toString(sampleIds));
        System.out.println("Sample Scores: " + Arrays.toString(sampleScores));
        System.out.println("Sample Slots: " + Arrays.toString(sampleSlots));
    }
}
