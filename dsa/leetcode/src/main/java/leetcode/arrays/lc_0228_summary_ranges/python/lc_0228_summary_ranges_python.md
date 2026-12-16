[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #228 — Summary Ranges (Python)

## 📖 Problem Statement

You are given a **sorted unique** integer array `nums`.

A **range** `[a,b]` is the set of all integers from `a` to `b` (inclusive).

Return _the**smallest sorted** list of ranges that **cover all the numbers in the array exactly**_. That is, each element of `nums` is covered by exactly one of the ranges, and there is no integer `x` such that `x` is in one of the ranges but not in `nums`.

Each range `[a,b]` in the list should be output as:

  * `"a->b"` if `a != b`
  * `"a"` if `a == b`



**Example 1:**
    
    
    **Input:** nums = [0,1,2,4,5,7]
    **Output:** ["0->2","4->5","7"]
    **Explanation:** The ranges are:
    [0,2] --> "0->2"
    [4,5] --> "4->5"
    [7,7] --> "7"
    

**Example 2:**
    
    
    **Input:** nums = [0,2,3,4,6,8,9]
    **Output:** ["0","2->4","6","8->9"]
    **Explanation:** The ranges are:
    [0,0] --> "0"
    [2,4] --> "2->4"
    [6,6] --> "6"
    [8,9] --> "8->9"
    

**Constraints:**

  * `0 <= nums.length <= 20`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * All the values of `nums` are **unique**.
  * `nums` is sorted in ascending order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0228_SummaryRanges_test.py`](../../../../../../test/python/arrays/lc_0228_summary_ranges/Solution0228_SummaryRanges_test.py)

### 🐍 Python 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0228_SummaryRanges.py`](./Solution0228_SummaryRanges.py)

#### 📝 Explanation

**Intuition**

Given a sorted and unique array of integers, we need to find continuous ranges and return a list of formatted ranges. The approach focuses on identifying the start and end of each contiguous sequence, then formatting these ranges based on whether they contain one or more elements.

---

**Approach**

1. **Initialization**: Start by iterating over the array. Maintain two pointers or variables:
   - `start` to track the beginning of a potential range.
   - `end` to determine the end of the current contiguous range.

2. **Iteration**:
   - Traverse through the array and check if the current number is consecutive to the previous one.
   - If it is not consecutive, close the current range and start a new one.

3. **Range Formatting**:
   - If `start == end`, the range consists of a single number.
   - Otherwise, format it as `start->end`.

4. **Edge Cases**:
   - Handle empty arrays.
   - Handle arrays with only one element.

---

**Algorithm Steps**

1. Initialize `start` to the first element of `nums`.
2. Iterate through `nums`:
   - If a gap between `nums[i]` and `nums[i-1]` exists, record the range `[start, nums[i-1]]` and reset `start` to `nums[i]`.
3. At the end of the loop, add the final range.
4. Return the formatted ranges.

---

**C++**

---

**Java**

---

**Python**

---

**Complexity Analysis**

- **Time Complexity**: O(n), where n is the length of `nums`. Each element is visited once.
- **Space Complexity**: O(1) for constant space usage apart from the result.

---

**Explanation of Logic**

- **Contiguous Detection**: The key is to check if the current number is not consecutive with the previous one (`nums[i] != nums[i-1] + 1`). If so, we finalize the current range.
- **Efficient Range Storage**: Directly push a single number or a range into the result list using minimal conditions. This ensures simplicity and clarity.

_Explanation source: [original post](https://leetcode.com/problems/summary-ranges/solutions/6116130/)_

```python
class Solution0228_SummaryRanges:
    def summaryRanges(self, nums):
        result = []
        if not nums:
            return result

        start = nums[0]
        for i in range(1, len(nums) + 1):
            if i == len(nums) or nums[i] != nums[i - 1] + 1:
                if start == nums[i - 1]:
                    result.append(str(start))
                else:
                    result.append(f"{start}->{nums[i - 1]}")
                if i < len(nums):
                    start = nums[i]
        return result
```
