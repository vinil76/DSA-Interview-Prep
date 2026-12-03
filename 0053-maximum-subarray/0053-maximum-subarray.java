class Solution {
    public int maxSubArray(int[] nums) {
        int ans = Integer.MIN_VALUE,cur = 0;

        for(int val: nums){
            // cur += val;
            // ans = Math.max(ans,cur);

            // if(cur < 0){
            //     cur = 0;
            // }

            cur = Math.max(cur + val,val);
            ans = Math.max(ans,cur);
        }

        return ans;
    }
}