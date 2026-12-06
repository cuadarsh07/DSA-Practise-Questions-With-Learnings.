import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>(); // outDegree - inDegree

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Start at the node with outDegree - inDegree == 1 (Eulerian path),
        // or any node with outgoing edges if all degrees are balanced (Eulerian circuit).
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // Iterative Hierholzer's algorithm (avoids StackOverflowError for 10^5 edges)
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>(pairs.length + 1);
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.poll());
            } else {
                path.add(stack.pop());
            }
        }

        // path is in reverse order; reconstruct pairs from back to front
        int[][] result = new int[pairs.length][2];
        for (int i = path.size() - 1, idx = 0; i > 0; i--, idx++) {
            result[idx][0] = path.get(i);
            result[idx][1] = path.get(i - 1);
        }

        return result;
    }
}
