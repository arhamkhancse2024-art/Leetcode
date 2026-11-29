class Solution {
    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return;
            }
            if (rank[ra] < rank[rb]) {
                int temp = ra;
                ra = rb;
                rb = temp;
            }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) {
                rank[ra]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int pu = uf.find(requests[i][0]);
            int pv = uf.find(requests[i][1]);
            boolean valid = true;

            if (pu != pv) {
                for (int[] r : restrictions) {
                    int px = uf.find(r[0]);
                    int py = uf.find(r[1]);
                    if ((pu == px && pv == py) || (pu == py && pv == px)) {
                        valid = false;
                        break;
                    }
                }
            }

            ans[i] = valid;
            if (valid && pu != pv) {
                uf.union(pu, pv);
            }
        }

        return ans;
    }
}
