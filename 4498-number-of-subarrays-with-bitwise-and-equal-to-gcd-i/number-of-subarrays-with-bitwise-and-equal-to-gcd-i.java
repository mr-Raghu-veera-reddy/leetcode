import java.util.*;

class Solution {
    public long countSubarrays(int[] nums) {

        Map<Long, Long> prev = new HashMap<>();
        long ans = 0;

        for (int num : nums) {

            Map<Long, Long> curr = new HashMap<>();

            // Single-element subarray
            long key = ((long) num << 32) | (num & 0xffffffffL);
            curr.put(key, 1L);
            ans++;

            // Extend all previous subarrays
            for (Map.Entry<Long, Long> entry : prev.entrySet()) {

                long oldKey = entry.getKey();
                long count = entry.getValue();

                int and = (int) (oldKey >> 32);
                int gcd = (int) oldKey;

                int newAnd = and & num;
                int newGcd = gcd(gcd, num);

                long newKey = ((long) newAnd << 32)
                            | (newGcd & 0xffffffffL);

                curr.merge(newKey, count, Long::sum);

                if (newAnd == newGcd) {
                    ans += count;
                }
            }

            prev = curr;
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}