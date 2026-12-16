[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2962 — Count Subarrays Where Max Element Appears at Least K Times (Python)

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`.

Return _the number of subarrays where the**maximum** element of _`nums` _appears**at least** _`k` _times in that subarray._

A **subarray** is a contiguous sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,3,3], k = 2
    **Output:** 6
    **Explanation:** The subarrays that contain the element 3 at least 2 times are: [1,3,2,3], [1,3,2,3,3], [3,2,3], [3,2,3,3], [2,3,3] and [3,3].
    

**Example 2:**
    
    
    **Input:** nums = [1,4,2,1], k = 3
    **Output:** 0
    **Explanation:** No subarray contains the element 4 at least 3 times.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1_test.py) · [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2_test.py) · [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1.py`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1.py)

```python
class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_element = max(nums)
        ans = start = max_elements_in_window = 0

        for end in range(len(nums)):
            if nums[end] == max_element:
                max_elements_in_window += 1
            while max_elements_in_window == k:
                if nums[start] == max_element:
                    max_elements_in_window -= 1
                start += 1
            ans += start
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2.py`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2.py)

```python
class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_element = max(nums)
        indexes_of_max_elements = []
        ans = 0

        for index, element in enumerate(nums):

            if element == max_element:
                indexes_of_max_elements.append(index)

            freq = len(indexes_of_max_elements)
            if freq >= k:
                ans += indexes_of_max_elements[-k] + 1

        return ans
```

### 🐍 Python 3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3.py`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3.py)

#### 📝 Explanation

---
---

---

**🧠 Intuition**

We're asked to count subarrays where the **maximum element in the entire array** appears **exactly `k` times**.
To do this efficiently, we can use the **sliding window** technique, focusing on maintaining a window where the count of the maximum element is tracked.

---

**⚙️ Approach**

1. **Find the global maximum element** in the array.
2. Use two pointers (`l`, `r`) to form a window.
3. As you iterate through the array:
   - Count how many times the global max appears in the current window (`maxFound`).
   - When `maxFound == k`, all subarrays starting at `l` and ending at or after `r` (up to `n - 1`) will be valid, so we add `n - r` to the count.
   - Move the left pointer to reduce `maxFound` back below `k`.

This is efficient because we only process each element at most twice (once by `r`, once by `l`).

---

**📊 Complexity**

- **Time complexity:** $$O(n)$$
  Both the initial max search and the sliding window loop run in linear time.

- **Space complexity:** $$O(1)$$
  Only a few variables are used; no extra memory based on input size.

---

---

**DRY RUN**

Given an array, count the number of subarrays where the **maximum element** appears **exactly `k` times**.

---

**🎯 Example**

Suppose:

- Global maximum = **3**

We want subarrays where **`3` appears exactly 2 times**.

---

**🧩 Step-by-Step Sliding Window Simulation**

We maintain:
- `l` = left pointer
- `r` = right pointer
- `maxFound` = number of times the global maximum `3` has been found between `l` and `r`

| Step | `r` | `nums[r]` | Action | `maxFound` | Window `[l..r]` | `count` Increment |
|:----:|:---:|:---------:|:------:|:----------:|:--------------:|:-----------------:|
| 1 | 0 | 1 | Not max | 0 | [1] | 0 |
| 2 | 1 | 3 | Found max | 1 | [1,3] | 0 |
| 3 | 2 | 3 | Found max | 2 | [1,3,3] | ✅ `maxFound == k` → add `(n - r) = 5 - 2 = 3` subarrays |
|   |   |   | Shift `l` → `nums[0]=1` not max → no change | | |
|   |   |   | Shift `l=1` | | |
|   |   |   | Shift `l=2` → `nums[1]=3` is max → decrement `maxFound=1` | | |
| 4 | 3 | 2 | Not max | 1 | [3,2] | 0 |
| 5 | 4 | 3 | Found max | 2 | [3,2,3] | ✅ `maxFound == k` → add `(n - r) = 5 - 4 = 1` subarrays |
|   |   |   | Shift `l=3` | | |
|   |   |   | Shift `l=4` → `nums[3]=2` not max → no change | | |
|   |   |   | Shift `l=5` → `nums[4]=3` is max → decrement `maxFound=1` | | |

**Final `count` = 3 + 1 = **4**

---
**🧮 Subarrays Counted**

- `[1, 3, 3]`
- `[3, 3]`
- `[3, 2, 3]`
- `[2, 3]`

---

**🖼️ Visual Diagram**

Here’s a rough visualization of the window shifting:

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/solutions/6697524/)_

```python
class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_el = max(nums)
        count = 0
        l = 0
        max_found = 0
        n = len(nums)

        for r in range(n):
            if nums[r] == max_el:
                max_found += 1

            while max_found == k:
                count += n - r
                if nums[l] == max_el:
                    max_found -= 1
                l += 1

        return count
```
