class Solution {
    public boolean check(int[] nums) {

        int dec = 0;

        int size = nums.length;

        for(int i=0; i<nums.length; i++){
            if(nums[i] > nums[(i+1)%size]){
                dec++;
            }

            if(dec > 1){
                return false;
            }

        }

        return true;
        
    }
}