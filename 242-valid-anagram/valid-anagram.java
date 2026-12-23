class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length()!=t.length()){
            return false;
        }
        char[] char_str1= s.toCharArray();
        char[] char_str2= t.toCharArray();
        Arrays.sort(char_str2);
        Arrays.sort(char_str1);
        return Arrays.equals(char_str1, char_str2);
        
    }
}