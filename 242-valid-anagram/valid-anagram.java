class Solution {
    public boolean isAnagram(String s, String t) {

        int slen=s.length();
        int tlen=t.length();
        if(slen!=tlen){
            return false;
        }

        int[] count =new int[26];
        for(int i=0;i<slen;i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }
        for(int x:count){
            if(x!=0){
                return false;
            }
        }
        return true;









        // Map<Character,Integer> map= new HashMap<>();
        // for(int i=0;i<slen;i++){
        //     char sc=s.charAt(i);
        //     char tc=t.charAt(i);
        //     map.put(sc,map.getOrDefault(sc,0)+1);
        //     map.put(tc,map.getOrDefault(tc,0)-1);
        // }

        // for(int value:map.values()){
        //     if(value!=0){
        //         return false;
        //     }
        // }
        // return true;








        
        // if(s.length()!=t.length()){
        //     return false;
        // }
        // char[] char_str1= s.toCharArray();
        // char[] char_str2= t.toCharArray();
        // Arrays.sort(char_str2);
        // Arrays.sort(char_str1);
        // return Arrays.equals(char_str1, char_str2);
        
    }
}