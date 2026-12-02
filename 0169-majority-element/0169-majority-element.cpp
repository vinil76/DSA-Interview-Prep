class Solution {
public:
    int majorityElement(vector<int>& nums) {
        // int ans = nums.size() / 2;
        // unordered_map<int,int> m;

        // for(int val:nums){
        //     if(m[val] >= ans){
        //         return val;
        //     }

        //     m[val] += 1;
        // }

        // return -1;

        int candidates = 0, count = 0;

        for(int val: nums){
            if(count == 0){
                candidates = val;
                //count += 1;
            }

            if(candidates == val){
                count += 1;
            }else{
                count -= 1;
            }
        }
        return candidates;
    }
};