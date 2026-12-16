<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3509 — Maximum Product of Subsequences With an Alternating Sum Equal to K

### *Dynamic Programming · Array, Hash Table, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3509** | 🔴 Hard | Array, Hash Table, Dynamic Programming | [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1.java`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1.java) · [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2.java`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2.java) · [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3.java`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers, `k` and `limit`. Your task is to find a non-empty **subsequence** of `nums` that:

  * Has an **alternating sum** equal to `k`.
  * **Maximizes** the product of all its numbers _without the product exceeding_ `limit`.



Return the _product_ of the numbers in such a subsequence. If no subsequence satisfies the requirements, return -1.

The **alternating sum** of a **0-indexed** array is defined as the **sum** of the elements at **even** indices **minus** the **sum** of the elements at **odd** indices.

**Example 1:**

**Input:** nums = [1,2,3], k = 2, limit = 10

**Output:** 6

**Explanation:**

The subsequences with an alternating sum of 2 are:

  * `[1, 2, 3]`
    * Alternating Sum: `1 - 2 + 3 = 2`
    * Product: `1 * 2 * 3 = 6`
  * `[2]`
    * Alternating Sum: 2
    * Product: 2



The maximum product within the limit is 6.

**Example 2:**

**Input:** nums = [0,2,3], k = -5, limit = 12

**Output:** -1

**Explanation:**

A subsequence with an alternating sum of exactly -5 does not exist.

**Example 3:**

**Input:** nums = [2,2,3,3], k = 0, limit = 9

**Output:** 9

**Explanation:**

The subsequences with an alternating sum of 0 are:

  * `[2, 2]`
    * Alternating Sum: `2 - 2 = 0`
    * Product: `2 * 2 = 4`
  * `[3, 3]`
    * Alternating Sum: `3 - 3 = 0`
    * Product: `3 * 3 = 9`
  * `[2, 2, 3, 3]`
    * Alternating Sum: `2 - 2 + 3 - 3 = 0`
    * Product: `2 * 2 * 3 * 3 = 36`



The subsequence `[2, 2, 3, 3]` has the greatest product with an alternating sum equal to `k`, but `36 > 9`. The next greatest product is 9, which is within the limit.

**Constraints:**

  * `1 <= nums.length <= 150`
  * `0 <= nums[i] <= 12`
  * `-10^5 <= k <= 10^5`
  * `1 <= limit <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java] BitSet DP tracking ALL products | O(N × S × L) | The 0-product trap explained 🧠 — [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1.java`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1.java)

#### 📝 Explanation

**Intuition 💡**

yo this problem is DECEPTIVE fr fr 🫠

your brain says "just track the max product at each state" but NOPE — a SMALLER intermediate product can actually survive future multiplications while the bigger one gets yeeted past the limit 💀

example: state has products {6, 30}. next element is 3. limit=50.
- 30 × 3 = 90 > 50 → ☠️ pruned
- 6 × 3 = 18 ≤ 50 → ✅ survives

and the 0 element?? absolute MENACE. it makes any product become 0 regardless of history. but you can't reach it if you pruned the intermediate states too early 🤡

**the move**: track ALL achievable products using BitSets. since limit ≤ 5000, this is totally manageable 🔥

**Approach 🏗️**

1. **State**: `(alternating_sum, parity)` → BitSet of achievable products (0 to limit)
2. **Parity**: tracks whether the next picked element is added (+) or subtracted (-)
   - parity 0 = even # elements picked → next is ADDED
   - parity 1 = odd # elements picked → next is SUBTRACTED
3. **Transitions** for element `x > 0`:
   - For each set bit `v` in BitSet: `v × x ≤ limit` → set in new state
   - If `v × x > limit` → goes to `ar` (reachability set, ignoring limit)
4. **Transitions** for element `x = 0`:
   - ANY reachable state (dp OR ar) → product becomes 0 ✅
5. **`ar` set**: tracks states reachable with products EXCEEDING limit. If we later hit a 0 element, these states can be "rescued" with product = 0
6. **Answer**: highest set bit in BitSet at target sum `k`

**Why This Matters 🎯**

This is a rare DP where **greedy state optimization (max only) is WRONG**. Interviewers LOVE testing if you understand when "optimal substructure" breaks down. The BitSet trick is reusable for any DP where you need to track sets of feasible values efficiently.

**Common Mistakes ⚠️**

