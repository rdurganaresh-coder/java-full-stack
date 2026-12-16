[← Back to Linked Lists](../../README.md)

# 🧩 #3507 — Minimum Pair Removal to Sort Array I (Python)

## 📖 Problem Statement

Given an array `nums`, you can perform the following operation any number of times:

  * Select the **adjacent** pair with the **minimum** sum in `nums`. If multiple such pairs exist, choose the leftmost one.
  * Replace the pair with their sum.



Return the **minimum number of operations** needed to make the array **non-decreasing**.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous element (if it exists).

**Example 1:**

**Input:** nums = [5,2,3,1]

**Output:** 2

**Explanation:**

  * The pair `(3,1)` has the minimum sum of 4. After replacement, `nums = [5,2,4]`.
  * The pair `(2,4)` has the minimum sum of 6. After replacement, `nums = [5,6]`.



The array `nums` became non-decreasing in two operations.

**Example 2:**

**Input:** nums = [1,2,2]

**Output:** 0

**Explanation:**

The array `nums` is already sorted.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `-1000 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3507_MinimumPairRemovalToSortArrayI_Approach1_test.py`](../../../../../../test/python/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/Solution3507_MinimumPairRemovalToSortArrayI_Approach1_test.py) · [`Solution3507_MinimumPairRemovalToSortArrayI_Approach2_test.py`](../../../../../../test/python/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/Solution3507_MinimumPairRemovalToSortArrayI_Approach2_test.py) · [`Solution3507_MinimumPairRemovalToSortArrayI_Approach3_test.py`](../../../../../../test/python/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/Solution3507_MinimumPairRemovalToSortArrayI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3507_MinimumPairRemovalToSortArrayI_Approach1.py`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach1.py)

```python
class Solution3507_MinimumPairRemovalToSortArrayI_Approach1:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        count = 0

        while len(nums) > 1:
            isAscending = True
            minSum = float("inf")
            targetIndex = -1

            for i in range(len(nums) - 1):
                pair_sum = nums[i] + nums[i + 1]

                if nums[i] > nums[i + 1]:
                    isAscending = False

                if pair_sum < minSum:
                    minSum = pair_sum
                    targetIndex = i

            if isAscending:
                break

            count += 1
            nums[targetIndex] = minSum
            nums.pop(targetIndex + 1)

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3507_MinimumPairRemovalToSortArrayI_Approach2.py`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach2.py)

```python
class Solution3507_MinimumPairRemovalToSortArrayI_Approach2:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        next_node = list(range(1, len(nums) + 1))
        next_node[-1] = None
        count = 0

        while len(nums) - count > 1:
            curr = 0
            target = 0
            target_adj_sum = nums[target] + nums[next_node[target]]
            is_ascending = True

            while curr is not None and next_node[curr] is not None:
                if nums[curr] > nums[next_node[curr]]:
                    is_ascending = False

                curr_adj_sum = nums[curr] + nums[next_node[curr]]
                if curr_adj_sum < target_adj_sum:
                    target = curr
                    target_adj_sum = curr_adj_sum

                curr = next_node[curr]

            if is_ascending:
                break

            count += 1
            next_node[target] = next_node[next_node[target]]
            nums[target] = target_adj_sum

        return count
```

### 🐍 Python 3: B K's Solution(100% Beats🎯|| Direct Approach😎) — [`Solution3507_MinimumPairRemovalToSortArrayI_Approach3.py`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach3.py)

#### 📝 Explanation

**Visualization**

**Sample 1**

**Sample 2**

- **The highlighted pairs are the minium sum-pair and replaced with its sum on RHS**
nums = [2, 2, -1, 3, **-2, 2**, 1, 1, 1, 0, -1] -> [2, 2, -1, 3, **0**, 1, 1, 1, 0, -1]
merge 1 [2, 2, -1, 3, 0, 1, 1, 1, **0, -1**] -> [2, 2, -1, 3, 0, 1, 1, 1, **-1**]
merge 2 [2, 2, -1, 3, 0, 1, 1, **1, -1**] -> [2, 2, -1, 3, 0, 1, 1, **0**]
merge 3 [2, **2, -1**, 3, 0, 1, 1, 0]   ->   [2, **1**, 3, 0, 1, 1, 0]
merge 4 [2, 1, 3, **0, 1**, 1, 0]   ->   [2, 1, 3, **1**, 1, 0]
merge 5 [2, 1, 3, 1, **1, 0**]   ->   [2, 1, 3, 1, **1**]
merge 6 [2, 1, 3, **1, 1**]   ->   [2, 1, 3, **2**]
merge 7 [**2, 1**, 3, 2]   ->   [**3**, 3, 2]
merge 8 [3, **3, 2**]   ->   [3, 5]
merge 9 [3, 5] **(Non-Decreasing Order)**
`Total operations done = ans = 9`

**Intuition**

The goal is to make the array **non-decreasing(increasing order)** using the minimum number of operations.
In one operation, we can remove **one adjacent pair** and **replace it with their sum**.

A greedy strategy works here:

* If the array is already sorted, no operation is needed.

* Otherwise, the “best” pair to remove is the **adjacent pair** with the **smallest sum**.

    * Removing a small sum causes the **least disruption** to the array’s order.

    * This increases the chance that the array becomes sorted faster.

By repeatedly merging the adjacent pair with the minimum sum, the array size shrinks until it becomes sorted.

**Approach**

1. Initialize a counter ans to track the number of operations.

2. While the array is not sorted:

    * Scan the array to find the adjacent pair with the minimum sum.

    * Replace the first element of the pair with the sum.

    * Shift the remaining elements left to remove the second element of the pair.

    * Decrease the effective array size.

    * Increment the operation counter.

3. Once the array is sorted, return ans.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-i/solutions/7513849/)_

```python
class Solution3507_MinimumPairRemovalToSortArrayI_Approach3:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        def isSorted(nums, n) -> bool:
            for i in range(1,n):
                if nums[i] < nums[i - 1]: return False
            return True
        ans, n = 0, len(nums)
        while not isSorted(nums, n):
            ans += 1
            min_sum, pos = float('inf'), -1
            for i in range(1,n):
                sum = nums[i - 1] + nums[i]
                if sum < min_sum:
                    min_sum = sum
                    pos = i
            nums[pos - 1] = min_sum
            for i in range(pos, n-1): nums[i] = nums[i + 1]
            n -= 1
        return ans
```
