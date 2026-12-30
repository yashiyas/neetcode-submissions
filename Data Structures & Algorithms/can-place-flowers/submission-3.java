class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        int size = flowerbed.length;

        int i=0;

        while(n>0 && i<size){
            if(flowerbed[i] == 1){
                i = i+2;
            }else{
                if(i+1>size-1 || flowerbed[i+1] != 1){
                    n--;
                    i = i+2;
                }else{
                    i++;
                }
            }
        }

        return n==0;
        
    }
}