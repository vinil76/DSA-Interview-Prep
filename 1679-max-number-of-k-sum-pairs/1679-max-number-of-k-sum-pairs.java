class Solution {
    public int maxOperations(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = 0;

        for(int i = 0;i<nums.length;i++){
            int compliment = k - nums[i];

            if(map.getOrDefault(compliment,0) > 0){
                ans += 1;
                map.put(compliment,map.getOrDefault(compliment,0) -1);
            }else{
                map.put(nums[i],map.getOrDefault(nums[i],0) +1);
            }
        }

        return ans;
    }
}