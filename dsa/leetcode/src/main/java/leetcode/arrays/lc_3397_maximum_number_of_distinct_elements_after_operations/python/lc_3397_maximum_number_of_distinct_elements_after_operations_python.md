[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3397 — Maximum Number of Distinct Elements After Operations (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

You are allowed to perform the following **operation** on each element of the array **at most** _once_ :

  * Add an integer in the range `[-k, k]` to the element.



Return the **maximum** possible number of **distinct** elements in `nums` after performing the **operations**.

**Example 1:**

**Input:** nums = [1,2,2,3,3,4], k = 2

**Output:** 6

**Explanation:**

`nums` changes to `[-1, 0, 1, 2, 3, 4]` after performing operations on the first four elements.

**Example 2:**

**Input:** nums = [4,4,4,4], k = 1

**Output:** 3

**Explanation:**

By adding -1 to `nums[0]` and 1 to `nums[1]`, `nums` changes to `[3, 5, 4, 4]`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1_test.py`](../../../../../../test/python/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1_test.py) · [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2_test.py`](../../../../../../test/python/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2_test.py) · [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3_test.py`](../../../../../../test/python/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1.py`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1.py)

```python
class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1:
    def maxDistinctElements(self, nums: List[int], k: int) -> int:
        nums.sort()

        cnt = 0
        prev = -math.inf

        for num in nums:
            curr = min(max(num - k, prev + 1), num + k)
            if curr > prev:
                cnt += 1
                prev = curr

        return cnt
```

### 🐍 Python 2: Maximum Number of Distinct Elements After Operations | Most Efficient | Java | C++ | C | Python3 — [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2.py`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2.py)

#### 📝 Explanation

**Intuition**

- We want to maximize the number of distinct elements in the array by adjusting each value within a limited range `[-k, k]`.
- Sorting helps because we can then greedily assign the smallest possible valid number for each element that is still greater than the previously chosen one.
- This guarantees the maximum count of unique values without breaking the allowed range.

---

**Approach**

1. **Sort** the array in ascending order.
2. Keep a variable `prev` to store the last used distinct value (initialize very small).
3. For each element `a` in the sorted array:
   - Calculate its valid range `[a - k, a + k]`.
   - Pick the smallest possible value `x = max(prev + 1, a - k)` that is still distinct.
   - If `x <= a + k`, count it and update `prev = x`.
4. The final count represents the **maximum number of distinct elements** we can achieve.

---

**Complexity**

- Time complexity: $$O(NlogN)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/solutions/7282866/)_

```python
class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2:
    def maxDistinctElements(self, nums: List[int], k: int) -> int:
        if not nums:
            return 0
        nums.sort()
        count = 0
        prev = -(1 << 30)
        for a in nums:
            low = a - k
            high = a + k
            x = prev + 1
            if x < low:
                x = low
            if x <= high:
                count += 1
                prev = x
        return count
```

### 🐍 Python 3: Solution for the day — [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3.py`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/solutions/7282990/)_

```python
from typing import List

class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3:
    def maxDistinctElements(self, nums: List[int], k: int) -> int:
        nums.sort()
        last_picked = -10**18
        distinct_count = 0
        for num in nums:
            lower_bound = num - k
            upper_bound = num + k
            if last_picked < lower_bound:
                last_picked = lower_bound
            else:
                last_picked += 1
            if last_picked <= upper_bound:
                distinct_count += 1
            else:
                last_picked -= 1

        return distinct_count
```
