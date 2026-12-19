class Solution {
    public boolean hasDuplicate(int[] nums) {
       Map<Integer, Integer> dups = new HashMap<>();
       for(int i=0; i<nums.length; i++){

        if(dups.containsKey(nums[i])) {
            return true;
        }
        dups.put(nums[i], i);
       }
       return false;
    }
}