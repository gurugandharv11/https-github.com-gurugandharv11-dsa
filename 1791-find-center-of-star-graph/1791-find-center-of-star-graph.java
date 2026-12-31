//class Solution {
   // public int findCenter(int[][] edges) {
      //  int n = edges.length + 1;
       // int[][] adj = new int[n+1][n+1];
        //for(int i = 0; i < edges.length; i++) {
            //int u = edges[i][0];
           // int v = edges[i][1];
           // adj[u][v] = 1;
           // adj[v][u] = 1;
        //`}
        //for(int i = 1; i <= n; i++) {
           // int count = 0;
            //for(int j = 1; j <= n; j++) {
             //   count += adj[i][j];}
           // if(count == n - 1)
               // return i;
       // }

       // return -1;
    //}//
//}
// indegree s 
class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] indegree = new int[n+1];
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            indegree[u]++;
            indegree[v]++;
        }
        for(int i = 1; i <= n; i++) {
            if(indegree[i] == n - 1)
                return i;
        }

        return -1;
    }
}
