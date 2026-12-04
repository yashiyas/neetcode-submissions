class Solution {
    public String minWindow(String s, String t) {

        int l = 0;
        int r = 0;

        int[] ans = new int[2];

        int len = Integer.MAX_VALUE;

        Map<Character, Integer> tFreq = new HashMap();

        for(int i=0; i<t.length(); i++){
            char curr = t.charAt(i);
            int freq = tFreq.getOrDefault(curr, 0)+1;
            tFreq.put(curr, freq);
        }

        Map<Character, Integer> windowFreq = new HashMap();


        while(r < s.length()){
            char curr = s.charAt(r);
            int freq = windowFreq.getOrDefault(curr,0) +1;

            windowFreq.put(curr, freq);

            while(isValidWindow(windowFreq, tFreq)){
                int currLen = r-l+1;
                if(currLen < len){
                    len = currLen;
                    ans[0] = l;
                    ans[1] = r; 
                }
                char currL = s.charAt(l);
                int lFreq = windowFreq.get(currL) - 1;
                if(lFreq == 0){
                    windowFreq.remove(currL);
                }else{
                    windowFreq.put(currL, lFreq);
                }
                l++;
            }
            r++;
        }

        if(len == Integer.MAX_VALUE){
            return "";
        }

        return s.substring(ans[0], ans[1]+1);
        
    }

    private boolean isValidWindow(Map<Character, Integer> window, Map<Character, Integer> target)
    {
        if(window.size() < target.size()){
            return false;
        }

        for(Map.Entry<Character,Integer> entry: target.entrySet()){
            char curr = entry.getKey();
            if(!window.containsKey(curr)){
                return false;
            }

            if(window.get(curr) < entry.getValue()){
                return false;
            }
        }
        return true;
    }
}