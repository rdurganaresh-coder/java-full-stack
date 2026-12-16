[← Back to Dynamic Programming](../../README.md)

# 🧩 #907 — Sum of Subarray Minimums (Python)

## 📖 Problem Statement

Given an array of integers arr, find the sum of `min(b)`, where `b` ranges over every (contiguous) subarray of `arr`. Since the answer may be large, return the answer **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [3,1,2,4]
    **Output:** 17
    **Explanation:** 
    Subarrays are [3], [1], [2], [4], [3,1], [1,2], [2,4], [3,1,2], [1,2,4], [3,1,2,4]. 
    Minimums are 3, 1, 2, 4, 1, 1, 2, 1, 1, 1.
    Sum is 17.
    

**Example 2:**
    
    
    **Input:** arr = [11,81,94,43,3]
    **Output:** 444
    

**Constraints:**

  * `1 <= arr.length <= 3 * 10^4`
  * `1 <= arr[i] <= 3 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0907_SumOfSubarrayMinimums_test.py`](../../../../../../test/python/dp/lc_0907_sum_of_subarray_minimums/Solution0907_SumOfSubarrayMinimums_test.py)

### 🐍 Python 1: 【Video】Stack Solution — [`Solution0907_SumOfSubarrayMinimums.py`](./Solution0907_SumOfSubarrayMinimums.py)

#### 📝 Explanation

**Problem Statement**

Given an array `arr` of integers, you are tasked with finding the sum of the minimum values of all subarrays of `arr`. Since the result can be large, return it modulo `10^9 + 7`.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Code Overview**

Now, let’s delve into the core logic.

---

**Step-by-Step Explanation**

**1. Monotonic Stack**

A monotonic stack is used to keep track of indices where the current value is smaller than the top of the stack. This helps efficiently find the closest smaller element to the left of a given index.

**2. Dynamic Programming Array `res`**

The array `res` stores the sum of minimums for subarrays ending at each index `i`. Using this, we avoid recalculating sums for overlapping subarrays.

**3. Key Observations**

- **Subarray Contributions**: For each element `arr[i]`, it acts as the minimum for all subarrays that start after the last smaller element and end at `i`.
- **Formula**: If `j` is the index of the last smaller element before `i`, then

  \[ res[i] = res[j] + (i - j) \times arr[i] \]

**4. Modular Arithmetic**

The sum of the array is taken modulo \(10^9 + 7\) to avoid overflow and adhere to constraints.

---

**Visualization**

**Example Input**

Input: `arr = [3, 1, 2, 4]`

**Step-by-Step Walkthrough**

1. **Initialization**: `stack = []`, `res = [0, 0, 0, 0]`

2. **Processing each element**:

   **Iteration 1 (`i = 0`)**:
   - `arr[i] = 3`
   - Stack is empty; `j = -1`
   - `res[0] = res[-1] + (0 - (-1)) \times 3 = 3`
   - Update: `stack = [0]`, `res = [3, 0, 0, 0]`

   **Iteration 2 (`i = 1`)**:
   - `arr[i] = 1`
   - Pop from stack: `arr[0] > arr[1]`
   - Stack is empty; `j = -1`
   - `res[1] = res[-1] + (1 - (-1)) \times 1 = 2`
   - Update: `stack = [1]`, `res = [3, 2, 0, 0]`

   **Iteration 3 (`i = 2`)**:
   - `arr[i] = 2`
   - Stack top: `arr[1] < arr[2]`; no pop
   - `j = 1`
   - `res[2] = res[1] + (2 - 1) \times 2 = 4`
   - Update: `stack = [1, 2]`, `res = [3, 2, 4, 0]`

   **Iteration 4 (`i = 3`)**:
   - `arr[i] = 4`
   - Stack top: `arr[2] < arr[3]`; no pop
   - `j = 2`
   - `res[3] = res[2] + (3 - 2) \times 4 = 8`
   - Update: `stack = [1, 2, 3]`, `res = [3, 2, 4, 8]`

3. **Final Result**:
   - Sum of `res = 3 + 2 + 4 + 8 = 17`
   - Return: `17 % (10^9 + 7) = 17`

---

**Visual Diagram**

| Index `i` | `arr[i]` | Last Smaller Index `j` | Contribution `(i - j) \times arr[i]` | Cumulative `res` |
|-----------|----------|-------------------------|---------------------------------------|------------------|
| 0         | 3        | -1                      | 3                                     | 3                |
| 1         | 1        | -1                      | 2                                     | 2                |
| 2         | 2        | 1                       | 2                                     | 4                |
| 3         | 4        | 2                       | 4                                     | 8                |

---

**Complexity Analysis**

1. **Time Complexity**:
   - Each element is pushed and popped from the stack at most once. Hence, \(O(n)\).

2. **Space Complexity**:
   - The stack stores indices, requiring \(O(n)\) space.

---

**Key Takeaways**

- The combination of a monotonic stack and dynamic programming simplifies what would otherwise be a computationally expensive problem.
- Visualizing contributions of each element to subarrays helps in understanding the formula intuitively.

This technique is not only efficient but also generalizes to similar problems involving subarray calculations.

⭐️ Other Tree Problem
**560 - Subarray Sum Equal to K**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subarray-minimums/solutions/6170446/)_

```python
class Solution0907_SumOfSubarrayMinimums:
    def sumSubarrayMins(self, arr: List[int]) -> int:
        stack = [] # keep index for the latest smaller values
        res = [0] * len(arr)

        for i in range(len(arr)):
            while stack and arr[stack[-1]] > arr[i]:
                stack.pop()

            j = stack[-1] if stack else -1
            res[i] = res[j] + (i - j) * arr[i]

            stack.append(i)

        return sum(res) % (10**9+7)
```
