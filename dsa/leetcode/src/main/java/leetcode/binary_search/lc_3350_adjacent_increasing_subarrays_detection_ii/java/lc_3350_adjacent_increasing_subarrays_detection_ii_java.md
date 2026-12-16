<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3350 — Adjacent Increasing Subarrays Detection II

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3350** | 🟡 Medium | Array, Binary Search | [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1.java`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1.java) · [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2.java`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2.java) · [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3.java`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of `n` integers, your task is to find the **maximum** value of `k` for which there exist **two** adjacent subarrays of length `k` each, such that both subarrays are **strictly** **increasing**. Specifically, check if there are **two** subarrays of length `k` starting at indices `a` and `b` (`a < b`), where:

  * Both subarrays `nums[a..a + k - 1]` and `nums[b..b + k - 1]` are **strictly increasing**.
  * The subarrays must be **adjacent** , meaning `b = a + k`.



Return the **maximum** _possible_ value of `k`.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**

**Input:** nums = [2,5,7,8,9,2,3,4,3,1]

**Output:** 3

**Explanation:**

  * The subarray starting at index 2 is `[7, 8, 9]`, which is strictly increasing.
  * The subarray starting at index 5 is `[2, 3, 4]`, which is also strictly increasing.
  * These two subarrays are adjacent, and 3 is the **maximum** possible value of `k` for which two such adjacent strictly increasing subarrays exist.



**Example 2:**

**Input:** nums = [1,2,3,4,4,4,4,5,6,7]

**Output:** 2

**Explanation:**

  * The subarray starting at index 0 is `[1, 2]`, which is strictly increasing.
  * The subarray starting at index 2 is `[3, 4]`, which is also strictly increasing.
  * These two subarrays are adjacent, and 2 is the **maximum** possible value of `k` for which two such adjacent strictly increasing subarrays exist.



**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1.java`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1.java)

```java
import java.util.*;

public class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1 {

    public int maxIncreasingSubarrays(List<Integer> nums) {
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

        return ans;
    }
}
```

### 💡 Approach 2: Adjacent Inc Subarrays Detection II | Beats 96% | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2.java`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2.java)

#### 📝 Explanation

**Intuition**

- We need to find the **maximum length `k`** such that there exist **two adjacent strictly increasing subarrays** of length `k`.
- While traversing the array, we can track how long the current strictly increasing sequence (`up`) is, and how long the previous one (`preUp`) was.
- At every point where an increase breaks, we can compare these two consecutive runs to determine how large adjacent increasing subarrays can be.

---

**Approach**

1. Maintain:
   - `up`: length of the current strictly increasing segment.
   - `preUp`: length of the previous strictly increasing segment.
   - `res`: the maximum valid length `k` found so far.
2. Traverse the array:
   - If `nums[i] > nums[i - 1]`, increase `up`.
   - Otherwise, assign `preUp = up` and reset `up = 1`.
3. For each step, the maximum adjacent increasing subarray length can be either:
   - `up >> 1` (half of a long continuous increasing sequence), or
   - `min(preUp, up)` (if the increase breaks between two runs).
   Take the larger of these values and update `res`.
4. Return `res` as the maximum possible `k`.

---

**Complexity**

- **Time complexity:** $$O(N)$$
- **Space complexity:** $$O(1)$$

---

_Explanation source: [original post](https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/solutions/7275640/)_

```java
import java.util.*;

public class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2 {
    public int maxIncreasingSubarrays(List<Integer> nums) {
        int n = nums.size();
        int up = 1, preUp = 0, res = 0;
        for (int i = 1; i < n; i++) {
            if (nums.get(i) > nums.get(i - 1)) {
                up++;
            } else {
                preUp = up;
                up = 1;
            }
            int half = up >> 1;
            int min = preUp < up ? preUp : up;
            int candidate = half > min ? half : min;
            if (candidate > res) res = candidate;
        }
        return res;
    }
}
```

### 💡 Approach 3: From Brute force to Single Pass O(n) | C++ | Python | Java | JS ✅ — [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3.java`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3.java)

#### 📝 Explanation

**What's the problem asking?**

> *Problem link: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/*

We need to find the largest value of $$k$$ such that there exist **two adjacent subarrays** of length $$k$$ each that are both **strictly increasing**.

That means:

We need to find the **Key Constraints:**
- Subarrays must be **strictly increasing** (each element > previous)
- Subarrays must be **adjacent** (second starts right after first ends)
- We want the **maximum possible k**

---

**Intuition**

The trick here is recognizing that we're basically looking at **"runs"** of increasing numbers. Think of the array as a series of uphill climbs:

Now here's the **aha moment** - there are TWO ways to get adjacent increasing subarrays:

**Case 1: Split a Single Run in Half**

**Case 2: Use Two Consecutive Runs**

---

**Approach**

**Brute Force**

The naive approach would be:
1. Try every possible starting position `a`
2. For each `a`, try every possible length `k`
3. Check if both `nums[a...a+k-1]` and `nums[a+k...a+2k-1]` are strictly increasing

**Why it's slow:** We're doing redundant checks - verifying the same subarrays multiple times!

---

**Optimal Solution**

**Core Insight:** We can track increasing runs in **one pass** and make decisions on the fly!

**Step-by-step trace:**

**Visual representation of the two cases:**

---

**Complexity**

- **Time complexity:** $O(n)$
  - Single pass through the array
  - Constant work per element

- **Space complexity:** $O(1)$
  - Only three variables: `prev`, `curr`, `maxK`
  - No extra data structures needed

---

**Test Cases**

---

<!-- # Code

 -->

_Explanation source: [original post](https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/solutions/7276603/)_

```java
import java.util.*;

public class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3 {
    public int maxIncreasingSubarrays(int[] nums) {
        int n = nums.length;
        int maxK = 0, prev = 0, curr = 1;        
        // walk through and track the length of increasing runs
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i - 1]) {
                // still climbing the hill
                curr++;
            } else {
                // hit a break! time to calculate what we can get
                // option 1: split the current run in half
                // option 2: use prev run + current run back-to-back
                maxK = Math.max(maxK, Math.max(curr / 2, Math.min(prev, curr)));
                
                // current run becomes the previous for next iteration
                prev = curr;
                curr = 1;  // reset for new run
            }
        }        
        // don't forget the last run (no break at the end to trigger calculation)
        maxK = Math.max(maxK, Math.max(curr / 2, Math.min(prev, curr)));        
        return maxK;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/java/Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1Test.java)
- [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/java/Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2Test.java)
- [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/java/Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
