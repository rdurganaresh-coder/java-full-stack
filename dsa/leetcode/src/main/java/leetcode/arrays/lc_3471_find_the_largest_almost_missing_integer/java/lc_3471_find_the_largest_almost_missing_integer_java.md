<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3471 — Find the Largest Almost Missing Integer

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3471** | 🟢 Easy | Array, Hash Table | [`Solution3471_FindTheLargestAlmostMissingInteger_Approach1.java`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach1.java) · [`Solution3471_FindTheLargestAlmostMissingInteger_Approach2.java`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach2.java) · [`Solution3471_FindTheLargestAlmostMissingInteger_Approach3.java`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-largest-almost-missing-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

An integer `x` is **almost missing** from `nums` if `x` appears in _exactly_ one subarray of size `k` within `nums`.

Return the **largest** **almost missing** integer from `nums`. If no such integer exists, return `-1`.

A **subarray** is a contiguous sequence of elements within an array. 

**Example 1:**

**Input:** nums = [3,9,2,1,7], k = 3

**Output:** 7

**Explanation:**

  * 1 appears in 2 subarrays of size 3: `[9, 2, 1]` and `[2, 1, 7]`.
  * 2 appears in 3 subarrays of size 3: `[3, 9, 2]`, `[9, 2, 1]`, `[2, 1, 7]`.
  * 3 appears in 1 subarray of size 3: `[3, 9, 2]`.
  * 7 appears in 1 subarray of size 3: `[2, 1, 7]`.
  * 9 appears in 2 subarrays of size 3: `[3, 9, 2]`, and `[9, 2, 1]`.



We return 7 since it is the largest integer that appears in exactly one subarray of size `k`.

**Example 2:**

**Input:** nums = [3,9,7,2,1,7], k = 4

**Output:** 3

**Explanation:**

  * 1 appears in 2 subarrays of size 4: `[9, 7, 2, 1]`, `[7, 2, 1, 7]`.
  * 2 appears in 3 subarrays of size 4: `[3, 9, 7, 2]`, `[9, 7, 2, 1]`, `[7, 2, 1, 7]`.
  * 3 appears in 1 subarray of size 4: `[3, 9, 7, 2]`.
  * 7 appears in 3 subarrays of size 4: `[3, 9, 7, 2]`, `[9, 7, 2, 1]`, `[7, 2, 1, 7]`.
  * 9 appears in 2 subarrays of size 4: `[3, 9, 7, 2]`, `[9, 7, 2, 1]`.



We return 3 since it is the largest and only integer that appears in exactly one subarray of size `k`.

**Example 3:**

**Input:** nums = [0,0], k = 1

**Output:** -1

**Explanation:**

There is no integer that appears in only one subarray of size 1.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `0 <= nums[i] <= 50`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3471_FindTheLargestAlmostMissingInteger_Approach1.java`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach1.java)

```java
import java.util.*;

public class Solution3471_FindTheLargestAlmostMissingInteger_Approach1 {

    public int largestInteger(int[] nums, int k) {
        int n = nums.length;
        if (n == k) {
            int res = nums[0];
            for (int x : nums) {
                res = Math.max(res, x);
            }
            return res;
        }
        int[] count = new int[51];
        for (int x : nums) {
            count[x]++;
        }
        if (k == 1) {
            for (int i = 50; i >= 0; --i) {
                if (count[i] == 1) {
                    return i;
                }
            }
            return -1;
        }
        int res = -1;
        if (count[nums[0]] == 1) {
            res = Math.max(res, nums[0]);
        }
        if (count[nums[n - 1]] == 1) {
            res = Math.max(res, nums[n - 1]);
        }
        return res;
    }
}
```

### 💡 Approach 2: ✅ BEATS 100% | 💯 EASY BEGINNER FRIENDLY CODE | HASHMAP | ALL LANGUAGE — [`Solution3471_FindTheLargestAlmostMissingInteger_Approach2.java`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach2.java)

#### 📝 Explanation

**GIVE ME A UPVOTE !**

**Intuition**

The key observation is to focus on **how many subarrays of length `k` contain each position**.

- If `k == n`, there is only one subarray, which is the entire array. Hence, every element appears in exactly one subarray, so we can simply return the maximum element.

- If `k == 1`, every subarray contains exactly one element. Therefore, an element can be the answer only if its value occurs exactly once. We choose the largest such element.

- If `1 < k < n`:
  - The first element `nums[0]` belongs only to the first subarray.
  - The last element `nums[n - 1]` belongs only to the last subarray.
  - Every middle element belongs to more than one subarray.

Therefore, only the **first and last elements** can possibly satisfy the condition of appearing in exactly one subarray. We use a frequency map to check whether their values occur exactly once.

**Approach**

1. Count the frequency of every value using an `unordered_map`.
2. If `k == n`, return the maximum element in the array.
3. If `k == 1`, find the largest element whose frequency is exactly `1`.
4. For `1 < k < n`, consider only `nums[0]` and `nums[n - 1]`.
5. If both boundary values are equal, return `-1`.
6. If both occur exactly once, return their maximum.
7. If only the first element occurs exactly once, return `nums[0]`.
8. If only the last element occurs exactly once, return `nums[n - 1]`.
9. Otherwise, return `-1`.

**Complexity**

- Time complexity:
  $$O(n)$$

- Space complexity:
  $$O(n)$$

**FOLLOW FOR MORE SOLUTION**

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-almost-missing-integer/solutions/8467083/)_

```java
import java.util.*;

public class Solution3471_FindTheLargestAlmostMissingInteger_Approach2 {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;

        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }

        if (k == nums.length) {
            int maxValue = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                maxValue = Math.max(maxValue, nums[i]);
            }

            return maxValue;
        }

        if (k == 1) {
            int maxValue = -1;

            for (int i = 0; i < n; i++) {
                if (mp.get(nums[i]) == 1 && nums[i] > maxValue) {
                    maxValue = nums[i];
                }
            }

            return maxValue;
        }

        n = n - 1;

        if (nums[0] == nums[n]) {
            return -1;
        }

        if (mp.get(nums[0]) == 1 && mp.get(nums[n]) == 1) {
            return Math.max(nums[0], nums[n]);
        }

        if (mp.get(nums[0]) == 1 && mp.get(nums[n]) > 1) {
            return nums[0];
        }

        if (mp.get(nums[n]) == 1 && mp.get(nums[0]) > 1) {
            return nums[n];
        }

        return -1;
    }
}
```

### 💡 Approach 3: Max Almost Missing Integer | ​Greedy | 3 Cases Explained | Beats 100% — [`Solution3471_FindTheLargestAlmostMissingInteger_Approach3.java`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach3.java)

#### 📝 Explanation

**Intuition**

An integer element $x$ is $“{{Almost~Missing}}”:$
   $~~~~~$If $x$ appears in $exactly~one$ subarray of size $k$ within $nums$.

Depending on the size of subarray $k$, there are a few cases to consider:

---

**Case 1: **$k=n$**

  - Only $one$ subarray of size $k$ exists, so every $x$ is a $valid$ $“\text{{Almost~Missing}}”$ candidate:

{:align=center}

> where $n=\text{nums.size()}$.
---

**Case 2: **$k=1$**

- Every element forms its own $subarray$, so every $x$ such that  $freq[x]=1$, is a $valid$ candidate.

{:align=center}

---

**Case 3:  **$1<k<n$**

- The $middle$ elements belong to $multiple$ subarrays.
- However, the $first$ and $last$ elements belong to only one subarray:

{:align=center}

- So in this case, $x$ is a $valid$ candidate, only when it is at the $start$ or $end$ of $nums$.

{:align=center}

- In the end, we $return$ the global $maximum$ of the valid candidates.
- If none exists, $return~-1$.

---
**Explicit Code**

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-almost-missing-integer/solutions/8467385/)_

```java
import java.util.*;

public class Solution3471_FindTheLargestAlmostMissingInteger_Approach3 {
    public int largestInteger(int[] A, int k) {
        int[] f = new int[51];
        for (int x : A)
            f[x]++;

        int res = -1, n = A.length;
        for (int i = 0; i < n; i++) 
            if (k == n || (f[A[i]] == 1 && (k == 1 || i == 0 || i == n - 1)))
                res = Math.max(res, A[i]);

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3471_FindTheLargestAlmostMissingInteger_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3471_find_the_largest_almost_missing_integer/java/Solution3471_FindTheLargestAlmostMissingInteger_Approach1Test.java)
- [`Solution3471_FindTheLargestAlmostMissingInteger_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3471_find_the_largest_almost_missing_integer/java/Solution3471_FindTheLargestAlmostMissingInteger_Approach2Test.java)
- [`Solution3471_FindTheLargestAlmostMissingInteger_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3471_find_the_largest_almost_missing_integer/java/Solution3471_FindTheLargestAlmostMissingInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
