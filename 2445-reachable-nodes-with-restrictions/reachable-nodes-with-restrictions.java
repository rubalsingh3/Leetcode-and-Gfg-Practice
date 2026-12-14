class Solution {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        // adjacencey list
        ArrayList<Integer>[] adj = new ArrayList[n];

        for(int i = 0; i < n; i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] e : edges){
            int u = e[0];
            int v = e[1];

            adj[u].add(v);
            adj[v].add(u);
        }

        // restricted nodes
        boolean[] blocked = new boolean[n];

        for(int node : restricted){
            blocked[node] = true;
        }

        // visited nodes
        boolean[] vis = new boolean[n];

        return dfs(adj, 0, blocked, vis);
    }
    public int dfs(ArrayList<Integer>[] adj, int node, boolean[] blocked, boolean[] vis){
        vis[node] = true;
        
        int count = 1;

        for(int neigh : adj[node]){
            if(!blocked[neigh] && !vis[neigh]){
                count += dfs(adj, neigh, blocked, vis);
            }
        }
        return count;
    }
}