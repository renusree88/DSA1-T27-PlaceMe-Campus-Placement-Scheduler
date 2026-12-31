import java.util.Arrays;

public class ComplexityClassesDemo {

    static int firstElement(int[] a) {
        return a[0];
    }

    static int binarySearch(int[] a, int key) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] == key) return mid;
            if (a[mid] < key) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    static double average(double[] a) {
        double sum = 0;
        for (double x : a) sum += x;
        return sum / a.length;
    }

    static boolean hasDuplicateSorted(int[] a) {
        int[] copy = a.clone();
        Arrays.sort(copy);
        for (int i = 1; i < copy.length; i++) {
            if (copy[i] == copy[i - 1]) return true;
        }
        return false;
    }

    static int countClosePairs(double[] a, double delta) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (Math.abs(a[i] - a[j]) <= delta) count++;
            }
        }
        return count;
    }

    static void printSubsets(char[] items, int idx, String current) {
        if (idx == items.length) {
            System.out.println(current);
            return;
        }
        printSubsets(items, idx + 1, current + items[idx]);
        printSubsets(items, idx + 1, current);
    }

    public static void main(String[] args) {
        int[] sorted = {2, 5, 8, 12, 16, 23, 38};
        System.out.println(firstElement(sorted));
        System.out.println(binarySearch(sorted, 23));
        System.out.println(hasDuplicateSorted(sorted));
        printSubsets(new char[]{'A', 'B', 'C'}, 0, "");
    }
}
