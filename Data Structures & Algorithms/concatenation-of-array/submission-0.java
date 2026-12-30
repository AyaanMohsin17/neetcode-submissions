class Solution {
    public int[] getConcatenation(int[] nums) {
        int ans[]=new int[nums.length*2];
        int n=nums.length;
        for(int i=0;i<ans.length;i++){
            if(i<nums.length){ans[i]=nums[i];}
            else{ans[i]=nums[i-n];}
        }
        return ans;
    }
}