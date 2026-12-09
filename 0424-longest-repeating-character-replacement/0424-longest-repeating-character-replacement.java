class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character,Integer> m = new HashMap<>();

        int l = 0,r = 0,maxf = 0,ans = 0;

        while(r < s.length()){
            char c = s.charAt(r);

            m.put(c,m.getOrDefault(c, 0) + 1);
            maxf = Math.max(maxf,m.getOrDefault(c,0));

            while((r - l + 1) - maxf > k){
                char c2 = s.charAt(l);
                m.put(c2,m.get(c2) - 1);
                l++;
            }

            ans = Math.max(ans,r - l + 1);
            r++;
        }

        return ans;
    }
}