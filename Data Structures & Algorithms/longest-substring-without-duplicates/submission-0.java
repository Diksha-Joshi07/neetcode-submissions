class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for(int right = 0 ; right < s.length(); right++){
            while(!set.add(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            int currentLen = right - left + 1;
            maxLength = Math.max(maxLength, currentLen);     
        }
        return maxLength;
    }
}
