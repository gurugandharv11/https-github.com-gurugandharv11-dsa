class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int[]ashu=new int[n];
        int[]guru=new int[n];
        ashu[0]=nums[0];
        for(int i=1;i<n;i++){
            if(nums[i]>ashu[i-1]) ashu[i]=nums[i];
            else ashu[i]=ashu[i-1];
            
        }
        guru[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            if(nums[i]<guru[i+1]) guru[i]=nums[i];
            else guru[i]=guru[i+1];
        }
        for(int i=0;i<n;i++){
            int ht=ashu[i]-guru[i];
            if(ht<=k) return i;
        }
        return -1;
        
    }
}