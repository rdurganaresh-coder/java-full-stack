<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3583 — Count Special Triplets

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3583** | 🟡 Medium | Array, Hash Table, Counting | [`Solution3583_CountSpecialTriplets_Approach1.java`](./Solution3583_CountSpecialTriplets_Approach1.java) · [`Solution3583_CountSpecialTriplets_Approach2.java`](./Solution3583_CountSpecialTriplets_Approach2.java) · [`Solution3583_CountSpecialTriplets_Approach3.java`](./Solution3583_CountSpecialTriplets_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-special-triplets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

A **special triplet** is defined as a triplet of indices `(i, j, k)` such that:

  * `0 <= i < j < k < n`, where `n = nums.length`
  * `nums[i] == nums[j] * 2`
  * `nums[k] == nums[j] * 2`



Return the total number of **special triplets** in the array.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [6,3,6]

**Output:** 1

**Explanation:**

The only special triplet is `(i, j, k) = (0, 1, 2)`, where:

  * `nums[0] = 6`, `nums[1] = 3`, `nums[2] = 6`
  * `nums[0] = nums[1] * 2 = 3 * 2 = 6`
  * `nums[2] = nums[1] * 2 = 3 * 2 = 6`



**Example 2:**

**Input:** nums = [0,1,0,0]

**Output:** 1

**Explanation:**

The only special triplet is `(i, j, k) = (0, 2, 3)`, where:

  * `nums[0] = 0`, `nums[2] = 0`, `nums[3] = 0`
  * `nums[0] = nums[2] * 2 = 0 * 2 = 0`
  * `nums[3] = nums[2] * 2 = 0 * 2 = 0`



**Example 3:**

**Input:** nums = [8,4,2,8,4]

**Output:** 2

**Explanation:**

There are exactly two special triplets:

  * `(i, j, k) = (0, 1, 3)`
    * `nums[0] = 8`, `nums[1] = 4`, `nums[3] = 8`
    * `nums[0] = nums[1] * 2 = 4 * 2 = 8`
    * `nums[3] = nums[1] * 2 = 4 * 2 = 8`
  * `(i, j, k) = (1, 2, 4)`
    * `nums[1] = 4`, `nums[2] = 2`, `nums[4] = 4`
    * `nums[1] = nums[2] * 2 = 2 * 2 = 4`
    * `nums[4] = nums[2] * 2 = 2 * 2 = 4`



**Constraints:**

  * `3 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3583_CountSpecialTriplets_Approach1.java`](./Solution3583_CountSpecialTriplets_Approach1.java)

```java
import java.util.*;

public class Solution3583_CountSpecialTriplets_Approach1 {

    public int specialTriplets(int[] nums) {
        final int MOD = 1000000007;
        Map<Integer, Integer> numCnt = new HashMap<>();
        Map<Integer, Integer> numPartialCnt = new HashMap<>();

        for (int v : nums) {
            numCnt.put(v, numCnt.getOrDefault(v, 0) + 1);
        }

        long ans = 0;
        for (int v : nums) {
            int target = v * 2;
            int lCnt = numPartialCnt.getOrDefault(target, 0);
            numPartialCnt.put(v, numPartialCnt.getOrDefault(v, 0) + 1);
            int rCnt =
                numCnt.getOrDefault(target, 0) -
                numPartialCnt.getOrDefault(target, 0);
            ans = (ans + (long) lCnt * rCnt) % MOD;
        }

        return (int) ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3583_CountSpecialTriplets_Approach2.java`](./Solution3583_CountSpecialTriplets_Approach2.java)

