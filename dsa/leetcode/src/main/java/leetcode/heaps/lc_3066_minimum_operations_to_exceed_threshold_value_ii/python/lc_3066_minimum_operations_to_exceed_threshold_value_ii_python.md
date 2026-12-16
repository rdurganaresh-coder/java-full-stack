[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3066 — Minimum Operations to Exceed Threshold Value II (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, and an integer `k`.

You are allowed to perform some operations on `nums`, where in a single operation, you can:

  * Select the two **smallest** integers `x` and `y` from `nums`.
  * Remove `x` and `y` from `nums`.
  * Insert `(min(x, y) * 2 + max(x, y))` at any position in the array.



**Note** that you can only apply the described operation if `nums` contains **at least** two elements.

Return the **minimum** number of operations needed so that all elements of the array are **greater than or equal to** `k`.

**Example 1:**

**Input:** nums = [2,11,10,1,3], k = 10

**Output:** 2

**Explanation:**

  1. In the first operation, we remove elements 1 and 2, then add `1 * 2 + 2` to `nums`. `nums` becomes equal to `[4, 11, 10, 3]`.
  2. In the second operation, we remove elements 3 and 4, then add `3 * 2 + 4` to `nums`. `nums` becomes equal to `[10, 11, 10]`.



At this stage, all the elements of nums are greater than or equal to 10 so we can stop. 

It can be shown that 2 is the minimum number of operations needed so that all elements of the array are greater than or equal to 10.

**Example 2:**

**Input:** nums = [1,1,2,4,9], k = 20

**Output:** 4

**Explanation:**

  1. After one operation, `nums` becomes equal to `[2, 4, 9, 3]`. 
  2. After two operations, `nums` becomes equal to `[7, 4, 9]`. 
  3. After three operations, `nums` becomes equal to `[15, 9]`. 
  4. After four operations, `nums` becomes equal to `[33]`.



At this stage, all the elements of `nums` are greater than 20 so we can stop. 

It can be shown that 4 is the minimum number of operations needed so that all elements of the array are greater than or equal to 20.

**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`
  * The input is generated such that an answer always exists. That is, after performing some number of operations, all elements of the array are greater than or equal to `k`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1_test.py`](../../../../../../test/python/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1_test.py) · [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2_test.py`](../../../../../../test/python/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2_test.py) · [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3_test.py`](../../../../../../test/python/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1.py`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1.py)

```python
class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1:
    def minOperations(self, nums: List[int], k: int) -> int:
        heapq.heapify(nums)

        num_operations = 0
        while nums[0] < k:
            x = heapq.heappop(nums)
            y = heapq.heappop(nums)
            heapq.heappush(nums, min(x, y) * 2 + max(x, y))

            num_operations += 1

        return num_operations
```

### 🐍 Python 2: Better than Queue(Heap). Beats 100.00% runtime, 100.00% memory — [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2.py`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2.py)

#### 📝 Explanation

**Intuition**

The simplest solution is to use a minimum heap (priority queue). However, this is not necessary. It is enough to sort initial array once. And then use another array for store `min(x, y) * 2 + max(x, y)`, which will also go in ascending order, being already sorted. ~~The main thing is not to mix it in one array, then re-sorting will not be required and the minimum heap will not be needed.~~

__UPDATE__
Since we are moving through the original array `a` faster than array `b` is growing, we can use the beginning of array `a` to store `x * 2 + y` using an additional index (operation counter). I have added solutions for all languages ​​using only one array `a`.

Thanks to __HARINATHREDDY_13__ and __novbalu__ for the idea in the comments.

**Approach (2 arrays)**

1. Sort inital array `a`.
2. Create empty array `b`.
3. Get the minimum element `x` from two arrays `a` and `b`.
4. If `x` is not less than `k`, then it's the end.
5. Get the minimum element from the two arrays again. This time `y`.
6. Add a new element `x * 2 + y` to array `b`.

**New approach (1 array)**

1. Sort inital array `a`.
2. Use the beginning of array `a` as array `b`, using operation counter as index.
... everything else is the same.

The time complexity will be the same as for the minimal heap of $$O(nlogn)$$ due to sorting at the beginning. But it works much faster.

**Complexity**

- Time complexity: $$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$ for 2 arrays and Queue(Heap)
- Space complexity: $$O(1)$$ for 1 array
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code 1 Array**

**Code 2 Arrays**

**Code Priority Queue (Min Heap)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/solutions/6415396/)_

```python
class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2:
    def minOperations(self, a: List[int], k: int) -> int:
        a.sort()
        i = j = count = 0

        while True:
            if i < len(a) and (j >= count or a[i] <= a[j]):
                x = a[i]
                i += 1
            else:
                x = a[j]
                j += 1

            if x >= k:
                return count

            if i < len(a) and (j >= count or a[i] <= a[j]):
                y = a[i]
                i += 1
            else:
                y = a[j]
                j += 1

            a[count] = 2 * x + y
            count += 1
        return -1
```

### 🐍 Python 3: Beats 99.59% | PriorityQueue | Solution for LeetCode#3066 — [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3.py`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to perform operations to make the smallest elements in the array greater than or equal to a given threshold k. By using a min-heap (priority queue), we can always combine the smallest elements efficiently.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use Priority Queue: Initialize a priority queue to store the elements of the array in ascending order.
2. Combine Elements: Continuously remove the two smallest elements, combine them, and reinsert the result until the smallest element is greater than or equal to k.
3. Track Operations: Count the number of operations needed to achieve the goal.

**Complexity**

- Time complexity: O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code Option-01**

**Code Option-02**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/solutions/6415186/)_

```python
class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3(object):
    def minOperations(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        heapq.heapify(nums)
        res=0

        for i in range(0, len(nums)):
            x=heapq.heappop(nums)
            if x<k:
                res+=1
                y=heapq.heappop(nums)
                heapq.heappush(nums, x*2+y)
            else:
                break

        return res
```
