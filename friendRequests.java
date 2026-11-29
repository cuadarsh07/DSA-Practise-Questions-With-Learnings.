class Solution {
    private int[] parent;
    private int[] size;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] pair : restrictions) {
                int rx = find(pair[0]);
                int ry = find(pair[1]);

                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int rootA, int rootB) {
        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }
        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }
}
