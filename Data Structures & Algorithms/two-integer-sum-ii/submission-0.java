class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = numbers.length-1;
        int i = 0;
        while(i<l){
            int sum = numbers[i] + numbers[l];
            if(sum>target) {
                l--;
            } else if(sum<target){
                i++;
            } else{
                return new int[]{i+1, l+1};
            }
        }
        return new int[]{};
    }
}
