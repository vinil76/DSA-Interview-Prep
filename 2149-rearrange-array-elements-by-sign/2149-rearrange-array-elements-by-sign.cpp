class Solution {
public:
    vector<int> rearrangeArray(vector<int>& nums) {
        vector<int> ans(nums.size());

        int pos = 0;
        int neg = 1;

        for(int val:nums){
            if(val > 0){
                ans[pos] = val;
                pos += 2;
            }else{
                ans[neg] = val;
                neg += 2;
            }
        }
        
        return ans;
    }
};