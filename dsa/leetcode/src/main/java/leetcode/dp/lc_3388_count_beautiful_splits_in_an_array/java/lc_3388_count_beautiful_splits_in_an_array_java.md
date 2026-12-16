<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3388 — Count Beautiful Splits in an Array

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3388** | 🟡 Medium | Array, Dynamic Programming | [`Solution3388_CountBeautifulSplitsInAnArray_Approach1.java`](./Solution3388_CountBeautifulSplitsInAnArray_Approach1.java) · [`Solution3388_CountBeautifulSplitsInAnArray_Approach2.java`](./Solution3388_CountBeautifulSplitsInAnArray_Approach2.java) · [`Solution3388_CountBeautifulSplitsInAnArray_Approach3.java`](./Solution3388_CountBeautifulSplitsInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-beautiful-splits-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums`.

A split of an array `nums` is **beautiful** if:

  1. The array `nums` is split into three subarrays: `nums1`, `nums2`, and `nums3`, such that `nums` can be formed by concatenating `nums1`, `nums2`, and `nums3` in that order.
  2. The subarray `nums1` is a prefix of `nums2` **OR** `nums2` is a prefix of `nums3`.



Return the **number of ways** you can make this split.

**Example 1:**

**Input:** nums = [1,1,2,1]

**Output:** 2

**Explanation:**

The beautiful splits are:

  1. A split with `nums1 = [1]`, `nums2 = [1,2]`, `nums3 = [1]`.
  2. A split with `nums1 = [1]`, `nums2 = [1]`, `nums3 = [2,1]`.



**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 0

**Explanation:**

There are 0 beautiful splits.

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `0 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: easy solution with obvious intuition — [`Solution3388_CountBeautifulSplitsInAnArray_Approach1.java`](./Solution3388_CountBeautifulSplitsInAnArray_Approach1.java)

#### 📝 Explanation

**intuition**

- constraints indicate that O(N^2) solution works
- think of making two cuts i and j (exclusive) dividing the array into 3 segments
    1. nums1 = [0…i-1]
    2. nums2 = [i….j-1]
    3. nums3 = [j…n]
- now to make a beautiful split, whole nums1 should be prefix of nums2. means whole nums1 should match first nums1.length elements of nums2. to match this we can use rolling hash algorithm

**approach**

- calculate rolling hash of the `nums`
- make a function called isSameHash which takes boundaries of nums1 and nums2 (also for nums2 and nums3) and calculate if they have same hash
- now in the main function, have a nested loop i and j which represent cuts, make a boolean isPrefix,  for both nums1 and nums2, nums2 and num3 go through the isSameHash and then if true then change isPrefix to true and if isPrefix is true then cnt++

**Complexity**

- Time complexity:
O(N*N): nested loops take (N * N) and hashing take O(N)

- Space complexity:
O(N): for the hashing arrays

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-splits-in-an-array/solutions/8434408/)_

```java
import java.util.*;

public class Solution3388_CountBeautifulSplitsInAnArray_Approach1 {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        if(n < 3) return 0;
        long b = 31;
        long MOD = (long)1e9 + 7;
        long[] h = new long[n+1];
        long[] p = new long[n+1];
        p[0] = 1;

        for(int i = 0; i < n; i++) {
            h[i+1] = (((h[i] * b) % MOD) + nums[i]) % MOD;
            p[i+1] = (p[i] * b) % MOD;
        }

        int cnt = 0;
        for(int i = 1; i < n-1; i++) {
            for(int j = i+1; j < n; j++) {
                boolean isPrefix = false;

                if(isSameHash(h, p, MOD, 0, i, i, j)) isPrefix = true;
                if(!isPrefix && isSameHash(h, p, MOD, i, j, j, n)) isPrefix = true;
                if(isPrefix) cnt++;
            }
        }

        return cnt;
    }

    private boolean isSameHash(long[] h, long[] p, long MOD, int start1, 
    int end1, int start2, int end2) {
        int len1 = end1 - start1;
        int len2 = end2 - start2;
        if(len1 > len2) return false;

        long h1 = (h[end1] - (h[start1] * p[end1 - start1]) % MOD) % MOD;
        if(h1 < 0) h1 += MOD;
        long h2 = (h[start2 + len1] - (h[start2] * p[len1]) % MOD) % MOD;
        if(h2 < 0) h2 += MOD;

        return h1 == h2;
    }
}
```

### 💡 Approach 2: Count Beautiful Splits in an Array — [`Solution3388_CountBeautifulSplitsInAnArray_Approach2.java`](./Solution3388_CountBeautifulSplitsInAnArray_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-splits-in-an-array/solutions/6816087/)_

```java
import java.util.*;

public class Solution3388_CountBeautifulSplitsInAnArray_Approach2 {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        long[] hash = new long[n + 1];
        long[] power = new long[n + 1];
        int base = 101;
        int mod = 1_000_000_007;

        power[0] = 1;
        for (int i = 0; i < n; i++) {
            hash[i + 1] = (hash[i] * base + nums[i]) % mod;
            power[i + 1] = (power[i] * base) % mod;
        }

        int count = 0;
        for (int i = 1; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int len1 = i;
                int len2 = j - i;
                int len3 = n - j;

                if (len1 <= len2 && equal(hash, power, 0, i, i, i + len1, mod)) {
                    count++;
                } else if (len2 <= len3 && equal(hash, power, i, j, j, j + len2, mod)) {
                    count++;
                }
            }
        }

        return count;
    }

    private boolean equal(long[] hash, long[] power, int l1, int r1, int l2, int r2, int mod) {
        long h1 = ((hash[r1] - hash[l1] * power[r1 - l1]) % mod + mod) % mod;
        long h2 = ((hash[r2] - hash[l2] * power[r2 - l2]) % mod + mod) % mod;
        return h1 == h2;
    }
}
```

### 💡 Approach 3: CODE WITH RAHUL (PROVIDE SIMPLE SOLUTION✅) — [`Solution3388_CountBeautifulSplitsInAnArray_Approach3.java`](./Solution3388_CountBeautifulSplitsInAnArray_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-splits-in-an-array/solutions/6782608/)_

```java
import java.util.*;

public class Solution3388_CountBeautifulSplitsInAnArray_Approach3 {
    public int beautifulSplits(int[] nums) {
        final int n = nums.length;
        final int[][] rd = new int[n][n];
        for(int i=n-2;i>=0;--i){
            for(int j=i+1;j<n;++j){
                if(nums[i] == nums[j]){
                    rd[i][j] = 1 + (j > i+1 && j+1 < n ? rd[i+1][j+1] : 0);
                }
            }
        }
        int res = 0;
        for(int i=n-2;i>0;--i) {
            for(int j=i+1;j<n;++j) {
                final boolean f = j-i >= i && rd[0][i] >= i;
                final boolean f2 = j-i <= n-j && rd[i][j] >= j-i;
                if(f || f2){
                    res++;
                }
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3388_CountBeautifulSplitsInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3388_count_beautiful_splits_in_an_array/java/Solution3388_CountBeautifulSplitsInAnArray_Approach1Test.java)
- [`Solution3388_CountBeautifulSplitsInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3388_count_beautiful_splits_in_an_array/java/Solution3388_CountBeautifulSplitsInAnArray_Approach2Test.java)
- [`Solution3388_CountBeautifulSplitsInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3388_count_beautiful_splits_in_an_array/java/Solution3388_CountBeautifulSplitsInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
