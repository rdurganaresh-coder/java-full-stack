<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2444 — Count Subarrays With Fixed Bounds

### *Stacks & Queues · Array, Queue, Sliding Window, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2444** | 🔴 Hard | Array, Queue, Sliding Window, Monotonic Queue | [`Solution2444_CountSubarraysWithFixedBounds_Approach1.java`](./Solution2444_CountSubarraysWithFixedBounds_Approach1.java) · [`Solution2444_CountSubarraysWithFixedBounds_Approach2.java`](./Solution2444_CountSubarraysWithFixedBounds_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-subarrays-with-fixed-bounds/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers `minK` and `maxK`.

A **fixed-bound subarray** of `nums` is a subarray that satisfies the following conditions:

  * The **minimum** value in the subarray is equal to `minK`.
  * The **maximum** value in the subarray is equal to `maxK`.



Return _the**number** of fixed-bound subarrays_.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,2,7,5], minK = 1, maxK = 5
    **Output:** 2
    **Explanation:** The fixed-bound subarrays are [1,3,5] and [1,3,5,2].
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1], minK = 1, maxK = 1
    **Output:** 10
    **Explanation:** Every subarray of nums is a fixed-bound subarray. There are 10 possible subarrays.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i], minK, maxK <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Sliding Window / Monotonic Queue |✅With Images |🚶‍♂️Example Walkthrough — [`Solution2444_CountSubarraysWithFixedBounds_Approach1.java`](./Solution2444_CountSubarraysWithFixedBounds_Approach1.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and we need to find the number of subarrays in `nums` where the **largest element** is `maxK` and **smallest element** is `minK`.
- **For example :** for `nums = [1, 3, 7, 5, 6]` and `minK = 3`, `maxK = 7`
    - The valid subarrays are `[3, 7]`, `[3, 7, 5]`, `[3, 7, 5, 6]` as the **largest** (max) element in these is `7` and the **smallest** (min) is `3`.
---
**🐢 Two Pointers / Brute Force [TLE]**

- The brute force approach is to simply **traverse through all the subarrays** and keep a track of the number of subarrays satisfying the condition stated in the problem statement.
- Although this gives the status **Time Limit Exceeded** due to the **high constraints :** `2 <= nums.length <= 10⁵`
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**💡 Using Double Deque / Monotonic Queue**

- When we're solving problems where we need to maintain or track the **max and min** for  subarrays, the simplest method is to maintain a **min & max deque** while using **sliding window**.
- **Min Deque →** Tracks the indices in a **monotonic increasing order** to find the **minimum element** in the window.
- **Max Deque →** Tracks the indices in a **monotonic decreasing order** to find the **maximum element** in the window.
- **Note →** The increasing / decreasing refers to the value of the elements in `nums[i]` and not the indices of the elements. Kindly remember this.
- We maintain a window from `left` to `i` and check for the minimum element being equal to `minK` using the `dq_min` and maximum element being equal to `maxK` using the `dq_max`.
- **For example :** for `nums = [1, 3, 5, 2, 7, 5]`, `minK = 2`, `maxK = 5`
- Initially our deque's remains empty at `nums[0] = 1`,

- At `nums[1] = 3`,
- As `minK <= nums[1] <= maxK`, we include it.

- At `nums[2] = 5`,
- Now as we're **maintaining monotonically ordered elements** therefore on finding a **large element** we
    - Insert that element into the `dq_min` **directly** as its larger than `dq_min.front()` or `3` and we're maintaining an **increasing ordered deque** here.
    - Clear elements then add `2` as we're maintaining a **decreasing ordered deque** here.
- **Note →** I repeat that the **increasing / decreasing** refers to the value of the elements in `nums[i]` and not the indices of the elements.

- At `nums[3] = 2`,
    - `deque_min` consists of elements with index → `[1, 2]` / value → `[3, 5]`
    - As we need to maintain an increasing order for `dq_min` therefore we first remove the elements from `dq_min` and then insert 2.
    - `deque_max` consists of elements with **index** → `[2]` / **value** → `[5]`
    - As we need to maintain a **decreasing order** here so we simply add the index of 2 to our deque.

- At `nums[4] = 7`,
- As 7 is not within the `minK` & `maxK` range therefore any subarray containing `7` cannot be a valid subarray so we **clear both the deque's**.
- And so on... This is how the updations of the min & max deque's work.
- We simply accumulate `start - left + 1` here as it’s just the count of valid starting‐indices for subarrays **ending** at `i`:
    - from `left` up to `start` inclusive, there are `start – left + 1` possible beginnings. This is explained in more detail in the solution below.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**📈📉 Double Deque Implementation**

---
**🚀 Using Sliding Window**

- Here we maintain three tracking variables `start`, `mini` and `maxi`.
    - **start →** Stores the index of the **last invalid element**
    - **mini →** Stores the index of the last `minK` encountered
    - **maxi →** Stores the index of the last `maxK` encountered
- We use `count` to store the total number of valid subarrays that are accumulated using :

- This means that as `start` stores the index of the last invalid element, so if there is a valid subarray then `start` must be **less than** (<) `mini` and `maxi`.
- **For example :** for any subarrays `[5, 2, 7, 3, 8]`, if `minK = 3`, `maxK = 7`
    - So the value of our first element where , `minK <= nums[i] <= maxK` is `nums[2] = 7`.
    - So our `start = i = 2`. Therefore valid subarrays are counted from here onwards and the start will always be **less than** (<) `mini` and `maxi`.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🚶‍♂️ Example Walkthrough**

- For `nums = [1, 3, 5, 2, 7, 5]`,  `minK = 2` and `maxK = 5`
- At `nums[0] = 1`,

- At `nums[1] = 3`,

- At `nums[2] = 5`,

- At `nums[3] = 2`,

- At `nums[4] = 7`,

- At `nums[5] = 5`,

- Therefore the **final answer** is 2.
---
**💻 Sliding Window Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-fixed-bounds/solutions/6687441/)_

