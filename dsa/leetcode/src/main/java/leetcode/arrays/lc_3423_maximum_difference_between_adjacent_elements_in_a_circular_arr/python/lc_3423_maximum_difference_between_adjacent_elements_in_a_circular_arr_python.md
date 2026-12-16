[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3423 — Maximum Difference Between Adjacent Elements in a Circular Array (Python)

## 📖 Problem Statement

Given a **circular** array `nums`, find the **maximum** absolute difference between adjacent elements.

**Note** : In a circular array, the first and last elements are adjacent.

**Example 1:**

**Input:** nums = [1,2,4]

**Output:** 3

**Explanation:**

Because `nums` is circular, `nums[0]` and `nums[2]` are adjacent. They have the maximum absolute difference of `|4 - 1| = 3`.

**Example 2:**

**Input:** nums = [-5,-10,-5]

**Output:** 5

**Explanation:**

The adjacent elements `nums[0]` and `nums[1]` have the maximum absolute difference of `|-5 - (-10)| = 5`.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1_test.py) · [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2_test.py) · [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr/Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1.py`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1.py)

```python
class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1:
    def maxAdjacentDistance(self, nums: List[int]) -> int:
        n = len(nums)
        res = abs(nums[0] - nums[n - 1])
        for i in range(n - 1):
            res = max(res, abs(nums[i] - nums[i + 1]))
        return res
```

### 🐍 Python 2: Easy array vs 1 liner|C++ Py3 beats 100% — [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2.py`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very easy.
Both C++ & Python can be in line.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize `ans=|nums[0]-nums[n-1]|`
2. use a loop to update `ans=max(ans, |nums[i]-nums[i-1]|)` for i in `[1,n)`;
3. `ans` is the answer
4. Python code uses loop with pairwise  which is 1 liner
5. C++ uses accumulate with lambda can be written in "1-liner".
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms**

**Python 1-liner|0ms**

**C++ 1-liner|0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/solutions/6834179/)_

```python
class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach2:
    def maxAdjacentDistance(self, nums: List[int]) -> int:
        return max(abs(nums[0]-nums[-1]), max(abs(x-y) for x, y in pairwise(nums)))
```

### 🐍 Python 3: CPP / JAVA / PYTHON ||🫅Array ||👍100% beats ||😊easy to understand — [`Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3.py`](./Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3.py)

#### 📝 Explanation

**Intuition**

The goal is to find the maximum absolute difference between any two adjacent elements in the array. A straightforward way is to compare every adjacent pair and compute their absolute differences. We also consider the absolute difference between the first and last element, assuming a circular connection.

---
**Approach**

- Traverse the array from index `0` to `n-2` and compute the absolute difference between each `nums[i]` and `nums[i+1]`.
- Additionally, compare the first and last elements, i.e., `abs(nums[0] - nums[n-1])`.
- Keep updating a `maxa` variable that holds the maximum value encountered during the traversal.
- Finally, return `maxa` as the result.

---
**Complexity**

- **Time complexity:** $$O(n)$$ — where `n` is the size of the array. We scan through the array once.
- **Space complexity:** $$O(1)$$ — only a constant amount of extra space is used.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/solutions/6834237/)_

```python
class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3:
    def maxAdjacentDistance(self, nums):
        n = len(nums)
        maxa = abs(nums[0] - nums[-1])
        for i in range(n - 1):
            maxa = max(maxa, abs(nums[i] - nums[i + 1]))
        return maxa
```
