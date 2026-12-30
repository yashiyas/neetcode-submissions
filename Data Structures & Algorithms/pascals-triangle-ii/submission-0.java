class Solution {
    public List<Integer> getRow(int rowIndex) {

        if(rowIndex == 0){
            return List.of(1);
        }

        List<Integer> prevList = getRow(rowIndex-1);
        List<Integer> currList = new ArrayList();

        int addElement = 0;

        for(int i=0; i<prevList.size(); i++){
            currList.add(addElement+prevList.get(i));
            addElement = prevList.get(i);
        }

        currList.add(addElement);
        return currList;
        
    }
}