class Solution {
    public String minWindow(String s, String t) {
        int sourceLength = s.length();
        int targetLength = t.length();

        if (sourceLength < targetLength)
            return "";
        if (s.equals(t))
            return s;

        int minWindowS = -1;
        int minWindowL = sourceLength + 1;
        int validCount = 0;
        int left = 0;
        int[] windowFreq = new int[128];
        int[] tFreq = new int[128];
        for (int i = 0; i < targetLength; i++) {
            tFreq[t.charAt(i)]++;
        }
        for (int right = 0; right < sourceLength; right++) {
            char rch = s.charAt(right);
            windowFreq[rch]++;
            if (windowFreq[rch] <= tFreq[rch])
                validCount++;

            while (validCount == targetLength) {
                char lch = s.charAt(left);
                if (right - left + 1 < minWindowL) {
                    minWindowL = right - left + 1;
                    minWindowS = left;
                }
                if (windowFreq[lch] <= tFreq[lch])
                    validCount--;
                windowFreq[lch]--;
                left++;
            }
        }

        return minWindowS<0?"":s.substring(minWindowS,minWindowS+minWindowL);
    }
}