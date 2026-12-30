class Solution {
    public boolean isOneEditDistance(String s, String t) {

        int lenS = s.length();
        int lenT = t.length();

        if(s.equals(t)){
            return false;
        }

        if(Math.abs(lenS-lenT) > 1){
            return false;
        }

        int allowedInsert = 0;
        int allowedRemove = 0;
        int allowedSwap = 0;

        if(lenS < lenT){
            allowedInsert = 1;
        }else if(lenS > lenT){
            allowedRemove = 1;
        }else{
            allowedSwap = 1;
        }
        

        int i=0; int j = 0;

        while(i<s.length() && j<t.length()){
            if(s.charAt(i) == t.charAt(j)){
                i++;
                j++;
            }else{
                if(allowedInsert > 0){
                    j++;
                    allowedInsert--;
                }else if(allowedRemove > 0){
                    i++;
                    allowedRemove--;
                }else if(allowedSwap > 0){
                    i++;
                    j++;
                    allowedSwap--;
                }else{
                    return false;
                }
            }
        }

        return true;
    }
}
