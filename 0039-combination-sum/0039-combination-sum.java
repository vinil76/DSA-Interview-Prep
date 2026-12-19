class Solution {
    public void combination(int index,int[] candidates,List<List<Integer>> ans,List<Integer> temp,int sum,int target){
        if(sum > target || index >= candidates.length){
            return;
        }

        if(sum == target){
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(candidates[index]);
        sum += candidates[index];

        combination(index,candidates,ans,temp,sum,target);

        temp.remove(temp.size() - 1);
        sum -= candidates[index];

        combination(index + 1,candidates,ans,temp,sum,target);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        combination(0,candidates,ans,temp,0,target);

        return ans;
    }
}