| Mistake | Why It's Wrong |
|---------|---------------|
| Track only max product | Smaller product may survive future multiplications |
| Ignore the `ar` set | States with product > limit can be rescued by future 0 elements |
| Use `log()` for comparison | Unnecessary — limit ≤ 5000, track actual products |
| Forget parity tracking | Alternating sum depends on subsequence position, not array index |
| Return `product % MOD` | No mod needed — product is bounded by limit |

**Complexity**

- Time complexity: $$O(N \times S \times L)$$ where S = 2×sum(nums), L = limit. Sparse iteration makes it much faster in practice.
- Space complexity: $$O(S \times L / 64)$$ — BitSets use 64 bits per long

**Comparison of Approaches**

| Approach | Time | Space | Verdict |
|----------|------|-------|---------|
| Track max product only | O(N×S) | O(S) | ❌ WA — misses valid smaller products |
| Track all products (HashSet) | O(N×S×L) | O(S×L) | ✅ AC but slow due to boxing |
| Track all products (BitSet) | O(N×S×L/64) | O(S×L/64) | ✅ AC — optimal with bit parallelism |

**Code — Java ☕**

**Edge Cases 🧪**

- nums = [0], k=0 → answer is 0 (product of [0] = 0)
- All elements are 0 → only sum=0 achievable, product=0
- limit = 1 → only products 0 or 1 are valid
- Large alternating sums beyond range → return -1 immediately

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/solutions/8503953/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1 {
    private static final int OFFSET = 900;
    private static final int NUM_WORDS = 29; // (1800 + 1 + 63) / 64 = 29

    // Shifts reachable sums right by x (corresponds to sum - x)
    private static void shiftRight(long[] src, int x, long[] dst) {
        if (x == 0) {
            for (int w = 0; w < NUM_WORDS; w++) dst[w] |= src[w];
            return;
        }
        for (int w = 0; w < NUM_WORDS; w++) {
            long low = src[w] >>> x;
            long high = (w + 1 < NUM_WORDS) ? (src[w + 1] << (64 - x)) : 0L;
            dst[w] |= (low | high);
        }
    }

    // Shifts reachable sums left by x (corresponds to sum + x)
    private static void shiftLeft(long[] src, int x, long[] dst) {
        if (x == 0) {
            for (int w = 0; w < NUM_WORDS; w++) dst[w] |= src[w];
            return;
        }
        for (int w = 0; w < NUM_WORDS; w++) {
            long high = src[w] << x;
            long low = (w > 0) ? (src[w - 1] >>> (64 - x)) : 0L;
            dst[w] |= (high | low);
        }
    }

    public int maxProduct(int[] nums, int k, int limit) {
        // Quick check: alternating sum cannot exceed [-900, 900]
        if (Math.abs(k) > OFFSET) {
            return -1;
        }

        boolean hasZero = false;
        for (int num : nums) {
            if (num == 0) {
                hasZero = true;
                break;
            }
        }

        // =========================================================================
        // Part 1: Find maximum positive product <= limit (elements in subsequence > 0)
        // =========================================================================
        // dp[parity][product][word]
        // parity 0: odd length (next element is subtracted)
        // parity 1: even length (next element is added)
        long[][][] dp = new long[2][limit + 1][NUM_WORDS];
        long[][][] nextDp = new long[2][limit + 1][NUM_WORDS];

        int[] activeProducts = new int[limit + 1];
        int activeCount = 0;

        int[] nextActiveProducts = new int[limit + 1];
        int nextActiveCount = 0;

        boolean[] nextInActive = new boolean[limit + 1];

        for (int x : nums) {
            if (x == 0) continue; // 0 is handled separately in Part 2

            nextActiveCount = 0;

            // 1. Carry forward existing reachable states (not picking x)
            for (int i = 0; i < activeCount; i++) {
                int p = activeProducts[i];
                System.arraycopy(dp[0][p], 0, nextDp[0][p], 0, NUM_WORDS);
                System.arraycopy(dp[1][p], 0, nextDp[1][p], 0, NUM_WORDS);
                nextActiveProducts[nextActiveCount++] = p;
                nextInActive[p] = true;
            }

            // 2. Start a new subsequence of length 1 with element x
            if (x <= limit) {
                if (!nextInActive[x]) {
                    nextInActive[x] = true;
                    nextActiveProducts[nextActiveCount++] = x;
                    Arrays.fill(nextDp[0][x], 0L);
                    Arrays.fill(nextDp[1][x], 0L);
                }
                int wordIdx = (OFFSET + x) / 64;
                int bitIdx = (OFFSET + x) % 64;
                nextDp[0][x][wordIdx] |= (1L << bitIdx); // length 1 (parity 0)
            }

            // 3. Extend existing subsequences by appending element x
            for (int i = 0; i < activeCount; i++) {
                int p = activeProducts[i];
                int np = p * x;
                if (np <= limit) {
                    if (!nextInActive[np]) {
                        nextInActive[np] = true;
                        nextActiveProducts[nextActiveCount++] = np;
                        Arrays.fill(nextDp[0][np], 0L);
                        Arrays.fill(nextDp[1][np], 0L);
                    }
                    // From odd length (parity 0): next is at odd index -> subtract x -> becomes even length (parity 1)
                    shiftRight(dp[0][p], x, nextDp[1][np]);

                    // From even length (parity 1): next is at even index -> add x -> becomes odd length (parity 0)
                    shiftLeft(dp[1][p], x, nextDp[0][np]);
                }
            }

            // Reset active presence flags for the next iteration
            for (int i = 0; i < nextActiveCount; i++) {
                nextInActive[nextActiveProducts[i]] = false;
            }

            // Swap buffers
            long[][][] tmpDp = dp;
            dp = nextDp;
            nextDp = tmpDp;

            int[] tmpActive = activeProducts;
            activeProducts = nextActiveProducts;
            nextActiveProducts = tmpActive;

            activeCount = nextActiveCount;
        }

        // Check for the largest product <= limit that produces alternating sum k
        int targetWord = (OFFSET + k) / 64;
        long targetMask = 1L << ((OFFSET + k) % 64);

        for (int p = limit; p >= 1; p--) {
            if ((dp[0][p][targetWord] & targetMask) != 0L || 
                (dp[1][p][targetWord] & targetMask) != 0L) {
                return p;
            }
        }

        // =========================================================================
        // Part 2: If no positive product is possible, check if product 0 can be formed
        // (A subsequence has product 0 iff it contains at least one 0)
        // =========================================================================
        if (!hasZero) {
            return -1;
        }

        // Bitsets for reachable sums:
        // z0: has_zero = false (odd and even length)
        // z1: has_zero = true  (odd and even length)
        long[] z0_odd = new long[NUM_WORDS];
        long[] z0_even = new long[NUM_WORDS];
        long[] z1_odd = new long[NUM_WORDS];
        long[] z1_even = new long[NUM_WORDS];

        long[] next_z0_odd = new long[NUM_WORDS];
        long[] next_z0_even = new long[NUM_WORDS];
        long[] next_z1_odd = new long[NUM_WORDS];
        long[] next_z1_even = new long[NUM_WORDS];

        for (int x : nums) {
            System.arraycopy(z0_odd, 0, next_z0_odd, 0, NUM_WORDS);
            System.arraycopy(z0_even, 0, next_z0_even, 0, NUM_WORDS);
            System.arraycopy(z1_odd, 0, next_z1_odd, 0, NUM_WORDS);
            System.arraycopy(z1_even, 0, next_z1_even, 0, NUM_WORDS);

            if (x == 0) {
                // Start a new subsequence with 0: has_zero = true, odd length, sum = 0
                int wordIdx = (OFFSET + 0) / 64;
                int bitIdx = (OFFSET + 0) % 64;
                next_z1_odd[wordIdx] |= (1L << bitIdx);

                // Extend existing subsequences with 0 (sum delta is 0):
                // Subsequences without 0 now acquire a 0 -> transition to z1
                for (int w = 0; w < NUM_WORDS; w++) {
                    next_z1_even[w] |= z0_odd[w];
                    next_z1_odd[w] |= z0_even[w];
                }
                // Subsequences already with 0 remain in z1
                for (int w = 0; w < NUM_WORDS; w++) {
                    next_z1_even[w] |= z1_odd[w];
                    next_z1_odd[w] |= z1_even[w];
                }
            } else {
                // Start a new subsequence with x: has_zero = false, odd length, sum = x
                int wordIdx = (OFFSET + x) / 64;
                int bitIdx = (OFFSET + x) % 64;
                next_z0_odd[wordIdx] |= (1L << bitIdx);

                // Extend from z0 (sum - x for odd, sum + x for even)
                shiftRight(z0_odd, x, next_z0_even);
                shiftLeft(z0_even, x, next_z0_odd);

                // Extend from z1 (sum - x for odd, sum + x for even)
                shiftRight(z1_odd, x, next_z1_even);
                shiftLeft(z1_even, x, next_z1_odd);
            }

            long[] t;
            t = z0_odd; z0_odd = next_z0_odd; next_z0_odd = t;
            t = z0_even; z0_even = next_z0_even; next_z0_even = t;
            t = z1_odd; z1_odd = next_z1_odd; next_z1_odd = t;
            t = z1_even; z1_even = next_z1_even; next_z1_even = t;
        }

        if ((z1_odd[targetWord] & targetMask) != 0L || 
            (z1_even[targetWord] & targetMask) != 0L) {
            return 0;
        }

        return -1;
    }
}
```

### 💡 Approach 2: 100 percent Affective Java Code — [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2.java`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/solutions/6621916/)_

