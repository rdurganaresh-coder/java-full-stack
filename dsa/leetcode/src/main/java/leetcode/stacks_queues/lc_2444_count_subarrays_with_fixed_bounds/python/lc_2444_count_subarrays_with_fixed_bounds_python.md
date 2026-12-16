[← Back to Stacks & Queues](../../README.md)

# 🧩 #2444 — Count Subarrays With Fixed Bounds (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2444_CountSubarraysWithFixedBounds_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2444_count_subarrays_with_fixed_bounds/Solution2444_CountSubarraysWithFixedBounds_Approach1_test.py) · [`Solution2444_CountSubarraysWithFixedBounds_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2444_count_subarrays_with_fixed_bounds/Solution2444_CountSubarraysWithFixedBounds_Approach2_test.py) · [`Solution2444_CountSubarraysWithFixedBounds_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2444_count_subarrays_with_fixed_bounds/Solution2444_CountSubarraysWithFixedBounds_Approach3_test.py)

### 🐍 Python 1:  ✅💻Single-Pass 💯🚀+ Boundary Tracking 📌+ Subarray Counting 🧩|⚡CLEAN & EASY✅【C++/Py3/Java/JS】 — [`Solution2444_CountSubarraysWithFixedBounds_Approach1.py`](./Solution2444_CountSubarraysWithFixedBounds_Approach1.py)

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

```python
class Solution2444_CountSubarraysWithFixedBounds_Approach1:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        pMin = pMax = bad = -1
        ans = 0

        for i, num in enumerate(nums):
            if num == minK:
                pMin = i
            if num == maxK:
                pMax = i
            if num < minK or num > maxK:
                bad = i
            if pMin != -1 and pMax != -1:
                ans += max(0, min(pMin, pMax) - bad)

        return ans
```

### 🐍 Python 2: Beats 100% || 📊 Count Subarrays with Fixed Bounds 📏📐 — [`Solution2444_CountSubarraysWithFixedBounds_Approach2.py`](./Solution2444_CountSubarraysWithFixedBounds_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

To form a valid subarray, we need all values between `minK` and `maxK`, and the subarray **must include both `minK` and `maxK` at least once**. By walking through the array and remembering the last seen indexes of `minK`, `maxK`, and any invalid number, we can count valid subarrays ending at each position.

**🔍 Approach**

1. Iterate through the array:
   - Keep track of the last occurrence of:
     - `minK` → `lastMinKIndex`
     - `maxK` → `lastMaxKIndex`
     - any value **outside** bounds → `lastInvalidIndex`
2. At each position `i`:
   - The earliest a valid subarray could start is after the last invalid index.
   - If both `minK` and `maxK` have been seen since then, count the subarrays ending at `i`.
   - Add `max(0, min(lastMinKIndex, lastMaxKIndex) - lastInvalidIndex)` to result.

**📊 Complexity**

- **Time complexity:** $$O(n)$$
  Single pass through the array.

- **Space complexity:** $$O(1)$$
  Only a few variables used for tracking indices.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-fixed-bounds/solutions/6687646/)_

```python
class Solution2444_CountSubarraysWithFixedBounds_Approach2:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        total = 0
        last_invalid = last_min = last_max = -1

        for i, num in enumerate(nums):
            if num < minK or num > maxK:
                last_invalid = i
            if num == minK:
                last_min = i
            if num == maxK:
                last_max = i

            valid_start = min(last_min, last_max)
            total += max(0, valid_start - last_invalid)

        return total
```

### 🐍 Python 3: Sliding window in single loop||beats 100% — [`Solution2444_CountSubarraysWithFixedBounds_Approach3.py`](./Solution2444_CountSubarraysWithFixedBounds_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago. Sliding windows in a single loop. Python, C codes are added.

To make sliding window & honor the bit manipulation it is suggested to solve [3097. Shortest Subarray With OR at Least K II
](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/solutions/4951955/sliding-window-bit-manipulation-46ms-beats-100/
)

Moving 2 pointers `l, r` like other sliding window questions, such as in solving [2799. Count Complete Subarrays in an Array](https://leetcode.com/problems/count-complete-subarrays-in-an-array/solutions/6681770/bitset-sliding-windowbeats-100-by-anwend-nzvh/) (but if `nums[r]` is outside of the bounds, moving `l=r+1`, i.e. skip it).

Keep  `nums[l..r]` having the values among `[minK, maxK]`; if shrinking window by increasing `l`  up to the `k=min(mini, maxi)` where `mini & maxi` is the the last index for `minK` or `maxK` resp., it is still a such array.

So, the __increment__ for each iteration will be `max((k-l+1),0)`
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `long long ans=0`
2. let `maxi=-1, mini=-1 , s=|nums|`
3. A single loop can do the task

**Real RUN for testcase**

Add some ouputs to the submitted code. Let `nums=[1,3,5,2,7,5]`, `minK=1`, `maxK=5`
The process is as below

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++/C 0ms beats 100%**

**Some LC question can be solved by sliding window in a single loop**

[2379. Minimum Recolors to Get K Consecutive Black Blocks](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/solutions/6510851/sliding-window-with-fixed-len-beats-100/)

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-fixed-bounds/solutions/6687374/)_

```python
class Solution2444_CountSubarraysWithFixedBounds_Approach3:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        ans=0
        maxi, mini, s, l=-1, -1, len(nums), 0
        for r, x in enumerate(nums):
            if x<minK or x>maxK:
                l=r+1
                continue
            if x==maxK: maxi=r
            if x==minK: mini=r
            ans+=max((min(maxi, mini)-l+1),0)
        return ans
```
