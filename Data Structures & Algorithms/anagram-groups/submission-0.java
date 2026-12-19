class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> ga = new HashMap<>();
        for(String s: strs){
            String sorted = sort(s);
            ga.computeIfAbsent(sorted, k -> new ArrayList<>()).add(s);
        }
         return new ArrayList<>(ga.values());
    }

    public static String sort(String s){
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }
}