```java
import java.util.*;

public class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2 {
    public int maxProduct(int[] a, int k, int l) {
        int I = Integer.MAX_VALUE;
        Map<String, Set<Integer>> d = new HashMap<>();

        for (int xd : a) {
            Map<String, Set<Integer>> nd = new HashMap<>();

            for (Map.Entry<String, Set<Integer>> e : d.entrySet()) {
                nd.put(e.getKey(), new HashSet<>(e.getValue()));
            }

            if (xd == 0) {
                String key = "1#0";
                nd.computeIfAbsent(key, z -> new HashSet<>()).add(0);
            } else {
                if (xd <= l) {
                    String key = "1#" + xd;
                    nd.computeIfAbsent(key, z -> new HashSet<>()).add(xd);
                } else {
                    String key = "1#" + I;
                    nd.computeIfAbsent(key, z -> new HashSet<>()).add(xd);
                }
            }

            for (Map.Entry<String, Set<Integer>> e : d.entrySet()) {
                String[] p = e.getKey().split("#");
                int pr = Integer.parseInt(p[0]);
                int pd = Integer.parseInt(p[1]);
                for (int s : e.getValue()) {
                    int np = 1 - pr;
                    int na = pr == 0 ? s + xd : s - xd;
                    int npd;

                    if (xd == 0) {
                        npd = 0;
                    } else {
                        if (pd == I || (long) pd * xd > l) {
                            npd = I;
                        } else {
                            npd = pd * xd;
                        }
                    }

                    String key = np + "#" + npd;
                    nd.computeIfAbsent(key, z -> new HashSet<>()).add(na);
                }
            }

            d = nd;
        }

        int rs = -1;
        for (Map.Entry<String, Set<Integer>> e : d.entrySet()) {
            String[] p = e.getKey().split("#");
            int pd = Integer.parseInt(p[1]);
            if (pd != I && e.getValue().contains(k)) {
                rs = Math.max(rs, pd);
            }
        }

        return rs;
    }
}
```

### 💡 Approach 3: DP with Memoization || Java || Easiest Ever || Map ✅ — [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3.java`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/solutions/6621719/)_

```java
import java.util.*;

public class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3 {
    public int maxProduct(int[] nums, int k, int limit) {
        // int[][][] dp = new int[nums.length][2][k+1
        HashMap<List<Integer>, Integer> dp = new HashMap<>();
        int sum=0;
        for(int i:nums) sum += i;
        sum = Math.min(900, sum);
        if(k<-sum || k>sum) return -1;
        return helper(nums, 0, 0, limit, 1, k, dp);
    }

    public int helper(int[] nums, int i, int turn, int limit, int product, int k, HashMap<List<Integer>, Integer> dp){
        if(i==nums.length && k==0 && product<=limit && turn!=0) return product;
        
        if(i==nums.length) return -1;
        if(product>limit) product=limit+1;
        // int[] temp = new int[]{i, turn, product, k};
        // String temp = i+""+turn+""+product+""+k;
        List<Integer> temp = new ArrayList<>();
        temp.add(i);
        temp.add(turn);
        temp.add(product);
        temp.add(k);
        if(dp.containsKey(temp)) {
            // System.out.println("hello");
            return dp.get(temp);
        }
        int ans=-1;
        ans = Math.max(ans, helper(nums, i+1, turn, limit , product, k,dp));
        ans = Math.max(ans, helper(nums, i+1,(turn==2?1:2), limit, product*nums[i], k-(turn==2?-nums[i]:nums[i]),dp));
        dp.put(temp, ans);
        return ans;
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/java/Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1Test.java)
- [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/java/Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2Test.java)
- [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/java/Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
