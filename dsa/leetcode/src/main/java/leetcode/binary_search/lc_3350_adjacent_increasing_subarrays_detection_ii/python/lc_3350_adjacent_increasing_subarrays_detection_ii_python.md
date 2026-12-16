[← Back to Binary Search](../../README.md)

# 🧩 #3350 — Adjacent Increasing Subarrays Detection II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1_test.py) · [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2_test.py) · [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1.py`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1.py)

```python
class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1:
    def maxIncreasingSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        cnt, precnt, ans = 1, 0, 0
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                cnt += 1
            else:
                precnt, cnt = cnt, 1
            ans = max(ans, min(precnt, cnt))
            ans = max(ans, cnt // 2)
        return ans
```

### 🐍 Python 2: Adjacent Inc Subarrays Detection II | Beats 96% | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2.py`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2.py)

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

```python
class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2:
    def maxIncreasingSubarrays(self, nums: list[int]) -> int:
        n = len(nums)
        up, preUp, res = 1, 0, 0
        for i in range(1, n):
            if nums[i] > nums[i-1]:
                up += 1
            else:
                preUp = up
                up = 1
            half = up >> 1
            m = min(preUp, up)
            candidate = max(half, m)
            if candidate > res:
                res = candidate
        return res
```

### 🐍 Python 3: From Brute force to Single Pass O(n) | C++ | Python | Java | JS ✅ — [`Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3.py`](./Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3.py)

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

```python
class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3:
    def maxIncreasingSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        max_k = 0
        prev, curr = 0, 1

        # walk through and track the length of increasing runs
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                # still climbing the hill
                curr += 1
            else:
                # hit a break! time to calculate what we can get
                # option 1: split the current run in half
                # option 2: use prev run + current run back-to-back
                max_k = max(max_k, curr // 2, min(prev, curr))

                # current run becomes the previous for next iteration
                prev = curr
                curr = 1  # reset for new run

        # don't forget the last run
        # (no break at the end to trigger calculation)
        max_k = max(max_k, curr // 2, min(prev, curr))        
        return max_k
```
