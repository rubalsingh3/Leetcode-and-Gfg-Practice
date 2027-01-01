class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;

        List<List<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[n];

        // graph
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] p : prerequisites){
            int courses = p[0];
            int pre = p[1];

            graph.get(pre).add(courses);

            indegree[courses]++;
        }

        // add all nodes with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }

        int count = 0;

        // BFS
        while(!q.isEmpty()){
            int node = q.poll();
            count++;

            for(int neigh : graph.get(node)){
                indegree[neigh]--;

                if(indegree[neigh] == 0){
                    q.offer(neigh);
                }
            }            
        }
        return count == n;
    }
}