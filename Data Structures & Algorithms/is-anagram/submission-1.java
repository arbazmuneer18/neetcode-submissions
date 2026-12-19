class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        String s1 = sort(s);
        String s2 = sort(t);
        if(s1.equals(s2)){
            return true;
        }
        return false;
    }

    public static String sort(String s){
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }
}
