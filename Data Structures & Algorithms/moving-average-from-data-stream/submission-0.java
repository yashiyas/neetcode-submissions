class MovingAverage {

    int size;
    int currSum;
    Deque<Integer> deq;

    public MovingAverage(int size) {
        this.deq = new ArrayDeque();
        this.size = size;
        this.currSum = 0;

    }
    
    public double next(int val) {

        while(deq.size() >= size){
            currSum = currSum - deq.pollFirst();
        }

        currSum+=val;
        deq.addLast(val);

        return currSum/(double) deq.size();
        
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * MovingAverage obj = new MovingAverage(size);
 * double param_1 = obj.next(val);
 */
