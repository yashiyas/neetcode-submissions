class Solution {
    public int shareCandies(int[] candies, int k) {

        Map<Integer,Integer> freqMap = new HashMap();

        for(int i: candies){
            int freq = freqMap.getOrDefault(i,0) + 1;

            freqMap.put(i, freq);
        }

        for(int i=0; i<k; i++){
            int freq = freqMap.get(candies[i]) - 1;
            if(freq == 0){
                freqMap.remove(candies[i]);
            }else{
                freqMap.put(candies[i], freq);
            }
        }

        int ans = freqMap.size();
        int i = 0;

        for(int j=k; j<candies.length; j++){
            int freq = freqMap.getOrDefault(candies[i],0) + 1;
            freqMap.put(candies[i], freq);

            freq = freqMap.get(candies[j]) - 1;
            if(freq == 0){
                freqMap.remove(candies[j]);
            }else{
                freqMap.put(candies[j], freq);
            }

            ans = Math.max(ans, freqMap.size());

            i++;

        }

        return ans;



    }
}
