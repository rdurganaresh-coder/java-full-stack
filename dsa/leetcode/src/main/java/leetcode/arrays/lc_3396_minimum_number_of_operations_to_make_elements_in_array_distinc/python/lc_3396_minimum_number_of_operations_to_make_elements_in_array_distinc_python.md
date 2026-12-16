[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3396 — Minimum Number of Operations to Make Elements in Array Distinct (Python)

## 📖 Problem Statement

You are given an integer array `nums`. You need to ensure that the elements in the array are **distinct**. To achieve this, you can perform the following operation any number of times:

  * Remove 3 elements from the beginning of the array. If the array has fewer than 3 elements, remove all remaining elements.



**Note** that an empty array is considered to have distinct elements. Return the **minimum** number of operations needed to make the elements in the array distinct.

**Example 1:**

**Input:** nums = [1,2,3,4,2,3,3,5,7]

**Output:** 2

**Explanation:**

  * In the first operation, the first 3 elements are removed, resulting in the array `[4, 2, 3, 3, 5, 7]`.
  * In the second operation, the next 3 elements are removed, resulting in the array `[3, 5, 7]`, which has distinct elements.



Therefore, the answer is 2.

**Example 2:**

**Input:** nums = [4,5,6,4,4]

**Output:** 2

**Explanation:**

  * In the first operation, the first 3 elements are removed, resulting in the array `[4, 4]`.
  * In the second operation, all remaining elements are removed, resulting in an empty array.



Therefore, the answer is 2.

**Example 3:**

**Input:** nums = [6,7,8,9]

**Output:** 0

**Explanation:**

The array already contains distinct elements. Therefore, the answer is 0.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1_test.py`](../../../../../../test/python/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1_test.py) · [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2_test.py`](../../../../../../test/python/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2_test.py) · [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3_test.py`](../../../../../../test/python/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1.py`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1.py)

```python
class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1:
    def minimumOperations(self, nums: List[int]) -> int:
        def check_unique(start):
            seen = set()
            for num in nums[start:]:
                if num in seen:
                    return False
                seen.add(num)
            return True

        ans = 0
        for i in range(0, len(nums), 3):
            if check_unique(i):
                return ans
            ans += 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2.py`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2.py)

```python
class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2:
    def minimumOperations(self, nums: List[int]) -> int:
        seen = [False] * 128
        for i in range(len(nums) - 1, -1, -1):
            if seen[nums[i]]:
                return i // 3 + 1
            seen[nums[i]] = True
        return 0
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3.py`](./Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3.py)

#### 📝 Explanation

---

---

**Intuition**

The first thought is that we want all elements to appear exactly once, i.e., become **distinct**. Since each operation allows removing exactly 3 elements, we can iteratively remove elements in batches of 3, and each operation should ideally eliminate **duplicates**. The key challenge is tracking the **frequency** of each number and identifying when all numbers become distinct.

**Approach**

1. Count the frequency of all elements using a hash map.
2. If all elements are already distinct (no frequency > 1), return `0`.
3. While the list is not empty:
   - If fewer than 3 elements are left and the array is still not distinct, return `k + 1`, since at least one more operation is needed.
   - Remove the first 3 elements from the list, decrement their frequency, and update the map.
   - Increase the operation counter.
   - Check again if all remaining elements are distinct.
4. Return the number of operations `k` once all elements become distinct.

> ⚠️ This is a greedy and heuristic-based approach; its correctness depends on the problem constraints (e.g., always being able to pick 3 elements in such a way that helps reach the goal).

**Complexity**

- **Time complexity:** $$O(n)$$
  One pass to count frequency and iteratively process the array.

- **Space complexity:** $$O(n)$$
  To store frequencies in a hash map.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/solutions/6627827/)_

```python
class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3:
    def minimumOperations(self, nums: List[int]) -> int:
        from collections import Counter
        freq = Counter(nums)

        def is_distinct():
            return all(v <= 1 for v in freq.values())

        if is_distinct():
            return 0

        k = 0
        while nums:
            if len(nums) < 3:
                return k + 1

            for i in range(3):
                freq[nums[i]] -= 1
                if freq[nums[i]] == 0:
                    del freq[nums[i]]
            nums = nums[3:]
            k += 1
            if is_distinct():
                return k

        return k
```
