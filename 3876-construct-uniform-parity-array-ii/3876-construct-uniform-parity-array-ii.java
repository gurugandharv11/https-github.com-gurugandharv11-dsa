class Solution {
    public boolean uniformArray(int[] nums1) {
        Arrays.sort(nums1);
        return as(nums1,0) ||as(nums1,1);
    }
    boolean as(int []nums1, int guru){
        int jaa=0;
        int paa=0;
        for(int i=0;i<nums1.length;i++){
            int pyr=nums1[i]%2;
            if(pyr!=guru){
                int jar=pyr^guru;
                if((jar==0 &&jaa==0) ||(jar==1 &&paa==0)){
                    return false;
                }}
            if(pyr==0) jaa++;
            else  paa++;
            }
            return true;
        }
    }