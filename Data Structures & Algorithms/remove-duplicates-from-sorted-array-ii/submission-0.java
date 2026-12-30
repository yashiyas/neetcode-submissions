class Solution {
    public int removeDuplicates(int[] nums) {

        int i=1;
        int k=1;
        int currFreq = 1;
        int prev = nums[0];

        while(i < nums.length){
           
           if(nums[i] == prev){
                currFreq++;
           }else{
                currFreq = 1;
                prev = nums[i];
           }

           if(currFreq<=2){
                nums[k] = nums[i];
                i++;
                k++;
           }else{
                i++;
           }

        }

        return k;
        
    }
}