```java
import java.util.*;

public class Solution3583_CountSpecialTriplets_Approach2 {

    private static final int MOD = 1000000007;

    public int specialTriplets(int[] nums) {
        Map<Integer, List<Integer>> pos = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int v = nums[i];
            pos.computeIfAbsent(v, k -> new ArrayList<>()).add(i);
        }

        int ans = 0;
        for (int i = 1; i < nums.length - 1; i++) {
            int target = nums[i] * 2;
            List<Integer> targetPos = pos.get(target);
            if (
                targetPos != null &&
                targetPos.size() > 1 &&
                targetPos.get(0) < i
            ) {
                int[] lr = upperBound(targetPos, i);
                int l = lr[0];
                int r = lr[1];
                if (nums[i] == 0) {
                    l--;
                }
                ans = (int) ((ans + (long) l * r) % MOD);
            }
        }
        return ans;
    }

    private int[] upperBound(List<Integer> arr, int i) {
        int l = 0;
        int r = arr.size() - 1;
        while (l < r) {
            int mid = l + ((r - l + 1) >> 1);
            if (i >= arr.get(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return new int[] { l + 1, arr.size() - 1 - l };
    }
}
```

### 💡 Approach 3: prefix sum of freq 2 passes->1 pass|beats 100% — [`Solution3583_CountSpecialTriplets_Approach3.java`](./Solution3583_CountSpecialTriplets_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Combinatorial problem, use the formula
$$
cnt=\sum_{i=0..n-1, x=nums[i]}prev[2x](freq[2x]-prev[2x]-(x==0))
$$
where `freq[x]`= freq of x in `nums`&
`prev[x]`= the freq of x before the index i for current value `nums[i]=x`.

Note that `[0]*N` is the edge case
implementation: C, C++, Java, Python, Rust
**Approach**

<!-- Describe your approach to solving the problem. -->
0. let `mod=1e9+7` as `int`
1. let `int M=100001, n=|nums|`
2. Declare the arrays `freq[M]={0}, prev[M]={0}` filled with `0`
3. count `freq[x]++` for x in `nums`
4. Initialize `cnt=0` as `long long` to avoid of overflowing & to save modular reductions
5. Set `prev[nums[0]]++`
6. Proceed the loop as follows:

7. return `cnt%mod` which the unique one operation for modular reduction.
8. Add a Python code which uses `Counter`
9. Add a C code whose complier is GCC with the elapsed time 33ms; when the arrays `freq[], prev[]` are put as global variables, the elapsed time is reduced to 15ms.
10. Add a Java code whose complier is supposed to be GCJ with the elapsed time 29ms
11. Add a Rust code with slight modification with `freq[x]-=1` when it is used.
12. Thank to @hj-core mentioning the possibility of 1-pass code, add a 1-pass solution. Use `freq[x]`=$|\{j : nums[j]=x, i<k\}| $ & `Prev[x]`=$|\{(i, j):nums[i]=2x, nums[j]=x, i<j<k\}|$ where k is the current index.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(M)$ where $M=\max(nums)$
**Code|C++ 30ms,C 33ms->15ms Beats 100%|Java 29ms beats 98.45%|Rust 26ms beats 100%**

**1 pass|C++ 16ms**

_Explanation source: [original post](https://leetcode.com/problems/count-special-triplets/solutions/7401309/)_

```java
import java.util.*;

public class Solution3583_CountSpecialTriplets_Approach3 {
    final static int mod=(int)1e9+7, M=(int)1e5+1;
    public int specialTriplets(int[] nums) {
        final int  n=nums.length;
        int [] freq=new int[M];
        int [] prev=new int[M];
        for(int x: nums) freq[x]++;
        long cnt=0;
        prev[nums[0]]++;
        for(int i=1; i<n-1; i++){
            final int x=nums[i], x2=x<<1;
            if (x2<M)
                cnt+=(long)prev[x2]*(freq[x2]-prev[x2]-(x==0?1:0));
            prev[x]++;
        }
        return (int)(cnt%mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3583_CountSpecialTriplets_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3583_count_special_triplets/java/Solution3583_CountSpecialTriplets_Approach1Test.java)
- [`Solution3583_CountSpecialTriplets_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3583_count_special_triplets/java/Solution3583_CountSpecialTriplets_Approach2Test.java)
- [`Solution3583_CountSpecialTriplets_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3583_count_special_triplets/java/Solution3583_CountSpecialTriplets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
