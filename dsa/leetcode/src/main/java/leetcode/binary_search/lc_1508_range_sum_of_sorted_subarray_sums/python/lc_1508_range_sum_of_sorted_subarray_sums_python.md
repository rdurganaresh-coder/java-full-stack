[← Back to Binary Search](../../README.md)

# 🧩 #1508 — Range Sum of Sorted Subarray Sums (Python)

## 📖 Problem Statement

You are given the array `nums` consisting of `n` positive integers. You computed the sum of all non-empty continuous subarrays from the array and then sorted them in non-decreasing order, creating a new array of `n * (n + 1) / 2` numbers.

_Return the sum of the numbers from index_`left` _to index_`right` (**indexed from 1**)_, inclusive, in the new array._ Since the answer can be a huge number return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], n = 4, left = 1, right = 5
    **Output:** 13 
    **Explanation:** All subarray sums are 1, 3, 6, 10, 2, 5, 9, 3, 7, 4. After sorting them in non-decreasing order we have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 1 to ri = 5 is 1 + 2 + 3 + 3 + 4 = 13. 
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], n = 4, left = 3, right = 4
    **Output:** 6
    **Explanation:** The given array is the same as example 1. We have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 3 to ri = 4 is 3 + 3 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4], n = 4, left = 1, right = 10
    **Output:** 50
    

**Constraints:**

  * `n == nums.length`
  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 100`
  * `1 <= left <= right <= n * (n + 1) / 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1508_RangeSumOfSortedSubarraySums_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/Solution1508_RangeSumOfSortedSubarraySums_Approach1_test.py) · [`Solution1508_RangeSumOfSortedSubarraySums_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/Solution1508_RangeSumOfSortedSubarraySums_Approach2_test.py) · [`Solution1508_RangeSumOfSortedSubarraySums_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/Solution1508_RangeSumOfSortedSubarraySums_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1508_RangeSumOfSortedSubarraySums_Approach1.py`](./Solution1508_RangeSumOfSortedSubarraySums_Approach1.py)

```python
class Solution1508_RangeSumOfSortedSubarraySums_Approach1:
    def rangeSum(self, nums: List[int], n: int, left: int, right: int) -> int:
        store_subarray = []
        for i in range(len(nums)):
            sum = 0
            # Iterate through all indices ahead of the current index.
            for j in range(i, len(nums)):
                sum += nums[j]
                store_subarray.append(sum)

        # Sort all subarray sum values in increasing order.
        store_subarray.sort()

        # Find the sum of all values between left and right.
        range_sum = 0
        mod = 10**9 + 7
        for i in range(left - 1, right):
            range_sum = (range_sum + store_subarray[i]) % mod
        return range_sum
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1508_RangeSumOfSortedSubarraySums_Approach2.py`](./Solution1508_RangeSumOfSortedSubarraySums_Approach2.py)

```python
class Solution1508_RangeSumOfSortedSubarraySums_Approach2:
    import heapq

    def rangeSum(self, nums, n, left, right):
        pq = []
        for i in range(n):
            heapq.heappush(pq, (nums[i], i))

        ans = 0
        mod = 1e9 + 7
        for i in range(1, right + 1):
            p = heapq.heappop(pq)
            # If the current index is greater than or equal to left, add the
            # value to the answer.
            if i >= left:
                ans = (ans + p[0]) % mod
            # If index is less than the last index, increment it and add its
            # value to the first pair value.
            if p[1] < n - 1:
                p = (p[0] + nums[p[1] + 1], p[1] + 1)
                heapq.heappush(pq, p)
        return int(ans)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1508_RangeSumOfSortedSubarraySums_Approach3.py`](./Solution1508_RangeSumOfSortedSubarraySums_Approach3.py)

```python
class Solution1508_RangeSumOfSortedSubarraySums_Approach3:
    def rangeSum(self, nums, n, left, right):
        mod = 10**9 + 7

        def count_and_sum(nums, n, target):
            count = 0
            current_sum = 0
            total_sum = 0
            window_sum = 0
            i = 0
            for j in range(n):
                current_sum += nums[j]
                window_sum += nums[j] * (j - i + 1)
                while current_sum > target:
                    window_sum -= current_sum
                    current_sum -= nums[i]
                    i += 1
                count += j - i + 1
                total_sum += window_sum
            return count, total_sum

        def sum_of_first_k(nums, n, k):
            min_sum = min(nums)
            max_sum = sum(nums)
            left = min_sum
            right = max_sum

            while left <= right:
                mid = left + (right - left) // 2
                if count_and_sum(nums, n, mid)[0] >= k:
                    right = mid - 1
                else:
                    left = mid + 1
            count, total_sum = count_and_sum(nums, n, left)
            # There can be more subarrays with the same sum of left.
            return total_sum - left * (count - k)

        result = (
            sum_of_first_k(nums, n, right) - sum_of_first_k(nums, n, left - 1)
        ) % mod
        # Ensure non-negative result
        return (result + mod) % mod
```
