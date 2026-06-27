class Solution {
    public int[] getConcatenation(int[] nums) {
        int two = nums.length*2;
        int[] result = new int[two];
        for(int i=0; i<nums.length;i++){
            result[i]=nums[i];
            result[nums.length+i]=nums[i];
        }    
        return result;
    }
}