class Solution {
    public int sumCounts(List<Integer> nums) {
        int sum=0;
        for(int i=0;i<nums.size();i++){
            Set set=new HashSet<Integer>();
            int count=0;
            for(int j=i;j<nums.size();j++){
                if(!set.contains(nums.get(j))){
                    count++;
                }
                set.add(nums.get(j));
                sum+=count*count;
            }
        }
        return sum;
    }
}
