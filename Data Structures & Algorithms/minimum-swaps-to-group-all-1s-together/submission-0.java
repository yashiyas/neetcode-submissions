class Solution {
    public int minSwaps(int[] data) {

        int totalOnes = 0;

        for(int i=0; i<data.length; i++){
            totalOnes+=data[i];
        }

        int fixedWin = totalOnes;

        int i=0;
        int j=0;
        int curr = 0;

        while(j < fixedWin){
            curr+=data[j];
            j++;
        }

        int ans = totalOnes-curr;

        while(j < data.length){
            curr = curr-data[i];
            curr = curr+data[j];
            i++;
            j++;

            ans = Math.min(ans, totalOnes-curr);
        }

        return ans;

    }
}
