class Solution {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {

        Set<Integer> peopleWhoKnow = new HashSet();

        peopleWhoKnow.add(0);
        peopleWhoKnow.add(firstPerson);

        Arrays.sort(meetings, (a,b)->a[2]-b[2]);

        int i=0;
        while(i < meetings.length){
            int time = meetings[i][2];
            int j = i;
            Map<Integer, List<Integer>> adjList = new HashMap();

            while(j < meetings.length && meetings[j][2] == time){
                int personA = meetings[j][0];
                int personB = meetings[j][1];

                adjList.computeIfAbsent(personA, k->new ArrayList()).add(personB);
                adjList.computeIfAbsent(personB, k->new ArrayList()).add(personA);
                j++;

            }

            Queue<Integer> queue = new LinkedList();
            boolean[] visited = new boolean[n];

            for(int k=0; k<n; k++){
                if(peopleWhoKnow.contains(k)){
                    visited[k] = true;
                    queue.offer(k);
                }
            }

            while(!queue.isEmpty()){
                int curr = queue.poll();
                List<Integer> neighbours = adjList.getOrDefault(curr, new ArrayList());

                for(int neigh: neighbours){
                    peopleWhoKnow.add(neigh);
                    if (peopleWhoKnow.contains(neigh) && !visited[neigh]){
                        visited[neigh] = true;
                        queue.offer(neigh);
                    }
                }
            }
            i=j;
        }

        List<Integer> ans = new ArrayList();

        for(int people: peopleWhoKnow){
            ans.add(people);
        }

        return ans;







    }

    class UnionFind{
        Map<Integer,Integer> parent;
        Map<Integer, Integer> rank;

        Set<Integer> visited;

        UnionFind(int n){
            this.parent = new HashMap();
            this.rank = new HashMap();
            this.visited = new HashSet();

            for(int i=0; i<n; i++){
                parent.put(i,i);
                rank.put(i,0);
            }

        }
    }
}
