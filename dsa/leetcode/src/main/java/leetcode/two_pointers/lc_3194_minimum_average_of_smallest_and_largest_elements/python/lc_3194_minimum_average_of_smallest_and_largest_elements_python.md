[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3194 — Minimum Average of Smallest and Largest Elements (Python)

## 📖 Problem Statement

You have an array of floating point numbers `averages` which is initially empty. You are given an array `nums` of `n` integers where `n` is even.

You repeat the following procedure `n / 2` times:

  * Remove the **smallest** element, `minElement`, and the **largest** element `maxElement`, from `nums`.
  * Add `(minElement + maxElement) / 2` to `averages`.



Return the **minimum** element in `averages`.

**Example 1:**

**Input:** nums = [7,8,3,4,15,13,4,1]

**Output:** 5.5

**Explanation:**

step | nums | averages  
---|---|---  
0 | [7,8,3,4,15,13,4,1] | []  
1 | [7,8,3,4,13,4] | [8]  
2 | [7,8,4,4] | [8,8]  
3 | [7,4] | [8,8,6]  
4 | [] | [8,8,6,5.5]  
The smallest element of averages, 5.5, is returned.

**Example 2:**

**Input:** nums = [1,9,8,3,10,5]

**Output:** 5.5

**Explanation:**

step | nums | averages  
---|---|---  
0 | [1,9,8,3,10,5] | []  
1 | [9,8,3,5] | [5.5]  
2 | [8,5] | [5.5,6]  
3 | [] | [5.5,6,6.5]  
  
**Example 3:**

**Input:** nums = [1,2,3,7,8,9]

**Output:** 5.0

**Explanation:**

step | nums | averages  
---|---|---  
0 | [1,2,3,7,8,9] | []  
1 | [2,3,7,8] | [5]  
2 | [3,7] | [5,5]  
3 | [] | [5,5,5]  
  
**Constraints:**

  * `2 <= n == nums.length <= 50`
  * `n` is even.
  * `1 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3194_minimum_average_of_smallest_and_largest_elements/Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1_test.py) · [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3194_minimum_average_of_smallest_and_largest_elements/Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1.py`](./Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to repeatedly remove the minimum and maximum elements from an array, calculate their average, and find the minimum of all these averages. By sorting the array first, we can efficiently pair the smallest with the largest elements using two pointers, avoiding repeated minimum/maximum searches.

**Approach**

We'll use a sorted two-pointer pairing strategy:
1. **Sorting**: Sort the array to arrange elements from smallest to largest
2. **Two-pointer initialization**: Left pointer at start, right pointer at end
3. **Pairing iteration**: Pair elements from opposite ends for n/2 iterations
4. **Average calculation**: Compute average of paired elements (nums[i] + nums[j]) / 2.0
5. **Minimum tracking**: Keep track of the smallest average encountered
6. **Pointer convergence**: Move pointers inward after each pairing

This approach efficiently pairs extremes by leveraging the sorted order.

**Complexity**

- Time complexity: $$O(n \log n)$$
  Where n is the array length, dominated by the sorting operation. Pairing is O(n).

- Space complexity: $$O(1)$$
  We use only constant extra space for pointers and minimum tracker (sorting is typically in-place).

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/solutions/7505902/)_

```python
class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1(object):
    def minimumAverage(self, nums):
        min_avg = float('inf')
        nums.sort()
        j = len(nums)-1
        for i in range(len(nums)/2):
            avg = (nums[i] + nums[j])/2.0
            min_avg = min(avg, min_avg)
            j -= 1

        return min_avg
```

### 🐍 Python 2: ✔️✔️✔️easiest solution - brute force⚡⚡⚡PYTHON⚡⚡⚡ — [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2.py`](./Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2.py)

```python
class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2:
    def minimumAverage(self, nums: List[int]) -> float:
        fin = []
        while len(nums) > 0:
            mini = min(nums)
            maxx = max(nums)
            fin.append((mini + maxx) / 2)
            nums.remove(mini)
            nums.remove(maxx)
        return min(fin)
```
