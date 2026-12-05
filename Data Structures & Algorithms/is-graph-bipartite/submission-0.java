class Solution {
    public boolean isBipartite(int[][] graph) {

        int n = graph.length;

        int[] color = new int[n];

        Queue<Integer> queue = new LinkedList();

        for(int i=0; i<n; i++){
            if(color[i] == 0){
                color[i] = 1;
                queue.offer(i);
                while(!queue.isEmpty()){
            int curr = queue.poll();
            int neighCol = color[curr]*-1;
            int[] neighbours = graph[curr];
            for(int neigh: neighbours){
                if(color[neigh] == 0){
                    color[neigh] = neighCol;
                    queue.offer(neigh);
                }else if(color[neigh] != neighCol){
                    return false;
                }
            }
        }

            }
        }

        

        

        return true;

    }
}
