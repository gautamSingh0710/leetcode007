class Solution {
    public int maxFrequencyElements(int[] nums) {
      HashMap<Integer, Integer> map = new HashMap<>();
      for(int j:nums){
           map.put(j,map.getOrDefault(j,0)+1);
            }
      int max=0;

        for(int i:map.keySet()){
                max=Math.max(max,map.get(i));
        }
       int count=0;
       for(int i:map.keySet()){
        if(map.get(i)==max){
          count+=map.get(i);
        }
       }
       return count;
    }
}