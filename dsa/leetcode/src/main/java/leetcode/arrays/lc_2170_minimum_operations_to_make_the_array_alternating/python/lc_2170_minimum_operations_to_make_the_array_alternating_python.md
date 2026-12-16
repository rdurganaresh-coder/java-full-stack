[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2170 — Minimum Operations to Make the Array Alternating (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of `n` positive integers.

The array `nums` is called **alternating** if:

  * `nums[i - 2] == nums[i]`, where `2 <= i <= n - 1`.
  * `nums[i - 1] != nums[i]`, where `1 <= i <= n - 1`.



In one **operation** , you can choose an index `i` and **change** `nums[i]` into **any** positive integer.

Return _the**minimum number of operations** required to make the array alternating_.

**Example 1:**
    
    
    **Input:** nums = [3,1,3,2,4,3]
    **Output:** 3
    **Explanation:**
    One way to make the array alternating is by converting it to [3,1,3,_**1**_ ,_**3**_ ,_**1**_].
    The number of operations required in this case is 3.
    It can be proven that it is not possible to make the array alternating in less than 3 operations. 
    

**Example 2:**
    
    
    **Input:** nums = [1,2,2,2,2]
    **Output:** 2
    **Explanation:**
    One way to make the array alternating is by converting it to [1,2,_**1**_ ,2,_**1**_].
    The number of operations required in this case is 2.
    Note that the array cannot be converted to [_**2**_ ,2,2,2,2] because in this case nums[0] == nums[1] which violates the conditions of an alternating array.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach1_test.py`](../../../../../../test/python/arrays/lc_2170_minimum_operations_to_make_the_array_alternating/Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach1_test.py) · [`Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2_test.py`](../../../../../../test/python/arrays/lc_2170_minimum_operations_to_make_the_array_alternating/Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2_test.py)

### 🐍 Python 1: 2170. Minimum Operations to Make the Array Alternating — [`Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach1.py`](./Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-alternating/solutions/6296768/)_

```python
from collections import Counter

class Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach1:
    def minimumOperations(self, nums: list[int]) -> int:
        n = len(nums)
        if n <= 1:
            return 0

        odd_count = Counter(nums[i] for i in range(1, n, 2))
        even_count = Counter(nums[i] for i in range(0, n, 2))

        odd_most_common = odd_count.most_common(2)
        even_most_common = even_count.most_common(2)

        odd_first = odd_most_common[0] if odd_most_common else (0, 0)
        odd_second = odd_most_common[1] if len(odd_most_common) > 1 else (0, 0)

        even_first = even_most_common[0] if even_most_common else (0, 0)
        even_second = even_most_common[1] if len(even_most_common) > 1 else (0, 0)

        if odd_first[0] == even_first[0]:
            return min(n - odd_first[1] - even_second[1], n - even_first[1] - odd_second[1])
        else:
            return n - odd_first[1] - even_first[1]
```

### 🐍 Python 2: Python — [`Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2.py`](./Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-alternating/solutions/8543884/)_

```python
class Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2:
    def minimumOperations(self, nums: list[int]) -> int:
        # count the even- and odd-indexed nums
        evens = Counter(islice(nums, 0, None, 2))
        odds = Counter(islice(nums, 1, None, 2))

        # dummy values so most_common(2) pads with zero counts
        evens[-1] = evens[-2] = odds[-1] = odds[-2] = 0

        # track the num and count of first and second most common evens and odds
        (e1_n, e1_c), (_, e2_c) = evens.most_common(2)
        (o1_n, o1_c), (_, o2_c) = odds.most_common(2)

        if e1_n != o1_n:
            return len(nums) - (e1_c + o1_c)

        return len(nums) - max(e2_c + o1_c, e1_c + o2_c)
```
