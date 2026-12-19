class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //sort each string
        //store as key and value
        Map<String, List<String>> anagrams = new HashMap();
        for(String str: strs) {
            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            
            String key = new String(ch);

            anagrams.computeIfAbsent(key, k -> new ArrayList<>())
                    .add(str);
        }
        return new ArrayList<>(anagrams.values());
    }
}
