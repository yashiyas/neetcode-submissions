class Solution {

    Map<Character, List<Character>> digitCharMap = new HashMap();

    public List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList();

        buildCharMap();

        if(digits.length() == 0){
            return ans;
        }

        StringBuilder curr = new StringBuilder();

        solve(curr, digits, 0, ans);

        return ans;

        
    }

    private void solve(StringBuilder curr, String digits, int index, List<String> ans){

        if(index == digits.length()){
            ans.add(curr.toString());
            return;
        }

        List<Character> currCharList = digitCharMap.get(digits.charAt(index));

        for(int i=0; i<currCharList.size(); i++){
            curr = curr.append(currCharList.get(i));

            solve(curr, digits, index+1, ans);

            curr.deleteCharAt(curr.length() - 1);
        }



    }

    private void buildCharMap(){

        digitCharMap.put('2', List.of('a', 'b', 'c'));

        digitCharMap.put('3', List.of('d', 'e', 'f'));

        digitCharMap.put('4', List.of('g', 'h', 'i'));

        digitCharMap.put('5', List.of('j', 'k', 'l'));

        digitCharMap.put('6', List.of('m', 'n', 'o'));

        digitCharMap.put('7', List.of('p', 'q', 'r', 's'));

        digitCharMap.put('8', List.of('t', 'u', 'v'));

        digitCharMap.put('9', List.of('w', 'x', 'y', 'z'));

    }
}
