import java.util.*;

class Solution {

    class State {
        int and, gcd, left, right;

        State(int and, int gcd, int left, int right) {
            this.and = and;
            this.gcd = gcd;
            this.left = left;
            this.right = right;
        }
    }

    class Fenwick {
        int n;
        long[] slope, intercept;

        Fenwick(int n) {
            this.n = n;
            slope = new long[n + 2];
            intercept = new long[n + 2];
        }

        void add(long[] bit, int idx, long val) {
            for (int i = idx + 1; i < bit.length; i += i & -i) {
                bit[i] += val;
            }
        }

        void rangeAdd(int l, int r, long a, long b) {
            if (l > r) return;

            add(slope, l, a);
            add(intercept, l, b);

            add(slope, r + 1, -a);
            add(intercept, r + 1, -b);
        }

        long sum(long[] bit, int idx) {
            long res = 0;

            for (int i = idx + 1; i > 0; i -= i & -i) {
                res += bit[i];
            }

            return res;
        }

        long query(int idx) {
            return sum(slope, idx) * idx
                 + sum(intercept, idx);
        }
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public long[] countSubarrays(int[] nums, int[][] queries) {

        int n = nums.length;
        int q = queries.length;

        long[] ans = new long[q];

        // Sort queries by right endpoint
        long[] order = new long[q];

        for (int i = 0; i < q; i++) {
            order[i] = ((long) queries[i][1] << 32)
                     | (i & 0xffffffffL);
        }

        Arrays.sort(order);

        Fenwick bit = new Fenwick(n);

        List<State> prev = new ArrayList<>();

        int k = 0;

        for (int r = 0; r < n; r++) {

            List<State> curr = new ArrayList<>();

            // Single-element subarray
            curr.add(new State(nums[r], nums[r], r, r));

            // Extend previous subarrays
            for (State s : prev) {

                int newAnd = s.and & nums[r];
                int newGcd = gcd(s.gcd, nums[r]);

                State last = curr.get(curr.size() - 1);

                // Merge identical adjacent states
                if (last.and == newAnd && last.gcd == newGcd) {

                    last.left = s.left;

                } else {

                    curr.add(new State(
                        newAnd,
                        newGcd,
                        s.left,
                        s.right
                    ));
                }
            }

            // Add contributions of valid states
            for (State s : curr) {

                if (s.and == s.gcd) {

                    int L = s.left;
                    int R = s.right;

                    long len = R - L + 1;

                    // Constant contribution: l <= L
                    bit.rangeAdd(0, L, 0, len);

                    // Linear contribution: L < l <= R
                    bit.rangeAdd(L + 1, R, -1, R + 1);
                }
            }

            prev = curr;

            // Answer queries whose right endpoint is r
            while (k < q) {

                int id = (int) order[k];

                if (queries[id][1] != r) {
                    break;
                }

                int l = queries[id][0];

                ans[id] = bit.query(l);

                k++;
            }
        }

        return ans;
    }
}