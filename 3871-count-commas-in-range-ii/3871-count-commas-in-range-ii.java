class Solution {
    public long countCommas(long n) {
        long jama=0;
        long taiyr=1000;
        int dott=1;
        while(taiyr<=n){
            long khatma=taiyr*1000-1;
            if(khatma>n){
                khatma=n;
                
            }
            jama+=(khatma-taiyr+1)*dott;
            taiyr*=1000;
            dott++;
        }
        return jama;
        
    }
}