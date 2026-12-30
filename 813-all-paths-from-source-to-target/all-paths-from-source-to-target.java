class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(graph, res, path, 0);

        return res;
    }
    public void dfs(int[][] graph, List<List<Integer>> res,                    List<Integer>path, int node){
        // add current node to path
        path.add(node);

        // target reached
        if(node == graph.length -1){
            res.add(new ArrayList<>(path));
            path.remove(path.size() -1);
            return;
        }

        // explore all neighbours
        for(int neigh : graph[node]){
            dfs(graph, res, path, neigh);
        }

        // backtrack
        path.remove(path.size() -1);
    }
}