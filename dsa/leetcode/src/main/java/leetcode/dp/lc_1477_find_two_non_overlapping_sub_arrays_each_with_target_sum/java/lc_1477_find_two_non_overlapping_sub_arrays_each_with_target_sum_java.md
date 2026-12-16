<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1477 — Find Two Non-overlapping Sub-arrays Each With Target Sum

### *Dynamic Programming · Array, Hash Table, Binary Search, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1477** | 🟡 Medium | Array, Hash Table, Binary Search, Dynamic Programming, Sliding Window | [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1.java`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1.java) · [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2.java`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2.java) · [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3.java`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `arr` and an integer `target`.

You have to find **two non-overlapping sub-arrays** of `arr` each with a sum equal `target`. There can be multiple answers so you have to find an answer where the sum of the lengths of the two sub-arrays is **minimum**.

Return the **minimum** sum of the lengths of the two required sub-arrays, or return `-1` if you cannot find such two sub-arrays.

**Example 1:**
    
    
    **Input:** arr = [3,2,2,4,3], target = 3
    **Output:** 2
    **Explanation:** Only two sub-arrays have sum = 3 ([3] and [3]). The sum of their lengths is 2.
    

**Example 2:**
    
    
    **Input:** arr = [7,3,4,7], target = 7
    **Output:** 2
    **Explanation:** Although we have three non-overlapping sub-arrays of sum = 7 ([7], [3,4] and [7]), but we will choose the first and third sub-arrays as the sum of their lengths is 2.
    

**Example 3:**
    
    
    **Input:** arr = [4,3,2,6,2,3,4], target = 6
    **Output:** -1
    **Explanation:** We have only one sub-array of sum = 6.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 1000`
  * `1 <= target <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1.java`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1.java)

```java
import java.util.*;

public class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1 {

    public int minSumOfLengths(int[] arr, int target) {
        Map<Integer, Integer> pos = new HashMap<>();
        pos.put(0, -1);
        int n = arr.length;
        int s = 0;
        int ans = n + 1;
        int minL = n;
        for (int i = 0; i < n; i++) {
            s += arr[i];
            if (pos.containsKey(s - target)) {
                int j = pos.get(s - target);
                int len = i - j;
                ans = Math.min(ans, len + (j == -1 ? n : arr[j]));
                minL = Math.min(minL, len);
            }
            arr[i] = minL;
            pos.put(s, i);
        }
        return ans == n + 1 ? -1 : ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2.java`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2.java)

```java
import java.util.*;

public class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2 {

    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length,
            ans = n + 1,
            sum = 0;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, n);
        for (int l = 0, r = 0; r < n; r++) {
            sum += arr[r];
            while (sum > target) sum -= arr[l++];
            dp[r + 1] = dp[r];
            if (sum == target) {
                ans = Math.min(ans, r - l + 1 + dp[l]);
                dp[r + 1] = Math.min(dp[r], r - l + 1);
            }
        }
        return ans == n + 1 ? -1 : ans;
    }
}
```

### 💡 Approach 3: Beats 100 % ✅ | No BS + Easy explanation With Breakdown💯 | Sliding Window + 1D DP — [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3.java`](./Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The main thing we need to figure out is how to find two valid subarrays without letting them overlap.

Since all the elements are positive, a sliding window works nicely here. We can keep expanding the window and whenever its sum becomes greater than target, move the left pointer until the sum becomes valid again.

Whenever the window sum becomes exactly target, we have found one valid subarray.

Now comes the important part.

Suppose the current subarray is:

[left ... right]

Its length is:

`right - left + 1`

For the second subarray, we obviously need something that ends before left.

So instead of searching for another subarray every time, we keep track of the shortest valid subarray seen so far.

That's what dp[i] stores:

dp[i] = shortest target-sum subarray found anywhere from index 0 to i.

So when we find a valid subarray starting at left, the best possible previous subarray is simply dp[left - 1].

We can then combine them:

`current length + dp[left - 1]`

and update the answer.
**Approach**

<!-- Describe your approach to solving the problem. -->
Use a sliding window with left and right to find subarrays whose sum is exactly target.

Since all numbers are positive, if the current sum becomes greater than target, move left forward and subtract those elements.
Whenever sum == target, we have found a valid subarray.

Calculate its length:

right - left + 1

If there is already a valid subarray before left, combine it with the current one:

length + dp[left - 1]

Update dp[right] with the shortest valid subarray found up to this point.
At the end, if we never found two valid non-overlapping subarrays, return -1.

The nice part is that both pointers only move forward, so we don't need any nested searching or Segment Tree.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

_Explanation source: [original post](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/solutions/8525396/)_

```java
import java.util.*;

public class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3 {
    public int minSumOfLengths(int[] arr, int target) {

        int n = arr.length;
        int INF = n + 1;

        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = INF;
        }

        int left = 0;
        int sum = 0;
        int ans = INF;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            while (sum > target) {
                sum -= arr[left];
                left++;
            }

            if (sum == target) {

                int len = right - left + 1;

                if (left > 0 && dp[left - 1] != INF) {
                    ans = Math.min(ans, len + dp[left - 1]);
                }

                dp[right] = len;
            }

            if (right > 0) {
                dp[right] = Math.min(dp[right], dp[right - 1]);
            }
        }

        return ans == INF ? -1 : ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/java/Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach1Test.java)
- [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/java/Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2Test.java)
- [`Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum/java/Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
