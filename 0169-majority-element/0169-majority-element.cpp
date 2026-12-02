class Solution {
public:
    int majorityElement(vector<int>& nums) {
        int ans = nums.size() / 2;
        unordered_map<int,int> m;

        for(int val:nums){
            if(m[val] >= ans){
                return val;
            }

            m[val] += 1;
        }

        return -1;
        
    }
};