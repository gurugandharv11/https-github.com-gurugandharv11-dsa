class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int[]ashuq=new int[n];
        ashuq[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            if(nums[i]<ashuq[i+1]) ashuq[i]=nums[i];
            else ashuq[i]=ashuq[i+1];
        }
        int gur=nums[0];
        for(int i=0;i<n;i++){
            if(nums[i]>gur) gur=nums[i];
            int kht=gur-ashuq[i];
            if(kht<=k) return i;
        }
        return -1;
        
    }
}