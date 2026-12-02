class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] vis = new boolean[n];

        dfs(rooms, 0, vis);

        for(boolean check : vis){
            if(check == false) return false;
        }

        return true;
    }
    public void dfs(List<List<Integer>> rooms, int src, boolean[] vis){
        vis[src] = true;

        for(int n : rooms.get(src)){
            if(!vis[n]) dfs(rooms, n, vis);
        }
    }
}