class Solution {
    public int largestAltitude(int[] gain) {
      int max=0;
      int y=0;
      for(int i=0;i<gain.length;i++){
        max=max+gain[i];
        y=Math.max(y,max);
      } 
       return y; 
    }
   
}