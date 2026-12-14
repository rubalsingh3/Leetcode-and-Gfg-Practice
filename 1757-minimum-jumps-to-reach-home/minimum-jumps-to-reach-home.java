class Solution {
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        // store forbidden positons
        HashSet<Integer> set = new HashSet<>();

        int max = x;
        for(int n : forbidden){
            set.add(n);
            max = Math.max(max, n);
        }

        // Upper bound -- limit
        int limit = max + a + b;

        // vis[pos][0] = last jump was forward
        // vis[pos][1] = last jump was backward
        boolean[][] vis = new boolean[limit + 1][2];

        Queue<int[]> q = new LinkedList<>();
        
        // position, jumps, lastBackward
        q.offer(new int[]{0,0,0});
        vis[0][0] = true;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int pos = curr[0];
            int jumps = curr[1];
            int lastBackward = curr[2];

            // destination reached
            if(pos == x) return jumps;

            // forward jump
            int forward = pos + a;

            if(forward <= limit && !set.contains(forward) && !vis[forward][0]){
                vis[forward][0] = true;
                q.offer(new int[]{forward, jumps + 1, 0});
            }

            // backward jump
            int backward = pos - b;
            
            if(lastBackward == 0 && backward >= 0 && !set.contains(backward) && !vis[backward][1]){
                vis[backward][1] = true;
                q.offer(new int[]{backward, jumps + 1, 1});
            }
        }
        return -1;
    }
}