class Solution {
    public String minWindow(String s, String t) {

        int l = 0;
        int r = 0;

        int[] ans = new int[2];

        int len = Integer.MAX_VALUE;

        Set<Character> haveSet = new HashSet();

        Map<Character, Integer> tFreq = new HashMap();

        for(int i=0; i<t.length(); i++){
            char curr = t.charAt(i);
            int freq = tFreq.getOrDefault(curr, 0)+1;
            tFreq.put(curr, freq);
        }

        int need = tFreq.size();

        Map<Character, Integer> windowFreq = new HashMap();




        while(r < s.length()){
            char curr = s.charAt(r);
            int freq = windowFreq.getOrDefault(curr,0) +1;

            windowFreq.put(curr, freq);

            if(windowFreq.get(curr).equals( tFreq.getOrDefault(curr,0))){
                haveSet.add(curr);
            }

            while(haveSet.size() == need){
                int currLen = r-l+1; 
                if(currLen <= len){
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
                if(haveSet.contains(currL)){
                    if(windowFreq.getOrDefault(currL,0) < tFreq.get(currL)){
                        haveSet.remove(currL);
                    }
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


}