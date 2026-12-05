
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items.
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create graphs.
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Build dependency graphs.
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topologically sort groups.
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Store items belonging to each group.
        List<Integer>[] groups = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groups[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groups[group[i]].add(i);
        }

        // Build final answer.
        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            List<Integer> items =
                topologicalSortItems(groups[g], itemGraph, itemIndegree);

            if (items.size() != groups[g].size()) {
                return new int[0];
            }

            for (int item : items) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    // Topological sort for groups.
    private List<Integer> topologicalSort(
        List<Integer>[] graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < graph.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int u = queue.poll();
            result.add(u);

            for (int v : graph[u]) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return result;
    }

    // Topological sort for items inside one group.
    private List<Integer> topologicalSortItems(
        List<Integer> items,
        List<Integer>[] graph,
        int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0) {
                queue.offer(item);
            }
        }

        while (!queue.isEmpty()) {
            int u = queue.poll();
            result.add(u);

            for (int v : graph[u]) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return result;
    }
}
