class Solution {
    public int minCost(int[][] grid) {
        int n=grid.length;
        int p=grid[0].length;
        boolean[][][]ashu=new boolean[n][p][1024];
        ashu[0][0][grid[0][0]]=true;
        for(int i=0;i<n;i++){
            for(int j=0;j<p;j++){
                for(int x=0;x<1024;x++){
                    if(!ashu[i][j][x]) continue;
                    if(i+1<n){
                        ashu[i+1][j][x^grid[i+1][j]]=true;
                        
                    }
                    if(j+1 <p){
                        ashu[i][j+1][x^grid[i][j+1]]=true;
                    }
                }
            }
        }
        for(int x=0;x<1024;x++){
            if(ashu[n-1][p-1][x]){
                return x;
            }
        }
        return -1;
        
    }
}