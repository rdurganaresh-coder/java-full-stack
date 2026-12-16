[← Back to Stacks & Queues](../../README.md)

# 🧩 #456 — 132 Pattern (Python)

## 📖 Problem Statement

Given an array of `n` integers `nums`, a **132 pattern** is a subsequence of three integers `nums[i]`, `nums[j]` and `nums[k]` such that `i < j < k` and `nums[i] < nums[k] < nums[j]`.

Return `true` _if there is a**132 pattern** in _`nums` _, otherwise, return_`false` _._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** false
    **Explanation:** There is no 132 pattern in the sequence.
    

**Example 2:**
    
    
    **Input:** nums = [3,1,4,2]
    **Output:** true
    **Explanation:** There is a 132 pattern in the sequence: [1, 4, 2].
    

**Example 3:**
    
    
    **Input:** nums = [-1,3,2,0]
    **Output:** true
    **Explanation:** There are three 132 patterns in the sequence: [-1, 3, 2], [-1, 3, 0] and [-1, 2, 0].
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 2 * 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0456_Problem132Pattern_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0456_132_pattern/Solution0456_Problem132Pattern_Approach1_test.py) · [`Solution0456_Problem132Pattern_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0456_132_pattern/Solution0456_Problem132Pattern_Approach2_test.py) · [`Solution0456_Problem132Pattern_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0456_132_pattern/Solution0456_Problem132Pattern_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0456_Problem132Pattern_Approach1.py`](./Solution0456_Problem132Pattern_Approach1.py)

```python
class Solution0456_Problem132Pattern_Approach1:
    def find132pattern(self, nums: List[int]) -> bool:
        for i in range(len(nums) - 2):
            for j in range(i + 1, len(nums) - 1):
                for k in range(j + 1, len(nums)):
                    if nums[i] < nums[k] < nums[j]:
                        return True
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0456_Problem132Pattern_Approach2.py`](./Solution0456_Problem132Pattern_Approach2.py)

```python
class Solution0456_Problem132Pattern_Approach2:
    def find132pattern(self, nums: List[int]) -> bool:
        min_i = inf
        for j in range(len(nums) - 1):
            min_i = min(min_i, nums[j])
            for k in range(j + 1, len(nums)):
                if min_i < nums[k] < nums[j]:
                    return True
        return False
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0456_Problem132Pattern_Approach3.py`](./Solution0456_Problem132Pattern_Approach3.py)

```python
class Solution0456_Problem132Pattern_Approach3:
    def find132pattern(self, nums: List[int]) -> bool:
        intervals = []
        i = 1
        min_point_after_last_peak_index = 0
        for i in range(len(nums)):
            # if we encounter a falling edge, then element i - 1 is a peak
            if nums[i] < nums[i - 1]:
                # make sure the peak occurs after the rising edge's minimum
                if min_point_after_last_peak_index < i - 1:
                    # nums[min_point_after_last_peak_index...(i-1)] is a valid rising peak
                    intervals.append(
                        (nums[min_point_after_last_peak_index], nums[i - 1])
                    )
                # the current element is the minimum for the next rising peak
                min_point_after_last_peak_index = i
            for interval in intervals:
                if interval[0] < nums[i] < interval[1]:
                    return True
        return False
```
