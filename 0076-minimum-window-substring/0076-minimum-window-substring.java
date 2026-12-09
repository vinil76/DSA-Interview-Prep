class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> m = new HashMap<>();

        int l = 0,r = 0;
        int mlen = Integer.MAX_VALUE,sInd = -1;
        int count = 0;

        for(char c: t.toCharArray()){
            m.put(c,m.getOrDefault(c,0) + 1);
        }

        while(r < s.length()){
            char c = s.charAt(r);

            if(m.getOrDefault(c,0) > 0){
                count += 1;
            }

            m.put(c,m.getOrDefault(c,0) - 1);

            while(count == t.length()){
                char c1 = s.charAt(l);
                if(r - l + 1 < mlen){
                    mlen = r - l + 1;
                    sInd = l;
                }

                m.put(c1,m.getOrDefault(c1,0) + 1);

                if(m.get(c1) > 0){
                    count -= 1;
                }
                l++;
            }
            r++;
        }
        return (sInd == -1) ? "" : s.substring(sInd,sInd + mlen); 
    }
}