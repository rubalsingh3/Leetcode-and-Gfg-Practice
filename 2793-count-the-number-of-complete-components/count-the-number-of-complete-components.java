class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        // adjacency list
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(var e : edges){
            int u = e[0];
            int v = e[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        int res = 0;

        for(int i = 0; i < n; i++){
            if(vis[i]) continue;
            
            int[] count = new int[2];

            dfs(adj, vis, i, count);

            int v = count[0];
            int e = count[1] / 2;

            if(v * (v-1) / 2 == e) res++;
        }
        return res;
    }
    public void dfs(List<List<Integer>> adj, boolean[] vis, int node, int[] count){
        vis[node] = true;

        count[0]++;
        count[1] += adj.get(node).size();

        for(int neigh : adj.get(node)){
            if(!vis[neigh]){
                dfs(adj, vis, neigh, count);
            }
        }
    }
}