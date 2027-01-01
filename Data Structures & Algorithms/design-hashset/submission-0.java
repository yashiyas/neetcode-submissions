class MyHashSet {

    int[] set;
    int size;

    public MyHashSet() {

        this.set = new int[1000001];
        Arrays.fill(set, -1);
        this.size = 0;
        
    }
    
    public void add(int key) {
        if(set[key] != 0){
            size++;
        }
        set[key] = 0;
    }
    
    public void remove(int key) {

        if(set[key] == 0){
            set[key] = -1;
            size--;
        }
        
    }
    
    public boolean contains(int key) {
        return set[key] == 0;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */