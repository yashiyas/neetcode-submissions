class Solution {
    int[][] directions = new int[][]{
        {1,0}, {-1,0}, {0,1}, {0,-1}
    };

    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] visited = new boolean[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(dfs(board, word, 0, i, j, visited)){
                    return true;
                }
            }
        }
        return false;
        
    }

    private boolean dfs(char[][] board, String word, int index, int x, int y, boolean[][] visited){
        if(word.charAt(index) != board[x][y]){
            return false;
        }

        visited[x][y] = true;

     
        if(index == word.length()-1){
            return true;
        }

        boolean present = false;

        for(int[] dir: directions){
            int newX = x+dir[0];
            int newY = y+dir[1];
            if(isValid(newX, newY, visited)){
                present = dfs(board,word,index+1,newX,newY,visited);
                if(present){
                    return true;
                }
            }
        }

        visited[x][y] = false;
        return false;

      
    }

    private boolean isValid(int x, int y, boolean[][] visited){
        if(x<0 || y<0 || x>=visited.length || y>=visited[0].length || visited[x][y]){
            return false;
        }
        return true;
    }
}
