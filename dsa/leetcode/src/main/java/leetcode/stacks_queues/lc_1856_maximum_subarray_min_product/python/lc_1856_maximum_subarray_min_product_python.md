[← Back to Stacks & Queues](../../README.md)

# 🧩 #1856 — Maximum Subarray Min-Product (Python)

## 📖 Problem Statement

The **min-product** of an array is equal to the **minimum value** in the array **multiplied by** the array's **sum**.

  * For example, the array `[3,2,5]` (minimum value is `2`) has a min-product of `2 * (3+2+5) = 2 * 10 = 20`.



Given an array of integers `nums`, return _the**maximum min-product** of any **non-empty subarray** of _`nums`. Since the answer may be large, return it **modulo** `10^9 + 7`.

Note that the min-product should be maximized **before** performing the modulo operation. Testcases are generated such that the maximum min-product **without** modulo will fit in a **64-bit signed integer**.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,_2,3,2_]
    **Output:** 14
    **Explanation:** The maximum min-product is achieved with the subarray [2,3,2] (minimum value is 2).
    2 * (2+3+2) = 2 * 7 = 14.
    

**Example 2:**
    
    
    **Input:** nums = [2,_3,3_ ,1,2]
    **Output:** 18
    **Explanation:** The maximum min-product is achieved with the subarray [3,3] (minimum value is 3).
    3 * (3+3) = 3 * 6 = 18.
    

**Example 3:**
    
    
    **Input:** nums = [3,1,_5,6,4_ ,2]
    **Output:** 60
    **Explanation:** The maximum min-product is achieved with the subarray [5,6,4] (minimum value is 4).
    4 * (5+6+4) = 4 * 15 = 60.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1856_MaximumSubarrayMinProduct_test.py`](../../../../../../test/python/stacks_queues/lc_1856_maximum_subarray_min_product/Solution1856_MaximumSubarrayMinProduct_test.py)

### 🐍 Python 1: 🚀 Maximum Subarray Min-Product: Spectral Window Optimization — [`Solution1856_MaximumSubarrayMinProduct.py`](./Solution1856_MaximumSubarrayMinProduct.py)

#### 📝 Explanation

**The Core Insight: Signal Resonance**

In this problem, we are looking for the "resonance" between two properties of a subarray:
1. **The Attenuation (Minimum Value):** The lowest value in the window that scales the entire result.
2. **The Integral (Sum):** The total "energy" of the subarray.

A brute-force search across all possible windows is $O(N^2)$. To optimize this to $O(N)$, we shift our perspective: instead of searching for the best window, we take each element `nums[i]` and find its **Maximum Spectral Window**—the largest possible range where `nums[i]` remains the minimum value.

**The Algorithm: Monotonic Transform**

We use a **Monotonic Stack** to identify the boundaries for every element. This transform tells us how far a specific "frequency" (value) can propagate to the left and right before it is superseded by a smaller value.
1. **Integral Domain (Prefix Sums)**: We pre-calculate prefix sums to compute the total energy of any window in $O(1)$ time.
2.** Monotonic Stack**: We find the nearest smaller element on both sides of every index. This defines the "Life Span" of each element as a minimum.
3. **Resonance Calculation**: For each element, we multiply its value by the sum of its maximum possible window.

**What makes this solution special**

- **Time Complexity**: $O(N)$. Each element is pushed and popped from the stack exactly once. The prefix sum and final resonance calculation are linear passes.
- **Space Complexity**: $O(N)$ to store the boundaries and prefix sums.
- **Data Layout**: This approach mimics Fourier-style logic by transforming a spatial search into a boundary-driven calculation. It avoids redundant work by focusing on the "structural limits" of each number in the array.

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-min-product/solutions/7819874/)_

```python
class Solution1856_MaximumSubarrayMinProduct:
    def maxSumMinProduct(self, nums: List[int]) -> int:
        n = len(nums)
        # 1. Transform the signal into Prefix Sums (Integral Domain)
        # This allows O(1) energy calculation for any window
        prefix_sums = [0] * (n + 1)
        for i in range(n):
            prefix_sums[i+1] = prefix_sums[i] + nums[i]

        # 2. Monotonic Transform: Find the 'Spectral Window' for each element
        # We find the nearest smaller element to the left and right
        left_bound = [-1] * n
        right_bound = [n] * n
        stack = []

        # Finding 'Right Boundaries' (where the minimum would drop)
        for i in range(n):
            while stack and nums[stack[-1]] > nums[i]:
                right_bound[stack.pop()] = i
            stack.append(i)

        stack = []
        # Finding 'Left Boundaries'
        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] > nums[i]:
                left_bound[stack.pop()] = i
            stack.append(i)

        # 3. Calculate Resonance: Multiply each 'Signal Peak' by its window area
        max_prod = 0
        for i in range(n):
            l, r = left_bound[i], right_bound[i]
            # Window sum = Area from (l+1) to (r-1)
            total_sum = prefix_sums[r] - prefix_sums[l+1]
            max_prod = max(max_prod, nums[i] * total_sum)

        return max_prod % (10**9 + 7)
```
