import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Give every ungrouped item its own unique group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) itemAdj.add(new ArrayList<>());
        for (int i = 0; i < m; i++) groupAdj.add(new ArrayList<>());

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[m];

        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemAdj.get(b).add(i);
                itemIndeg[i]++;
                if (group[b] != group[i]) {
                    groupAdj.get(group[b]).add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndeg);
        List<Integer> groupOrder = topoSort(m, groupAdj, groupIndeg);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        // Bucket the globally sorted items by group
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < m; i++) buckets.add(new ArrayList<>());
        for (int item : itemOrder) {
            buckets.get(group[item]).add(item);
        }

        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : buckets.get(g)) {
                res[idx++] = item;
            }
        }
        return res;
    }

    private List<Integer> topoSort(int size, List<List<Integer>> adj, int[] indeg) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) queue.offer(v);
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }
}