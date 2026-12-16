[← Back to Stacks & Queues](../../README.md)

# 🧩 #3542 — Minimum Operations to Convert All Elements to Zero (Python)

## 📖 Problem Statement

You are given an array `nums` of size `n`, consisting of **non-negative** integers. Your task is to apply some (possibly zero) operations on the array so that **all** elements become 0.

In one operation, you can select a subarray `[i, j]` (where `0 <= i <= j < n`) and set all occurrences of the **minimum** **non-negative** integer in that subarray to 0.

Return the **minimum** number of operations required to make all elements in the array 0.

**Example 1:**

**Input:** nums = [0,2]

**Output:** 1

**Explanation:**

  * Select the subarray `[1,1]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0]`.
  * Thus, the minimum number of operations required is 1.



**Example 2:**

**Input:** nums = [3,1,2,1]

**Output:** 3

**Explanation:**

  * Select subarray `[1,3]` (which is `[1,2,1]`), where the minimum non-negative integer is 1. Setting all occurrences of 1 to 0 results in `[3,0,2,0]`.
  * Select subarray `[2,2]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[3,0,0,0]`.
  * Select subarray `[0,0]` (which is `[3]`), where the minimum non-negative integer is 3. Setting all occurrences of 3 to 0 results in `[0,0,0,0]`.
  * Thus, the minimum number of operations required is 3.



**Example 3:**

**Input:** nums = [1,2,1,2,1,2]

**Output:** 4

**Explanation:**

  * Select subarray `[0,5]` (which is `[1,2,1,2,1,2]`), where the minimum non-negative integer is 1. Setting all occurrences of 1 to 0 results in `[0,2,0,2,0,2]`.
  * Select subarray `[1,1]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0,0,2,0,2]`.
  * Select subarray `[3,3]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0,0,0,0,2]`.
  * Select subarray `[5,5]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0,0,0,0,0]`.
  * Thus, the minimum number of operations required is 4.



**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1_test.py) · [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2_test.py) · [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1.py`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1.py)

```python
class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1:
    def minOperations(self, nums: List[int]) -> int:
        s = []
        res = 0
        for a in nums:
            while s and s[-1] > a:
                s.pop()
            if a == 0:
                continue
            if not s or s[-1] < a:
                res += 1
                s.append(a)
        return res
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2.py`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2.py)

#### 📝 Explanation

**Intuition**

The idea is to determine how many operations are needed to make the array *non-decreasing* by removing elements that violate the order.
We use a **monotonic stack** to track the increasing sequence. Whenever a number is smaller than the top of the stack, it means that number breaks the sorted order, so we pop from the stack and count an operation.

---

**Approach**

1. Initialize an empty stack (using an array for efficiency) and set `ans = 0`.
2. Traverse each element `nums[i]`:

   * While the top of the stack is greater than `nums[i]`, pop it and increment the operation counter (`ans++`).
   * If the current element is not equal to the new top, push it onto the stack.
3. After processing all elements, the remaining stack elements also contribute to the total count since they represent non-redundant values in increasing order.
4. Return `ans + top`, where `top` represents remaining elements in the stack.

---

**Complexity**

* **Time complexity:** ( O(n) ) — each element is pushed and popped at most once.
* **Space complexity:** ( O(n) ) — for the stack.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/solutions/7338706/)_

```python
class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2:
    def minOperations(self, nums):
        stack = [0] * (len(nums) + 1)
        top = 0
        ans = 0
        for num in nums:
            while stack[top] > num:
                top -= 1
                ans += 1
            if stack[top] != num:
                top += 1
                stack[top] = num
        return ans + top
```

### 🐍 Python 3: ⚡️Solution of the Day || 🎯99.87% Beats || ✅Monotonic Stack ||💤All in One Solution || — [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.py`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.py)

#### 📝 Explanation

**Approach : monotonic stack**

The approach used in this code is based on a **monotonic stack** to efficiently track the elements and calculate the number of operations needed to transform the input array into a non-decreasing order. Here's a step-by-step explanation:

1. Initialize a stack and a variable `top` to track the stack's top index.
2. Iterate over each element `nums[i]` in the array.
3. If the stack’s top element is greater than the current element, pop the stack and increment the operation count (`ans`).
4. After popping elements, check if the current element is not already at the stack’s top (i.e., duplicates are avoided).
5. Push the current element onto the stack.
6. After processing all elements, the number of operations required is the total pops plus the stack’s size.

In essence, the stack helps maintain the order, and the operations account for "removals" of elements to make the array sorted.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/solutions/7338344/)_

```python
class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3(object):
    def minOperations(self, nums):
        s = [0]
        res = 0
        for a in nums:
            while s and s[-1] > a:
                s.pop()
            if not s or s[-1] < a:
                res += 1
                s.append(a)
        return res
```
