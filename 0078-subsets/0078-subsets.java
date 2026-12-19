class Solution {
    public void subset(int index,int[] nums,List<List<Integer>> ans,List<Integer> temp){
        if(index >= nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[index]);
        subset(index + 1,nums,ans,temp);

        temp.remove(temp.size() - 1);
        subset(index + 1,nums,ans,temp);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        subset(0,nums,ans,temp);

        return ans;
    }
}