```java
import java.util.*;

public class Solution2444_CountSubarraysWithFixedBounds_Approach1 {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long count = 0;
        for (int i = 0; i < nums.length; i++) {
            int mini = Integer.MAX_VALUE, maxi = Integer.MIN_VALUE;
            for (int j = i; j < nums.length; j++) {
                mini = Math.min(mini, nums[j]);
                maxi = Math.max(maxi, nums[j]);
                if (mini == minK && maxi == maxK) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 2:  ✅💻Single-Pass 💯🚀+ Boundary Tracking 📌+ Subarray Counting 🧩|⚡CLEAN & EASY✅【C++/Py3/Java/JS】 — [`Solution2444_CountSubarraysWithFixedBounds_Approach2.java`](./Solution2444_CountSubarraysWithFixedBounds_Approach2.java)

#### 📝 Explanation

**📘 Problem Summary**

We need to count the number of **fixed-bound subarrays** in an integer array `nums`, where a fixed-bound subarray satisfies:
- The **minimum value** in the subarray is equal to `minK`.
- The **maximum value** in the subarray is equal to `maxK`.

A subarray is a **contiguous** part of the array. Our task is to return the total count of such subarrays.

**Example 1:**

Input: nums = [1,3,5,2,7,5],
minK = 1,
maxK = 5
Output: 2
Explanation: The fixed-bound subarrays are [1,3,5] and [1,3,5,2].

**Example 2:**

Input: nums = [1,1,1,1],
minK = 1,
maxK = 1
Output: 10
Explanation: Every subarray is a fixed-bound subarray (10 possible subarrays).

**Constraints:**
- `2 <= nums.length <= 10^5`
- `1 <= nums[i], minK, maxK <= 10^6`

---

**🧠 Intuition**

To find fixed-bound subarrays, we need subarrays where:
- The **minimum value** is exactly `minK` (no value less than `minK`).
- The **maximum value** is exactly `maxK` (no value greater than `maxK`).

This implies that all elements in a valid subarray must be in the range `[minK, maxK]`, and the subarray must contain at least one `minK` and one `maxK`.

**Key Observations**

1. **Invalid Elements**: Any element `< minK` or `> maxK` acts as a **barrier**, splitting the array into segments. Subarrays cannot cross these barriers because they would violate the min/max conditions.
2. **Valid Subarrays within Segments**: For each segment (between barriers), we need to count subarrays that include at least one `minK` and one `maxK`, and all elements are in `[minK, maxK]`.
3. **Counting Strategy**: For each position, we can determine how many valid subarrays end at that position by tracking:
   - The most recent position of `minK`.
   - The most recent position of `maxK`.
   - The most recent position of an invalid element (barrier).
   - The number of valid subarrays is related to the positions of `minK` and `maxK` relative to the last barrier.

**Why Track These Positions?**

- A subarray ending at index `i` is valid if it contains both `minK` and `maxK` and does not include any invalid elements.
- The **earliest valid start** of such a subarray is just after the last invalid element (barrier).
- The subarray must include the **closer** of the most recent `minK` or `maxK` to ensure both are present.

This leads us to a **sliding window-like approach** where we track these positions and compute the count of valid subarrays efficiently.

---

**🧩 Approach**

We’ll use a **single-pass algorithm** to count fixed-bound subarrays by maintaining the positions of `minK`, `maxK`, and invalid elements. Here’s the step-by-step logic:

**Step 1: Initialize Variables**

- `pMin`: Index of the most recent occurrence of `minK` (initially `-1`).
- `pMax`: Index of the most recent occurrence of `maxK` (initially `-1`).
- `bad`: Index of the most recent element that is `< minK` or `> maxK` (initially `-1`).
- `ans`: Running count of valid subarrays (initially `0`).

**Step 2: Iterate Through the Array**

For each index `i` in `nums`:
- **Update Positions**:
  - If `nums[i] == minK`, update `pMin = i`.
  - If `nums[i] == maxK`, update `pMax = i`.
  - If `nums[i] < minK` or `nums[i] > maxK`, update `bad = i`.
- **Count Valid Subarrays**:
  - If both `pMin != -1` and `pMax != -1` (i.e., we’ve seen `minK` and `maxK` at least once):
    - The number of valid subarrays ending at `i` is determined by the **earliest position** we can start the subarray.
    - The earliest valid start is **after the last barrier** (i.e., `bad + 1`).
    - The subarray must include both `minK` and `maxK`, so the start must be at or before the **closer** of `pMin` and `pMax`.
    - Thus, the number of valid subarrays ending at `i` is:

    - Add this count to `ans`.

**Step 3: Return the Result**

After the loop, return `ans` as the total count of fixed-bound subarrays.

**Why `min(pMin, pMax) - bad`?**

- `min(pMin, pMax)` gives the position of the **closer** of `minK` or `maxK`, ensuring both are included in the subarray.
- Subtracting `bad` gives the number of positions from `bad + 1` to `min(pMin, pMax)`, which are all valid starting points for subarrays ending at `i`.
- `max(0, ...)` ensures we don’t count negative ranges (when `bad` is after `min(pMin, pMax)`).

**Edge Cases**

- **No `minK` or `maxK` in the array**: If `pMin` or `pMax` remains `-1`, no valid subarrays are counted (`ans` stays `0`).
- **All elements are `minK` and `maxK` (e.g., `minK == maxK`)**: Works correctly, as every subarray is valid (e.g., `[1,1,1,1]` with `minK = maxK = 1`).
- **Single invalid element**: Splits the array into two segments, and we count valid subarrays in each.

---

**📜 Pseudocode**

**🖼️ Canvas Visualization**

**⏱️ Complexity**

**Time Complexity: O(n)**

- Single pass through the array, with constant-time updates and calculations per index.

**Space Complexity: O(1)**

- Only a few variables (pMin, pMax, bad, ans) are used.

**💻 Code Implementation**

**🛠️ Deep Workaround Thinking Process**

**Initial Thought Process**

**Brute Force:**
- Check every possible subarray O(n²), find its min and max, and verify if they equal minK and maxK. This is too slow given n <= 10⁵.
- **Sliding Window Attempt:** A sliding window might seem appealing, but the requirement for exact minK and maxK makes it tricky to shrink the window efficiently.

- **Key Insight:**
 Invalid elements (< minK or > maxK) act as barriers. We can process the array in segments defined by these barriers.
Optimization: Instead of explicitly finding segments, track the most recent positions of minK, maxK, and barriers. For each index, compute how many subarrays ending there are valid by considering the constraint imposed by the last barrier and the positions of minK and maxK.

**Refining the Logic**

**Why min(pMin, pMax)?**

 A valid subarray must include both minK and maxK. The closer of the two positions is the “bottleneck” that must be included in the subarray.

Why subtract bad? The subarray cannot start before bad + 1, as it would include an invalid element. Thus, we count starting points from bad + 1 to min(pMin, pMax).

**Handling Edge Cases:**

- If minK == maxK, the subarray must contain only that value. The algorithm handles this naturally.

- If no minK or maxK exists, pMin or pMax stays -1, and no subarrays are counted.

- Large arrays are handled efficiently due to the O(n) single-pass approach.

**Why This Works**

The algorithm avoids redundant computation by maintaining state (pMin, pMax, bad) and computing the count incrementally.

It leverages the fact that the number of valid subarrays ending at i depends only on the most recent relevant positions, making it both elegant and efficient.

---

---

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-fixed-bounds/solutions/6687473/)_

```java
import java.util.*;

public class Solution2444_CountSubarraysWithFixedBounds_Approach2 {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        int pMin = -1, pMax = -1, bad = -1;
        long ans = 0;
        
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] == minK) pMin = i;
            if (nums[i] == maxK) pMax = i;
            if (nums[i] < minK || nums[i] > maxK) bad = i;
            if (pMin != -1 && pMax != -1) {
                ans += Math.max(0, Math.min(pMin, pMax) - bad);
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2444_CountSubarraysWithFixedBounds_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2444_count_subarrays_with_fixed_bounds/java/Solution2444_CountSubarraysWithFixedBounds_Approach1Test.java)
- [`Solution2444_CountSubarraysWithFixedBounds_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2444_count_subarrays_with_fixed_bounds/java/Solution2444_CountSubarraysWithFixedBounds_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
