class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(n==0)return false;
        if(source==destination)return true;
        ArrayList<ArrayList<Integer>> gp=new ArrayList<>();
        for(int i=0;i<n;i++){
            gp.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            gp.get(u).add(v);
            gp.get(v).add(u);
        }
        Deque<Integer>q=new LinkedList<>();
        q.add(source);
        boolean[] visited=new boolean[n];
        visited[source]=true;
        while(!q.isEmpty()){
            int temp=q.poll();
            if(temp==destination) return true;
            for(int neighbour:gp.get(temp)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }
        }
        return false;
    }
}