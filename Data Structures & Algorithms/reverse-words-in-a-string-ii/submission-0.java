class Solution {
    public void reverseWords(char[] s) {

        int start = 0;
        int end = 0;

        for(int i=0; i<s.length; i++){
            end = i;
            if(s[i] == ' '){
                reverse(s,start,end-1);
                start = i+1;
            }
        }

        if(end > start){
            reverse(s,start,end);
        }

        reverse(s,0,s.length-1);


        
    }

    private void reverse(char[] s, int start, int end){
        while(start <= end){
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }
    }
}
