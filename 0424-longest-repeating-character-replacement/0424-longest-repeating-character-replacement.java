class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;
        int maxLen=0;
        int maxFreq=0;

        Map<Character,Integer> map=new HashMap<>();
        for(int right=0;right<s.length();right++)
        {
            char rch=s.charAt(right);
            map.put(rch,map.getOrDefault(rch,0)+1);
            maxFreq=Math.max(maxFreq,map.get(rch));

            while((right-left+1)-maxFreq>k){
                map.put(s.charAt(left),map.getOrDefault(s.charAt(left),0)-1);
                left++;
            }

            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}