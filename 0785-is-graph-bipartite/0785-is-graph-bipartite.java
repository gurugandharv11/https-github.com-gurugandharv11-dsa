class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int [] color=new int[n];
        for(int i=0;i<n; i++){
            color[i]=-1; //sbko 1 s fill
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0; i<n; i++){
            if (color[i]==-1) { //visite n h
                color[i]=0;
                q.add(i);
                while(!q.isEmpty()){
                    int node=q.poll();
                    for(int j=0; j<graph[node].length;j++){
                        int nt=graph[node][j];
                        if(color[nt]==-1){
                            color[nt]=1-color[node];
                            q.add(nt);                       
                    }
                    else if(color[nt]==color[node]){
                        return false;
                    }
                }

            }
        }}
        return true;
        
}}