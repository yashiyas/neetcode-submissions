class Solution {
    public int minimumCost(int n, int[][] connections) {

        Arrays.sort(connections, (a,b)->a[2]-b[2]);

        int connected = 0;
        int total = 0;

        UnionFind uf = new UnionFind(n);

        for(int i=0; i<connections.length; i++){
            int a = connections[i][0];
            int b = connections[i][1];
            int dist = connections[i][2];

            if(uf.union(a,b)){
                connected++;
                total+=dist;
            }

            if(connected == n-1)
            {
                return total;
            }

        }

        return -1;

    

    }

    class UnionFind {
        int[] parent;
        int[] rank;

        UnionFind(int n){
            this.parent = new int[n+1];
            this.rank = new int[n+1];

            for(int i=1; i<=n; i++){
                parent[i] = i;
            }
        }

        public boolean union(int a, int b){
            int parentA = getParent(a);
            int parentB = getParent(b);

            if(parentA == parentB){
                return false;
            }

            int rankA = this.rank[parentA];
            int rankB = this.rank[parentB];

            if(rankA > rankB){
                parent[parentB] = parentA;
            }else if(rankA < rankB){
                parent[parentA] = parentB;
            }else{
                parent[parentB] = parentA;
                rank[parentA] = rank[parentA]+1;
            }

            return true;
        }

        public int getParent(int node){
            if(node != parent[node]){
                parent[node] = getParent(parent[node]);
            }
            return parent[node];
        }
    }
}
