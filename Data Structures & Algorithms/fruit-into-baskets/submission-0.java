class Solution {
    public int totalFruit(int[] fruits) {

        int l = 0;
        int r = 0;

        int n = fruits.length;

        int ans =0;

        Map<Integer,Integer> fruitTypeFreq = new HashMap();

        while(r < n){
            int freq = fruitTypeFreq.getOrDefault(fruits[r], 0)+1;
            fruitTypeFreq.put(fruits[r], freq);

            if(fruitTypeFreq.size() <=2){
                // valid Window
                ans = Math.max(ans, (r-l+1));
                r++;
            }else{
                while(fruitTypeFreq.size() >2){
                    int newFreq = fruitTypeFreq.get(fruits[l]) - 1;
                    if(newFreq == 0){
                        fruitTypeFreq.remove(fruits[l]);
                    }else{
                        fruitTypeFreq.put(fruits[l], newFreq);
                    }
                    l++;
                }
                r++;
            }

        }

        return ans;
        
    }
}