package m2;
import java.util.ArrayList;
import java.util.List;
public class SchedulerRecursion {
    public static long calls = 0;

public static class Node {
    public final String name;
    public final List\<Node> kids = new ArrayList<>();

    public Node(String name) {
        this.name = name;
    }

    public void add(Node child) {
        kids.add(child);
    }
}

public static int countNodes(Node node) {
    if (node == null) {
        return 0;
    }
    calls++;
    int total = 1;
    for (Node child : node.kids) {
        total += countNodes(child);
    }
    return total;
}


public static long waysNaive(int n) {
    calls++;
    if (n <= 1) {
        return n; // base cases: F(0) = 0, F(1) = 1
    }
    return waysNaive(n - 1) + waysNaive(n - 2);
}

public static long waysMemo(int n, long[] memo) {
    calls++;
    if (n <= 1) {
        return n;
    }
    if (memo[n] != 0) {
        return memo[n];
    }
    memo[n] = waysMemo(n - 1, memo) + waysMemo(n - 2, memo);
    return memo[n];
}


public static void generateSlotCombos(
        String[] slots,
        int index,
        int maxSlots,
        List\<String> current,
        List\<List<String>> results
) {
    calls++;
    if (current.size() > maxSlots) {
        return; // prune invalid branch
    }
    if (index == slots.length) {
        results.add(new ArrayList<>(current)); // save copy
        return;
    }

    generateSlotCombos(slots, index + 1, maxSlots, current, results);


    current.add(slots[index]);
    generateSlotCombos(slots, index + 1, maxSlots, current, results);
    current.remove(current.size() - 1);
}
}
