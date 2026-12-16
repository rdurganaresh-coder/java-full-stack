<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3349 — Adjacent Increasing Subarrays Detection I

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3349** | 🟢 Easy | Array | [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1.java`](./Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1.java) · [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2.java`](./Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2.java) · [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3.java`](./Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3.java) | [Open Problem](https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of `n` integers and an integer `k`, determine whether there exist **two** **adjacent** subarrays of length `k` such that both subarrays are **strictly** **increasing**. Specifically, check if there are **two** subarrays starting at indices `a` and `b` (`a < b`), where:

  * Both subarrays `nums[a..a + k - 1]` and `nums[b..b + k - 1]` are **strictly increasing**.
  * The subarrays must be **adjacent** , meaning `b = a + k`.



Return `true` if it is _possible_ to find **two** such subarrays, and `false` otherwise.

**Example 1:**

**Input:** nums = [2,5,7,8,9,2,3,4,3,1], k = 3

**Output:** true

**Explanation:**

  * The subarray starting at index `2` is `[7, 8, 9]`, which is strictly increasing.
  * The subarray starting at index `5` is `[2, 3, 4]`, which is also strictly increasing.
  * These two subarrays are adjacent, so the result is `true`.



**Example 2:**

**Input:** nums = [1,2,3,4,4,4,4,5,6,7], k = 5

**Output:** false

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 < 2 * k <= nums.length`
  * `-1000 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1.java`](./Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1.java)

```java
import java.util.*;

public class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1 {

    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int n = nums.size();
        int cnt = 1;
        int precnt = 0;
        int ans = 0;

        for (int i = 1; i < n; ++i) {
            if (nums.get(i) > nums.get(i - 1)) {
                ++cnt;
            } else {
                precnt = cnt;
                cnt = 1;
            }
            ans = Math.max(ans, Math.min(precnt, cnt));
            ans = Math.max(ans, cnt / 2);
        }

        return ans >= k;
    }
}
```

### 💡 Approach 2: Adjacent Increasing Subarrays Detection I | Beat 100% | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2.java`](./Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to determine if there exist two **adjacent** subarrays of length `k` that are both **strictly increasing**.
Instead of checking every possible subarray separately, we can track the lengths of **increasing runs** as we traverse the array.
If two consecutive increasing runs each have length at least `k`, then such subarrays exist.

---

**Approach**

1. Use two counters:
   - `inc` → length of the current strictly increasing run.
   - `prevInc` → length of the previous increasing run.
2. Traverse the array:
   - If `nums[i] > nums[i - 1]`, increment `inc`.
   - Otherwise, assign `prevInc = inc` and reset `inc = 1`.
3. After each update, check if both the previous and current runs can form subarrays of size `k`.
   - This is true if `min(prevInc, inc) >= k`.
4. If found, return `true`. Otherwise, continue until the end and return `false`.

---

**Complexity**

- **Time complexity:** $$O(N)$$
- **Space complexity:** $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/solutions/7273227/)_

```java
import java.util.*;

public class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2 {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int n = nums.size();
        int inc = 1, prevInc = 0, maxLen = 0;
        for (int i = 1; i < n; i++) {
            if (nums.get(i) > nums.get(i - 1)) inc++;
            else {
                prevInc = inc;
                inc = 1;
            }
            maxLen = Math.max(maxLen, Math.max(inc >> 1, Math.min(prevInc, inc)));
            if (maxLen >= k) return true;
        }
        return false;
    }
}
```

### 💡 Approach 3: Simple Solution | O(n) Time Complexity — [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3.java`](./Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3.java)

#### 📝 Explanation

**Intuition**

To detect adjacent strictly increasing subarrays of length k, we need to monitor whether both the current and the previous subarray segments maintain the increasing property. If it breaks the pattern, we reset and continue scanning.

**Approach**

We iterate through the array starting from index k + 1, comparing:

nums[j] > nums[j - 1] → checks if the current subarray is increasing

nums[j - k] > nums[j - k - 1] → checks if the previous subarray is increasing

We use a counter knew initialized to k - 1. Each time both conditions are satisfied, we decrement knew. If either fails, we reset knew to k - 1. If knew reaches zero, it means we’ve found k consecutive positions where both subarrays are strictly increasing.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/solutions/7273230/)_

```java
import java.util.*;

public class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3 {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int knew = k - 1;
        if (knew == 0) return true;
        for (int j = k + 1; j < nums.size(); j++) {
            if (nums.get(j) > nums.get(j - 1) && nums.get(j - k) > nums.get(j - k - 1)) {
                knew--;
            } else {
                knew = k - 1;
            }
            if (knew == 0) return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3349_adjacent_increasing_subarrays_detection_i/java/Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1Test.java)
- [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3349_adjacent_increasing_subarrays_detection_i/java/Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2Test.java)
- [`Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3349_adjacent_increasing_subarrays_detection_i/java/Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
