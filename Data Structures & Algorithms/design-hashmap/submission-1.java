class MyHashMap {

    int[] map;
    int size;


    public MyHashMap() {
        this.map = new int[1000001];
        Arrays.fill(map,-1);
        this.size = 0;
    }
    
    public void put(int key, int value) {
        if(map[key] == -1){
            size++;
        }
        map[key] = value;
    }
    
    public int get(int key) {
        return map[key];
    }
    
    public void remove(int key) {
        if(map[key] != -1){
            size--;
            map[key] = -1;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */