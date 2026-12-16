<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3395 — Subsequences with a Unique Middle Mode I

### *Bit Manipulation & Math · Array, Hash Table, Math, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3395** | 🔴 Hard | Array, Hash Table, Math, Combinatorics | [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1.java`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1.java) · [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2.java`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2.java) · [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3.java`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3.java) | [Open Problem](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, find the number of subsequences of size 5 of `nums` with a **unique middle mode**.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **mode** of a sequence of numbers is defined as the element that appears the **maximum** number of times in the sequence.

A sequence of numbers contains a**unique mode** if it has only one mode.

A sequence of numbers `seq` of size 5 contains a **unique middle mode** if the _middle element_ (`seq[2]`) is a **unique mode**.

**Example 1:**

**Input:** nums = [1,1,1,1,1,1]

**Output:** 6

**Explanation:**

`[1, 1, 1, 1, 1]` is the only subsequence of size 5 that can be formed, and it has a unique middle mode of 1. This subsequence can be formed in 6 different ways, so the output is 6. 

**Example 2:**

**Input:** nums = [1,2,2,3,3,4]

**Output:** 4

**Explanation:**

`[1, 2, 2, 3, 4]` and `[1, 2, 3, 3, 4]` each have a unique middle mode because the number at index 2 has the greatest frequency in the subsequence. `[1, 2, 2, 3, 3]` does not have a unique middle mode because 2 and 3 appear twice.

**Example 3:**

**Input:** nums = [0,1,2,3,4,5,6,7,8]

**Output:** 0

**Explanation:**

There is no subsequence of length 5 with a unique middle mode.

**Constraints:**

  * `5 <= nums.length <= 1000`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Java Solution — [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1.java`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n^2)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6189524/)_

```java
import java.util.*;

public class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1 {
    private static final int MOD = 1000000007;
    
    // Helper function to calculate the combination formula (x * (x - 1)) >> 1
    public long f(int x) {
        return ((long)x * (x - 1)) >> 1;
    }
    
    public int subsequencesWithMiddleMode(int[] a) {
        int n = a.length;
        long ans = 0;
        
        // Frequency maps for left and right counts
        Map<Integer, Integer> ml = new HashMap<>();
        Map<Integer, Integer> mr = new HashMap<>();
        
        // Initialize the left and right frequency maps
        for (int j = 0; j < 1; j++) {
            ml.put(a[j], ml.getOrDefault(a[j], 0) + 1);
        }
        for (int j = 2; j < n; j++) {
            mr.put(a[j], mr.getOrDefault(a[j], 0) + 1);
        }
        
        // Iterate over each element in the array as the middle element
        for (int i = 2; i < n - 2; i++) {
            int c = a[i]; // center
            
            int cnt_l = 0;
            for (int j = 0; j < i; j++) {
                if (c == a[j]) {
                    cnt_l++;
                }
            }
            int cnt_r = 0;
            for (int j = i + 1; j < n; j++) {
                if (c == a[j]) {
                    cnt_r++;
                }
            }
            
            // Calculating possible ways to form subsequences
            long l0 = 0;
            if (i - cnt_l >= 2) l0 = f(i - cnt_l);
            
            long r0 = 0;
            if (n - i - 1 - cnt_r >= 2) r0 = f(n - i - 1 - cnt_r);
            
            long l1 = cnt_l * (i - cnt_l);
            long r1 = cnt_r * (n - i - 1 - cnt_r);
            
            long l2 = 0;
            if (cnt_l >= 2) l2 = f(cnt_l);
            
            long r2 = 0;
            if (cnt_r >= 2) r2 = f(cnt_r);
            
            // Update the result based on combinations of left and right subsequences
            ans = (ans + l0 * r2) % MOD;
            ans = (ans + l1 * r1) % MOD;
            ans = (ans + l1 * r2) % MOD;
            ans = (ans + l2 * r0) % MOD;
            ans = (ans + l2 * r1) % MOD;
            ans = (ans + l2 * r2) % MOD;
            
            // Update left and right frequency maps
            ml.put(a[i - 1], ml.getOrDefault(a[i - 1], 0) + 1);
            mr.put(c, mr.get(c) - 1);
            if (mr.get(c) == 0) {
                mr.remove(c);
            }
            
            // Calculate additional possible subsequences with updated frequency maps
            long ll = 0;
            for (int key : ml.keySet()) {
                if (key != c && ml.get(key) >= 2) {
                    ll += f(ml.get(key));
                }
            }
            long rr = 0;
            for (int key : mr.keySet()) {
                if (key != c && mr.get(key) >= 2) {
                    rr += f(mr.get(key));
                }
            }
            
            // Update the answer based on the current frequency maps
            for (int key : ml.keySet()) {
                if (key != c) {
                    if (!mr.containsKey(key)) {
                        ans += cnt_l * (f(n - i - 1 - cnt_r) - rr) * ml.get(key);
                    } else {
                        ans += cnt_l * (f(n - i - 1 - cnt_r - mr.get(key)) - rr + f(mr.get(key))) * ml.get(key);
                    }
                }
            }
            
            for (int key : mr.keySet()) {
                if (key != c) {
                    if (!ml.containsKey(key)) {
                        ans += cnt_r * (f(i - cnt_l) - ll) * mr.get(key);
                    } else {
                        ans += cnt_r * (f(i - cnt_l - ml.get(key)) - ll + f(ml.get(key))) * mr.get(key);
                    }
                }
            }

            // Ensure answer is within the MOD value
            ans %= MOD;
        }

        return (int) ans;
    }
}
```

### 💡 Approach 2: Java Solution — [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2.java`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2.java)

#### 📝 Explanation

**Intuition**

Fix the middle element at index `i` with value `x`. We pick 2 elements from the left of `i` and 2 from the right. Let `a` be the number of extra copies of `x` taken from the left and `b` the number taken from the right, so `x` appears `c = 1 + a + b` times in the subsequence.

- **`c >= 3`:** always valid. The other two elements make at most 2 copies of any other value, which is fewer than `c`.
- **`c = 1`:** never valid. Every value appears at most once alongside `x`, so `x` can't be the unique mode.
- **`c = 2`:** valid only if the 3 non-`x` elements all have different values, since any repeated value would tie with `x`.

So only `c = 2` needs careful counting.

**Approach**

Compress the values to ids. Sweep `i` from left to right while keeping, for every value, its count on the left (`Ly`) and on the right (`Ry`). Also keep `S2L = Σ C(Ly, 2)` and `S2R = Σ C(Ry, 2)`.

For the middle `x`, write `lx, rx` for its counts on each side, `Lnx = i - lx` and `Rnx = (n-1-i) - rx` for the non-`x` counts, and `S2Lnx = S2L - C(lx,2)`, `S2Rnx = S2R - C(rx,2)`.

**`c >= 3`:** for `a, b ∈ {0,1,2}` with `a + b >= 2`, add

$$C(lx,a)\,C(Lnx,2-a)\cdot C(rx,b)\,C(Rnx,2-b)$$

**`c = 2`, `a = 1, b = 0`:** choose one `x` on the left (`lx` ways), one non-`x` element `p` on the left with value `y`, and a pair of non-`x` elements on the right whose two values are different from each other and from `y`. The number of such right pairs is the pairs among the `Rnx - Ry` elements that aren't `x` or `y`, minus the pairs inside that group with equal values:

$$C(Rnx - Ry, 2) - (S2Rnx - C(Ry, 2))$$

So this case adds

$$lx \cdot \sum_{y \ne x} Ly \cdot \left[C(Rnx-Ry,2) - S2Rnx + C(Ry,2)\right]$$

**`c = 2`, `a = 0, b = 1`:** the mirror image, with left and right swapped:

$$rx \cdot \sum_{y \ne x} Ry \cdot \left[C(Lnx-Ly,2) - S2Lnx + C(Ly,2)\right]$$

Each middle loops over all distinct values `y`, which takes $$O(D)$$ per index. All intermediate products fit in `long` before taking the modulus.

**Complexity**

- Time complexity:
$$O(n \cdot D) \le O(n^2)$$, where $$D$$ is the number of distinct values. That is at most $$10^6$$ operations for $$n = 1000$$.

- Space complexity:
$$O(n)$$ for the compressed values and the two count arrays.

_Explanation source: [original post](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/8606783/)_

```java
import java.util.*;

public class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2 {
    static final long MOD = 1_000_000_007L;

    private static long c2(long x) {
        return x < 2 ? 0 : x * (x - 1) / 2;
    }

    private static long comb(long x, int k) {
        if (k == 0) return 1;
        if (k == 1) return x;
        return c2(x);
    }

    public int subsequencesWithMiddleMode(int[] nums) {
        int n = nums.length;

        // Coordinate compression
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int D = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[D++] = sorted[i];
        }
        int[] id = new int[n];
        for (int i = 0; i < n; i++) id[i] = Arrays.binarySearch(sorted, 0, D, nums[i]);

        long[] cntL = new long[D], cntR = new long[D];
        for (int v : id) cntR[v]++;

        long s2L = 0, s2R = 0;
        for (int v = 0; v < D; v++) s2R += c2(cntR[v]);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int x = id[i];

            // Remove nums[i] from the right side
            s2R -= c2(cntR[x]);
            cntR[x]--;
            s2R += c2(cntR[x]);

            long L = i, R = n - 1 - i;
            long lx = cntL[x], rx = cntR[x];
            long Lnx = L - lx, Rnx = R - rx;
            long s2Lnx = s2L - c2(lx), s2Rnx = s2R - c2(rx);

            long res = 0;

            // c >= 3: at least two extra copies of x
            for (int a = 0; a <= 2; a++) {
                for (int b = 0; b <= 2; b++) {
                    if (a + b < 2) continue;
                    long left = comb(lx, a) * comb(Lnx, 2 - a) % MOD;
                    long right = comb(rx, b) * comb(Rnx, 2 - b) % MOD;
                    res = (res + left * right) % MOD;
                }
            }

            // c = 2: exactly one extra copy of x, other three values distinct
            if (lx > 0 || rx > 0) {
                long sumA = 0, sumB = 0;
                for (int y = 0; y < D; y++) {
                    if (y == x) continue;
                    long Ly = cntL[y], Ry = cntR[y];
                    if (Ly > 0) {
                        long pairs = c2(Rnx - Ry) - s2Rnx + c2(Ry);
                        sumA = (sumA + Ly * pairs) % MOD;
                    }
                    if (Ry > 0) {
                        long pairs = c2(Lnx - Ly) - s2Lnx + c2(Ly);
                        sumB = (sumB + Ry * pairs) % MOD;
                    }
                }
                res = (res + lx % MOD * sumA + rx % MOD * sumB) % MOD;
            }

            ans = (ans + res) % MOD;

            // Add nums[i] to the left side
            s2L -= c2(cntL[x]);
            cntL[x]++;
            s2L += c2(cntL[x]);
        }

        return (int) ans;
    }
}
```

### 💡 Approach 3: Great choice, just go and look into here, and you know all the tnings — [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3.java`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6926662/)_

```java
import java.util.*;

public class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3 {
    static final int MOD = 1000000007;
    public int subsequencesWithMiddleMode(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            final int size = map.size();
            final Integer idx = map.putIfAbsent(nums[i], size);
            nums[i] = idx == null ? size : idx;
        }
        return new Solver(nums, map.size()).solve();
    }
    static final class Solver {
        final int[] nums;
        final int[] countsRight;
        final int[] countsLeft;
        long sameRight = 0;
        long sameLeft = 0;
        long sameLR = 0;
        long sameLRR = 0;
        long sameLLR = 0;
        long left = 0;
        long right;
        Solver(int[] nums, int size) {
            this.nums = nums;
            this.countsRight = new int[size];
            this.countsLeft = new int[size];
            this.right = nums.length;
            for (int n : nums) {
                final int prev = countsRight[n]++;
                sameRight = (sameRight + prev) % MOD;
            }
        }
        int solve() {
            long result = 0;
            for (int i = 0; i < nums.length; i++) {
                int n = nums[i];
                right--;
                final long nLeft = countsLeft[n]++;
                final long nRight = --countsRight[n];
                final long doubleLeft = nLeft * (nLeft - 1) / 2;
                final long singleLeft = nLeft * (left - nLeft);
                final long doubleRight = nRight * (nRight - 1) / 2;
                final long singleRight = nRight* (right - nRight);
                final long leftOther= left - nLeft;
                final long rightOther = right - nRight;
                final long anyLeft = left * (left - 1) / 2;
                final long anyRight = right * (right - 1) / 2;
                final long sdLeft = singleLeft + doubleLeft;
                final long sdRight = singleRight + doubleRight;
                sameRight = (sameRight - nRight) % MOD;
                sameLR = (sameLR - nLeft) % MOD;
                sameLRR = (sameLRR - nLeft * nRight) % MOD;
                sameLLR = (sameLLR - doubleLeft) % MOD;
                result = result + sdLeft * anyRight;
                result = result + sdRight * anyLeft;
                result = result - sdLeft * sdRight;
                long sLR = this.sameLR - nLeft * nRight;
                final long lrr = sameLRR - nLeft * doubleRight;
                final long llr = sameLLR - doubleLeft * nRight;
                final long rr = sameRight - doubleRight; 
                final long ll = sameLeft - doubleLeft;
                result = result - (nLeft * (sLR * (rightOther - 1) - 2 * lrr));
                result = result - (nRight * (sLR * (leftOther - 1) - 2 * llr));
                result = result - singleLeft * rr;
                result = result - singleRight * ll;
                left++;
                sameLeft = (sameLeft + nLeft) % MOD;
                sameLR = (sameLR + nRight) % MOD;
                sameLRR = (sameLRR + doubleRight) % MOD;
                sameLLR = (sameLLR + nLeft * nRight) % MOD;
            }
            return (int) ((result % MOD + MOD) % MOD);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/java/Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1Test.java)
- [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/java/Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2Test.java)
- [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/java/Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
