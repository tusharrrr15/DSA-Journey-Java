import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;
        int[] total = new int[n + 1];          // total[f] = # items with factor multiple of f
        for (int f = 1; f <= n; f++)
            for (int k = f; k <= n; k += f) total[f] += cnt[k];

        long m = Long.MAX_VALUE;
        for (int[] it : items) m = Math.min(m, it[1]);

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Integer.compare(items[a][1], items[b][1]));

        long rem = budget, res = 0;
        for (int id : idx) {
            long p = items[id][1];
            if (p > 2 * m) break;
            long cap = total[items[id][0]] - 1;
            if (cap <= 0) continue;
            long k = Math.min(cap, rem / p);
            rem -= k * p;
            res += 2 * k;
        }
        res += rem / m;
        return (int) res;
    }
}