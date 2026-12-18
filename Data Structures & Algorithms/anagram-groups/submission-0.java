class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> mp = new HashMap<>();
        for(int i = 0 ; i < strs.length; i++){
                char[] chars = strs[i].toCharArray();
                Arrays.sort(chars);
                String key = new String(chars);
                mp.putIfAbsent(key, new ArrayList<>());
                mp.get(key).add(strs[i]);
        }
        return new ArrayList<>(mp.values());
    }
}
