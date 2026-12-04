class Solution {
    public int[] twoSum(int[] nums, int target) {
      HashMap<Integer,Integer>map=new HashMap<>();
      for(int i=0;i<nums.length;i++){
        map.put(nums[i],i);
      }
      int arr[]=new int[2];
       for(int i=0;i<nums.length;i++){
        int num=nums[i];
        int rem=target-num;
        if(map.containsKey(rem)){
            if(map.get(rem)==i)continue;     //special case for duplicate
            return new int[]{i,map.get(rem)};
        }
       }

return new int[]{};
    }
}