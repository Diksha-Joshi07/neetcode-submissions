class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> required = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for(int i = 0; i < t.length(); i++){
            char c = t.charAt(i);
            required.put(c, required.getOrDefault(c, 0) + 1);
        }
        int left = 0;
        int formed = 0;
        int requiredCount = required.size();
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;
        for(int right = 0 ; right < s.length(); right++){
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);
            
            if(required.containsKey(c) &&
                window.get(c).intValue() == required.get(c).intValue()){
                    formed++;
                }
        while(formed == requiredCount){
            if(right - left + 1 < minLen){
                minLen = right - left + 1;
                startIndex = left;
            }

            char leftChar = s.charAt(left);
            window.put(leftChar, window.get(leftChar) - 1);

            if(required.containsKey(leftChar)
            && window.get(leftChar) < required.get(leftChar)){
                formed--;
            }
            left++;
        }
    }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minLen);
    }
}
