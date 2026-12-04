class DSU{
    int[] parent;
    int[] rank;
    DSU(int n){
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i <n; i++){
            parent[i] = i;
            rank[i] = 0;
        }
    }
    int find(int i){
        if(parent[i] == i){
            return i;
        }
        return parent[i] = find(parent[i]);
    }
    void union(int x , int y){
        int x_parent = find(x);
        int y_parent = find(y);
        if(x_parent==y_parent){
            return;
        }
        if(rank[x_parent] > rank[y_parent]){
         parent[y_parent] = x_parent;
        } else if(rank[x_parent] < rank[y_parent]){
            parent[x_parent] = y_parent;
        } else{
            parent[y_parent] = x_parent;
            rank[x_parent]++;
        }

    }
}
class Solution {
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n-1){
            return -1;
        }
        DSU dsu = new DSU(n);
        int components = n;
        for(int[] edge : connections){
            int x = edge[0];
            int y = edge[1];
            if(dsu.find(x) != dsu.find(y)){
                dsu.union(x, y);
                components--;
            }
        }
        return components-1;

        
    }
}