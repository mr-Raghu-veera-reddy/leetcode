import java.util.*;

class Solution {
    public long findPermutationDifference(String s, String t) {

        Queue<Integer>[] positions = new LinkedList[26];

        for (int i = 0; i < 26; i++) {
            positions[i] = new LinkedList<>();
        }

        // Store indices of each character in s
        for (int i = 0; i < s.length(); i++) {
            positions[s.charAt(i) - 'a'].offer(i);
        }

        long ans = 0;

        // Match each character in t with its earliest unused position
        for (int j = 0; j < t.length(); j++) {
            int ch = t.charAt(j) - 'a';

            int i = positions[ch].poll();

            ans += Math.abs(i - j);
        }

        return ans;
    }
}