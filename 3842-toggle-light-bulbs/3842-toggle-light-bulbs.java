class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] chalu=new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int pyr=bulbs.get(i);
            chalu[pyr]=!chalu[pyr];
        }
        
        List<Integer> st=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(chalu[i]){
                st.add(i);
            }
        }
        return st;
        
    }
}