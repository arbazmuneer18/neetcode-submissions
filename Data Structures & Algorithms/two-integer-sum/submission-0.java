class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> maps = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int num = target - nums[i];
            if(maps.containsKey(num)){
                return new int[]{maps.get(num), i};
            }
            maps.put(nums[i], i);
        }
        return new int[]{};
    }
}
