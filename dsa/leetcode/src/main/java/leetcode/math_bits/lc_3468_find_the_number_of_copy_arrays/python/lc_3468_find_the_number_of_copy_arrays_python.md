[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3468 — Find the Number of Copy Arrays (Python)

## 📖 Problem Statement

You are given an array `original` of length `n` and a 2D array `bounds` of length `n x 2`, where `bounds[i] = [u_i, v_i]`.

You need to find the number of **possible** arrays `copy` of length `n` such that:

  1. `(copy[i] - copy[i - 1]) == (original[i] - original[i - 1])` for `1 <= i <= n - 1`.
  2. `u_i <= copy[i] <= v_i` for `0 <= i <= n - 1`.



Return the number of such arrays.

**Example 1:**

**Input:** original = [1,2,3,4], bounds = [[1,2],[2,3],[3,4],[4,5]]

**Output:** 2

**Explanation:**

The possible arrays are:

  * `[1, 2, 3, 4]`
  * `[2, 3, 4, 5]`



**Example 2:**

**Input:** original = [1,2,3,4], bounds = [[1,10],[2,9],[3,8],[4,7]]

**Output:** 4

**Explanation:**

The possible arrays are:

  * `[1, 2, 3, 4]`
  * `[2, 3, 4, 5]`
  * `[3, 4, 5, 6]`
  * `[4, 5, 6, 7]`



**Example 3:**

**Input:** original = [1,2,1,2], bounds = [[1,1],[2,3],[3,3],[2,3]]

**Output:** 0

**Explanation:**

No array is possible.

**Constraints:**

  * `2 <= n == original.length <= 10^5`
  * `1 <= original[i] <= 10^9`
  * `bounds.length == n`
  * `bounds[i].length == 2`
  * `1 <= bounds[i][0] <= bounds[i][1] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3468_FindTheNumberOfCopyArrays_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3468_find_the_number_of_copy_arrays/Solution3468_FindTheNumberOfCopyArrays_Approach1_test.py) · [`Solution3468_FindTheNumberOfCopyArrays_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3468_find_the_number_of_copy_arrays/Solution3468_FindTheNumberOfCopyArrays_Approach2_test.py) · [`Solution3468_FindTheNumberOfCopyArrays_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3468_find_the_number_of_copy_arrays/Solution3468_FindTheNumberOfCopyArrays_Approach3_test.py)

### 🐍 Python 1: Python3 || 8 lines,  iteration || T/S: 99% / 99% — [`Solution3468_FindTheNumberOfCopyArrays_Approach1.py`](./Solution3468_FindTheNumberOfCopyArrays_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-the-number-of-copy-arrays/submissions/1559574061/](https://leetcode.com/problems/find-the-number-of-copy-arrays/submissions/1559574061/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-copy-arrays/solutions/6483017/)_

```python
class Solution3468_FindTheNumberOfCopyArrays_Approach1:
    def countArrays(self, original: List[int], 
                          bounds: List[List[int]]) -> int:

        left, rght = bounds[0]
        shifts = [orig - original[0] for orig in original]

        for (leftBound, rghtBound), shift in zip(bounds, shifts):

            leftBound-= shift
            rghtBound-= shift

            left, rght = max(left, leftBound), min(rght, rghtBound)

            if left > rght: return 0 

        return rght+1 - left
```

### 🐍 Python 2: [Python, Java, C++] Elegant & Short | O(n) | Greedy — [`Solution3468_FindTheNumberOfCopyArrays_Approach2.py`](./Solution3468_FindTheNumberOfCopyArrays_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-copy-arrays/solutions/6482076/)_

```python
class Solution3468_FindTheNumberOfCopyArrays_Approach2:
    def countArrays(self, original: list[int], bounds: list[list[int]]) -> int:
        left, right = bounds[0]

        for i in range(1, len(original)):
            diff = original[i] - original[i - 1]

            left = max(left + diff, bounds[i][0])
            right = min(right + diff, bounds[i][1])

            if left > right:
                return 0

        return right - left + 1
```

### 🐍 Python 3: ✅EASY 100% BEATS🔥||💡EXPLAIN FOR BEGINNERS || 🌟JAVA | 🌟C++ | 🌟C | 🌟Python | 🌟Python3 — [`Solution3468_FindTheNumberOfCopyArrays_Approach3.py`](./Solution3468_FindTheNumberOfCopyArrays_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-copy-arrays/solutions/6482293/)_

```python
class Solution3468_FindTheNumberOfCopyArrays_Approach3:
    def countArrays(self, org, bnds):
        n = len(org)

        # Initialize left and right bounds with first element's bounds
        left, right = bnds[0][0], bnds[0][1]

        # Iterate over the array to adjust bounds
        for i in range(1, n):
            diff = org[i] - org[0]  # Compute difference with original[0]

            # Update left and right bounds based on constraints
            left = max(left, bnds[i][0] - diff)
            right = min(right, bnds[i][1] - diff)

        # Return count of valid arrays
        return max(0, right - left + 1)
```
