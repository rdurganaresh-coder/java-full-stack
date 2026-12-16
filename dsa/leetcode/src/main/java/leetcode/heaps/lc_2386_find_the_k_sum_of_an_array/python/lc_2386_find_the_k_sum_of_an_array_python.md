[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2386 — Find the K-Sum of an Array (Python)

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`. You can choose any **subsequence** of the array and sum all of its elements together.

We define the **K-Sum** of the array as the `k^th` **largest** subsequence sum that can be obtained (**not** necessarily distinct).

Return _the K-Sum of the array_.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Note** that the empty subsequence is considered to have a sum of `0`.

**Example 1:**
    
    
    **Input:** nums = [2,4,-2], k = 5
    **Output:** 2
    **Explanation:** All the possible subsequence sums that we can obtain are the following sorted in decreasing order:
    6, 4, 4, 2, _2_ , 0, 0, -2.
    The 5-Sum of the array is 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,-2,3,4,-10,12], k = 16
    **Output:** 10
    **Explanation:** The 16-Sum of the array is 10.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * `1 <= k <= min(2000, 2^n)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2386_FindTheKSumOfAnArray_Approach1_test.py`](../../../../../../test/python/heaps/lc_2386_find_the_k_sum_of_an_array/Solution2386_FindTheKSumOfAnArray_Approach1_test.py) · [`Solution2386_FindTheKSumOfAnArray_Approach2_test.py`](../../../../../../test/python/heaps/lc_2386_find_the_k_sum_of_an_array/Solution2386_FindTheKSumOfAnArray_Approach2_test.py)

### 🐍 Python 1: Heap soultion [EXPLAINED] — [`Solution2386_FindTheKSumOfAnArray_Approach1.py`](./Solution2386_FindTheKSumOfAnArray_Approach1.py)

#### 📝 Explanation

**Intuition**

We want the k-th largest sum from all possible subsequences of an array. To do this efficiently, we focus on maintaining the largest sums dynamically using a priority queue, avoiding the need to generate all subsequences explicitly.

**Approach**

Sort the array by absolute values, calculate the maximum sum using positives, and use a priority queue to simulate extracting the k largest sums efficiently.
This solution uses a heap (priority queue) to efficiently manage and extract the k largest subsequence sums. In Python, this is implemented using the heapq module, which provides a min-heap by default. By pushing negative values into the heap, we simulate a max-heap behavior.

**Complexity**

- Time complexity:
O(k log k + n log n) due to sorting and managing the priority queue.

- Space complexity:
O(k) for the priority queue.

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-sum-of-an-array/solutions/6179205/)_

```python
class Solution2386_FindTheKSumOfAnArray_Approach1:
    def kSum(self, nums: list[int], k: int) -> int:
        # Calculate the maximum sum using all positive numbers
        max_sum = sum(x for x in nums if x > 0)
        # Convert all numbers to their absolute values for easier processing
        nums = sorted(abs(x) for x in nums)

        # Priority queue to track the largest sums (negative for max-heap simulation)
        pq = [(-max_sum, 0)]

        # Variable to store the current kth largest sum
        result = max_sum

        # Extract the kth largest sum
        for _ in range(k):
            # Pop the largest sum from the priority queue
            result, index = heappop(pq)
            result = -result  # Convert back to positive

            # If possible, add the next subsequence sums to the priority queue
            if index < len(nums):
                heappush(pq, (-(result - nums[index]), index + 1))
                if index > 0:
                    heappush(pq, (-(result - nums[index] + nums[index - 1]), index + 1))

        return result
```

### 🐍 Python 2: Binary Search Solution with Python — [`Solution2386_FindTheKSumOfAnArray_Approach2.py`](./Solution2386_FindTheKSumOfAnArray_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The maximum subsequence sum is obtained by taking all non-negative numbers. Let max_sum be that value. For negative numbers, flip them to positive (use absolute values) and keep min_sum as the sum of original negatives, so every subsequence sum lies in [min_sum, max_sum].

We binary search on the answer X (a candidate k-th largest subsequence sum). For a fixed threshold X, we need to decide whether there are at least k subsequences whose sums are >= X.
**Approach**

<!-- Describe your approach to solving the problem. -->
Maintain a sorted list current_sums of achievable subsequence sums that are >= X, starting from [max_sum]. For each absolute value num in nums, any existing sum s can generate a new sum s - num (meaning we “exclude” that value from the max-sum construction). Because current_sums is sorted, we iterate from the largest sums downward and stop early once s - num < X. All valid new sums are inserted back into current_sums while keeping it sorted. As soon as len(current_sums) >= k, we can return True. Otherwise, after processing all numbers, return False.

Since Check(X) is monotonic (if X is achievable by at least k subsequences, then any smaller threshold is also achievable), binary search finds the maximum X such that Check(X) is true, which is exactly the k-th largest subsequence sum (counting duplicates).
**Complexity**

- Time complexity: O(log B · n · k²)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-sum-of-an-array/solutions/7566953/)_

```python
class Solution2386_FindTheKSumOfAnArray_Approach2:
    def kSum(self, nums: List[int], k: int) -> int:
        n = len(nums)
        max_sum = 0
        min_sum = 0
        for i in range(n):
            num = nums[i]
            if num>=0:
                max_sum += num
            else:
                nums[i] = -num
                min_sum += num
        if k == 1:
            return max_sum

        def check(k_large_sum):
            current_sums = [max_sum]
            for num in nums:
                new_sums = []
                for sums in reversed(current_sums):
                    s = sums-num
                    if s>=k_large_sum:
                        new_sums.append(s)
                    else:
                        break
                for new in new_sums:
                    bisect.insort(current_sums, new)
                if len(current_sums) >= k:
                    return True
            return False           


        low_bound = min_sum
        up_bound = max_sum+1
        while low_bound+1<up_bound:
            mid = (low_bound+up_bound)>>1
            if check(mid):
                low_bound = mid
            else:
                up_bound = mid
        return low_bound
```
