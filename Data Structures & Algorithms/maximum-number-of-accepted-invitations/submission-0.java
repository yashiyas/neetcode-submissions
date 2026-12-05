class Solution {
    public int maximumInvitations(int[][] grid) {
        int matches = 0;

        int boys = grid.length;
        int girls = grid[0].length;

        int[] girlToBoy = new int[girls];
        Arrays.fill(girlToBoy, -1);

        for(int i=0; i<boys; i++){
            boolean[] visited = new boolean[girls];
            if(tryMatch(i,grid,girlToBoy,visited)){
                matches++;
            }
        }

        return matches;
    }

    private boolean tryMatch(int boy, int[][] grid, int[] girlToBoy ,boolean[] visited){
        
        for(int i=0; i<grid[0].length; i++){
            if(grid[boy][i] == 0 || visited[i]){
                continue;
            }

            visited[i] = true;

            if(girlToBoy[i] == -1 || tryMatch(girlToBoy[i], grid, girlToBoy, visited)){
                girlToBoy[i] = boy;
                return true;
            }
        }

        return false;
    }
}
