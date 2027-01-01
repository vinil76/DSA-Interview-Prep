class Solution {
public:
    void combination(int index,vector<vector<int>>& ans,vector<int>& temp,int k,int n){
        if(k == 0 && n == 0){
            ans.push_back(temp);
            return;
        }

        if(n == 0 & k > 0)return;
        if(k == 0)return;


        for(int i = index;i<=9;i++){
            if(i > n){
                break;
            }

            temp.push_back(i);
            combination(i + 1,ans,temp,k - 1,n - i);
            temp.pop_back();
        }

    }
    vector<vector<int> > combinationSum3(int k, int n) {
        vector<vector<int>> ans;
        vector<int> temp;
        combination(1,ans,temp,k,n);

        return ans;

    }
};