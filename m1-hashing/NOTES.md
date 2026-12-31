package m1;

public class Main {
    public static void main(String[] args) {
        int nSample = 100_000;
        double[] sampleScores = generateScores(nSample);
        printSummaryStats(sampleScores);
        System.out.println("Target for n = " + nSample + ": O(n log n) or O(n) (avoid O(n^2))");
        System.out.println();

        System.out.printf("%-8s %-14s %-14s %-14s %-10s%n",
                "n", "brute ops", "sort ops", "hash ops", "time(ms)");

        long prevBrute = -1, prevSort = -1, prevHash = -1;

        for (int n = 2500; n <= 20000; n *= 2) {
            int[] distinctIds = new int[n];
            for (int i = 0; i < n; i++) {
                distinctIds[i] = 262000000 + i; // worst case: all distinct
            }

            DuplicateCheck.ops = 0;
            long t0 = System.nanoTime();
            DuplicateCheck.hasDuplicateBrute(distinctIds);
            double ms = (System.nanoTime() - t0) / 1e6;
            long bruteOps = DuplicateCheck.ops;

            DuplicateCheck.ops = 0;
            DuplicateCheck.hasDuplicateSorted(distinctIds);
            long sortOps = DuplicateCheck.ops;

            DuplicateCheck.ops = 0;
            DuplicateCheck.hasDuplicateHash(distinctIds);
            long hashOps = DuplicateCheck.ops;

            System.out.printf("%-8d %-14d %-14d %-14d %-10.2f%n",
                    n, bruteOps, sortOps, hashOps, ms);

            if (prevBrute > 0) {
                System.out.printf("  growth (2x n): brute x%.2f | sort x%.2f | hash x%.2f%n",
                        (double) bruteOps / prevBrute,
                        (double) sortOps / prevSort,
                        (double) hashOps / prevHash);
            }

            prevBrute = bruteOps;
            prevSort = sortOps;
            prevHash = hashOps;
        }
    }

    private static double[] generateScores(int n) {
        double[] scores = new double[n];
        for (int i = 0; i < n; i++) {
            scores[i] = 5.5 + ((i * 37) % 450) / 100.0; // deterministic scores in [5.50, 9.99]
        }
        return scores;
    }

    private static void printSummaryStats(double[] scores) {
        double min = scores[0], max = scores[0], sum = 0.0;
        for (double v : scores) {
            if (v < min) min = v;
            if (v > max) max = v;
            sum += v;
        }
        double avg = sum / scores.length;
        System.out.printf("Count/min/max/avg  %d / %.2f / %.2f / %.2f  O(n)%n",
                scores.length, min, max, avg);
    }
}
