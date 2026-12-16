[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2208 — Minimum Operations to Halve Array Sum (Python)

## 📖 Problem Statement

You are given an array `nums` of positive integers. In one operation, you can choose **any** number from `nums` and reduce it to **exactly** half the number. (Note that you may choose this reduced number in future operations.)

Return _the**minimum** number of operations to reduce the sum of _`nums` _by**at least** half._

**Example 1:**
    
    
    **Input:** nums = [5,19,8,1]
    **Output:** 3
    **Explanation:** The initial sum of nums is equal to 5 + 19 + 8 + 1 = 33.
    The following is one of the ways to reduce the sum by at least half:
    Pick the number 19 and reduce it to 9.5.
    Pick the number 9.5 and reduce it to 4.75.
    Pick the number 8 and reduce it to 4.
    The final array is [5, 4.75, 4, 1] with a total sum of 5 + 4.75 + 4 + 1 = 14.75. 
    The sum of nums has been reduced by 33 - 14.75 = 18.25, which is at least half of the initial sum, 18.25 >= 33/2 = 16.5.
    Overall, 3 operations were used so we return 3.
    It can be shown that we cannot reduce the sum by at least half in less than 3 operations.
    

**Example 2:**
    
    
    **Input:** nums = [3,8,20]
    **Output:** 3
    **Explanation:** The initial sum of nums is equal to 3 + 8 + 20 = 31.
    The following is one of the ways to reduce the sum by at least half:
    Pick the number 20 and reduce it to 10.
    Pick the number 10 and reduce it to 5.
    Pick the number 3 and reduce it to 1.5.
    The final array is [1.5, 8, 5] with a total sum of 1.5 + 8 + 5 = 14.5. 
    The sum of nums has been reduced by 31 - 14.5 = 16.5, which is at least half of the initial sum, 16.5 >= 31/2 = 15.5.
    Overall, 3 operations were used so we return 3.
    It can be shown that we cannot reduce the sum by at least half in less than 3 operations.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2208_MinimumOperationsToHalveArraySum_Approach1_test.py`](../../../../../../test/python/heaps/lc_2208_minimum_operations_to_halve_array_sum/Solution2208_MinimumOperationsToHalveArraySum_Approach1_test.py) · [`Solution2208_MinimumOperationsToHalveArraySum_Approach2_test.py`](../../../../../../test/python/heaps/lc_2208_minimum_operations_to_halve_array_sum/Solution2208_MinimumOperationsToHalveArraySum_Approach2_test.py)

### 🐍 Python 1: Minimum Operations to Halve Array Sum — [`Solution2208_MinimumOperationsToHalveArraySum_Approach1.py`](./Solution2208_MinimumOperationsToHalveArraySum_Approach1.py)

#### 📝 Explanation

https://codealchemy.click/heap/2208-minimum-operations-to-halve-array-sum.html

**Intuition**

 To reduce the sum of the array by at least half in the minimum number of operations,
 we should always halve the largest number available. This maximizes the reduction
 at each step. Using a max-heap allows us to efficiently pick the largest number repeatedly.

**Approach**

 1. Compute the total sum of nums and the target sum (half of total).
 2. Push all numbers into a max-heap (using negatives because Python's heapq is a min-heap).
 3. Initialize current sum as total, and operations counter as 0.
 4. While current sum > target:
    - Pop the largest number from the heap.
    - Halve it.
    - Subtract the halved value from current sum.
    - Push the halved value back into the heap.
    - Increment operations.
 5. Return the number of operations.

**Complexity**

 Time: O(n log n + k log n), where k is the number of operations (~O(n log max_num)).
 Space: O(n) for the heap.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-halve-array-sum/solutions/7766390/)_

```python
import heapq

class Solution2208_MinimumOperationsToHalveArraySum_Approach1:
    def halveArray(self, nums: list[int]) -> int:
        total = sum(nums)
        target = total / 2

        heap = [-x for x in nums]
        heapq.heapify(heap)

        curr_sum = total
        operations = 0

        while curr_sum > target:
            largest = -heapq.heappop(heap)
            reduced = largest / 2
            curr_sum -= reduced
            heapq.heappush(heap, -reduced)
            operations += 1

        return operations
```

### 🐍 Python 2: ✅💯🔥Simple Code📌🚀| 🔥✔️Easy to understand🎯 | 🎓🧠Greedy Approach🔥| Priority queue — [`Solution2208_MinimumOperationsToHalveArraySum_Approach2.py`](./Solution2208_MinimumOperationsToHalveArraySum_Approach2.py)

#### 📝 Explanation

**Intuition**

We need to reduce the sum of the array by at least half using the minimum number of operations. The most efficient way to achieve this is by repeatedly halving the largest number in the array, as this provides the greatest immediate reduction in sum.

**Approach**

1. Initialize a priority queue of type double for storing the halved value also along with initial values in reversed order.
2. Initialize totalOperations to store total no of operations and double sum for extracting the sum of the array.
3. Iterate through the nums and add the double value of current number and add to sum.
4. Initialize halvedSum as half of the sum, as this will be the terminating condition.
5. While sum is greater then it's halved value, increment totalOperations and extract the greatest number in queue, subtract half of it's value from sum and add back to queue.
6. Return totalOperations.

**Complexity**

- Time complexity:
O(n*logn)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-halve-array-sum/solutions/6417506/)_

```python
class Solution2208_MinimumOperationsToHalveArraySum_Approach2:
    def halveArray(self, nums):
        # Create a max-heap by using negative values
        pq = []
        totalOperations = 0
        sum_val = 0

        # Populate the heap and calculate the sum
        for num in nums:
            heapq.heappush(pq, -num)  # Use negative to simulate max-heap
            sum_val += num

        halveSum = sum_val / 2

        # Perform operations to halve the sum
        while sum_val > halveSum:
            totalOperations += 1
            num = -heapq.heappop(pq)  # Retrieve the largest element (negating back)
            sum_val -= num / 2
            heapq.heappush(pq, -(num / 2))  # Push the halved value back into the heap

        return totalOperations
```
