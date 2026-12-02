
class DSU {
    int[] parent;
    int[] rank;

    DSU(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int find(int i) {
        if (parent[i] == i) {
            return i;
        }

        return parent[i] = find(parent[i]);
    }

    void union(int x, int y) {
        int xparent = find(x);
        int yparent = find(y);

        if (xparent == yparent) {
            return;
        }

        if (rank[xparent] > rank[yparent]) {
            parent[yparent] = xparent;
        }
        else if (rank[xparent] < rank[yparent]) {
            parent[xparent] = yparent;
        }
        else {
            parent[xparent] = yparent;
            rank[yparent]++;
        }
    }
}

class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        DSU dsu = new DSU(edges.length+1);
        for(int[] edge : edges){
            int x = edge[0];
            int y = edge[1];
        if(dsu.find(x) == dsu.find(y)){
            return edge;
        }
        dsu.union(x,y);
        }
        return new int[0];

        
    }
}
