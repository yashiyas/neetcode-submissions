class Solution {
    public boolean leadsToDestination(int n, int[][] edges, int source, int destination) {

        Map<Integer, List<Integer>> reverseGraph = new HashMap();

        Map<Integer, Integer> inorder = new HashMap();

        for(int i=0; i<n; i++){
            reverseGraph.put(i, new ArrayList());
            inorder.put(i,0);
        }

        for(int[] edge: edges){

            int e1 = edge[0];
            int e2 = edge[1];

            reverseGraph.get(e2).add(e1);
            inorder.put(e1, inorder.get(e1)+1);

        }
    

    // if dest has outgoing edges, return false;

    if(inorder.get(destination) != 0){
        return false;
    }

    Queue<Integer> queue = new LinkedList();

    queue.offer(destination);

    while(!queue.isEmpty()){
        int curr = queue.poll();
        if(curr == source){
            return true;
        }
        List<Integer> edgeList = reverseGraph.get(curr);
   
        for(int i: edgeList){
            int degree = inorder.get(i)-1;
            if(degree == 0){
                queue.offer(i);
            }else{
                inorder.put(i, degree);
            }
        }
    }

    return false;
    }




      





}
