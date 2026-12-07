class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int a=nums.length*2;
        int res[]=new int[a];
        for(int i=0;i<nums.length;i++)
        {
            res[i]=nums[i];
            res[i+n]=nums[i];

        }
        return res;
    }
}