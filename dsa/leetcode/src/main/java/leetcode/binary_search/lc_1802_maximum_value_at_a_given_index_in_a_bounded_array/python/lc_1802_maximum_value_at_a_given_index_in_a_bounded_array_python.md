[← Back to Binary Search](../../README.md)

# 🧩 #1802 — Maximum Value at a Given Index in a Bounded Array (Python)

## 📖 Problem Statement

You are given three positive integers: `n`, `index`, and `maxSum`. You want to construct an array `nums` (**0-indexed**)**** that satisfies the following conditions:

  * `nums.length == n`
  * `nums[i]` is a **positive** integer where `0 <= i < n`.
  * `abs(nums[i] - nums[i+1]) <= 1` where `0 <= i < n-1`.
  * The sum of all the elements of `nums` does not exceed `maxSum`.
  * `nums[index]` is **maximized**.



Return `nums[index]`_of the constructed array_.

Note that `abs(x)` equals `x` if `x >= 0`, and `-x` otherwise.

**Example 1:**
    
    
    **Input:** n = 4, index = 2,  maxSum = 6
    **Output:** 2
    **Explanation:** nums = [1,2,_**2**_ ,1] is one array that satisfies all the conditions.
    There are no arrays that satisfy all the conditions and have nums[2] == 3, so 2 is the maximum nums[2].
    

**Example 2:**
    
    
    **Input:** n = 6, index = 1,  maxSum = 10
    **Output:** 3
    

**Constraints:**

  * `1 <= n <= maxSum <= 10^9`
  * `0 <= index < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1802_maximum_value_at_a_given_index_in_a_bounded_array/Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1_test.py) · [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1802_maximum_value_at_a_given_index_in_a_bounded_array/Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1.py`](./Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1.py)

```python
class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1:
    def getSum(self, index: int, value: int, n: int) -> int:
        count = 0

        # On index's left:
        # If value > index, there are index + 1 numbers in the arithmetic sequence:
        # [value - index, ..., value - 1, value].
        # Otherwise, there are value numbers in the arithmetic sequence:
        # [1, 2, ..., value - 1, value], plus a sequence of length (index - value + 1) of 1s. 
        if value > index:
            count += (value + value - index) * (index + 1) // 2
        else:
            count += (value + 1) * value // 2 + index - value + 1

        # On index's right:
        # If value >= n - index, there are n - index numbers in the arithmetic sequence:
        # [value, value - 1, ..., value - n + 1 + index].
        # Otherwise, there are value numbers in the arithmetic sequence:
        # [value, value - 1, ..., 1], plus a sequence of length (n - index - value) of 1s. 
        if value >= n - index:
            count += (value + value - n + 1 + index) * (n - index) // 2
        else:
            count += (value + 1) * value // 2 + n - index - value

        return count - value

    def maxValue(self, n: int, index: int, maxSum: int) -> int:
        left, right = 1, maxSum
        while left < right:
            mid = (left + right + 1) // 2
            if self.getSum(index, mid, n) <= maxSum:
                left = mid
            else:
                right = mid - 1

        return left
```

### 🐍 Python 2: [Beats 100% 🔥] | Using Basic Maths | Java, Python, C++, JavaScript — [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2.py`](./Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

We're building an array of length `n` with constraints:
- All values ≥ 1
- The sum ≤ `maxSum`
- Maximize the value at `index`
This forms a **pyramid shape** centered at `index`. We use **binary search** on the max value at `index`, and simulate the total sum using arithmetic progression formulas on the left and right sides.

---

**🛠️ Approach**

- Binary search for max value at `index` from 0 to `maxSum`
- For each guess `mid`, simulate total sum:
  - Left side decreases down to 1 or until boundary.
  - Right side does the same.
- Use formula for sum of arithmetic sequence.
- If total sum ≤ `maxSum`, it’s a valid candidate.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(\log(\text{maxSum}))$$
- **Space Complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-at-a-given-index-in-a-bounded-array/solutions/6840451/)_

```python
class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2:
    def maxValue(self, n: int, index: int, maxSum: int) -> int:
        def isValid(mid):
            left = 0
            if mid > index:
                left = (mid - index + mid - 1) * index // 2
            else:
                ones = index - (mid - 1)
                left = mid * (mid - 1) // 2 + ones

            rightCount = n - index - 1
            if mid > rightCount:
                right = (mid - 1 + mid - rightCount) * rightCount // 2
            else:
                ones = rightCount - (mid - 1)
                right = mid * (mid - 1) // 2 + ones

            return left + mid + right <= maxSum

        l, r, result = 0, maxSum, 1
        while l <= r:
            mid = (l + r) // 2
            if isValid(mid):
                result = mid
                l = mid + 1
            else:
                r = mid - 1
        return result
```
