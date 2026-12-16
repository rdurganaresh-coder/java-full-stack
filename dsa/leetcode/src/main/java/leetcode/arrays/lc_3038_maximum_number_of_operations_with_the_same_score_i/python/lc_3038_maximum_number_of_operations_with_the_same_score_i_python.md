[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3038 — Maximum Number of Operations With the Same Score I (Python)

## 📖 Problem Statement

You are given an array of integers `nums`. Consider the following operation:

  * Delete the first two elements `nums` and define the _score_ of the operation as the sum of these two elements.



You can perform this operation until `nums` contains fewer than two elements. Additionally, the **same** _score_ must be achieved in **all** operations.

Return the **maximum** number of operations you can perform.

**Example 1:**

**Input:** nums = [3,2,1,4,5]

**Output:** 2

**Explanation:**

  * We can perform the first operation with the score `3 + 2 = 5`. After this operation, `nums = [1,4,5]`.
  * We can perform the second operation as its score is `4 + 1 = 5`, the same as the previous operation. After this operation, `nums = [5]`.
  * As there are fewer than two elements, we can't perform more operations.



**Example 2:**

**Input:** nums = [1,5,3,3,4,1,3,2,2,3]

**Output:** 2

**Explanation:**

  * We can perform the first operation with the score `1 + 5 = 6`. After this operation, `nums = [3,3,4,1,3,2,2,3]`.
  * We can perform the second operation as its score is `3 + 3 = 6`, the same as the previous operation. After this operation, `nums = [4,1,3,2,2,3]`.
  * We cannot perform the next operation as its score is `4 + 1 = 5`, which is different from the previous scores.



**Example 3:**

**Input:** nums = [5,3]

**Output:** 1

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3038_maximum_number_of_operations_with_the_same_score_i/Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1_test.py) · [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3038_maximum_number_of_operations_with_the_same_score_i/Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2_test.py)

### 🐍 Python 1: 3038. Maximum Number of Operations With..., Time complexity: O(N), Space complexity: O(1) — [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1.py`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/solutions/6178456/)_

```python
from collections import deque

class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1:
    def maxOperations(self, nums):
        nums_queue = deque(nums)

        ret_val = 0

        prev_score = None
        while (len(nums_queue) >= 2):
            num_1 = nums_queue.popleft()
            num_2 = nums_queue.popleft()
            score = num_1 + num_2
            if (prev_score is not None and score != prev_score):
                break

            ret_val += 1
            prev_score = score

        return ret_val
```

### 🐍 Python 2: Simple Simulation — [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2.py`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time: $$O(n)$$
- Space: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/solutions/7578632/)_

```python
class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2:
    def maxOperations(self, nums: List[int]) -> int:
        res, score = 1, nums[0] + nums[1]
        for i in range(2, len(nums) - 1, 2):
            if nums[i] + nums[i + 1] != score:
                break
            res += 1
        return res
```
