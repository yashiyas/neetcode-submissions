class Solution {
    public int smallestChair(int[][] times, int targetFriend) {

        List<Friend> friends = new ArrayList();

        PriorityQueue<int[]> occupied = new PriorityQueue<>((a,b)->a[1]-b[1]);
        PriorityQueue<int[]> available = new PriorityQueue<>((a,b)->a[0]-b[0]);

        for(int i =0; i<times.length; i++){
            Friend friend = new Friend(i, times[i][0], times[i][1]);
            friends.add(friend);
        }

        Collections.sort(friends, (a,b)->a.start-b.start);

        int lastestChair = 0;

        available.offer(new int[]{0,0});

        int i = 0;

        while(i < friends.size()){
            Friend currFriend = friends.get(i);
            int currTime = currFriend.start;

            while(!occupied.isEmpty() && occupied.peek()[1] <= currTime){
                int[] chair = occupied.poll();                
                available.add(chair);
            }


            if(!available.isEmpty()){
                int[] chair = available.poll();

                if(currFriend.index == targetFriend){
                    return chair[0];
                }
                chair[1] = currFriend.end;
                occupied.offer(chair);
                i++;
                continue;
            }

            lastestChair++;

            int[] chair = new int[]{lastestChair, currFriend.end};
            occupied.offer(chair);
             if(currFriend.index == targetFriend){
                    return chair[0];
                }
            i++;
        }

        return -1;

       



    }

    class Friend{
        int index;
        int start;
        int end;

        Friend(int f, int s, int e){
            this.index = f;
            this.start = s;
            this.end = e;
        };
    }
}
