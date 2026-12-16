[← Back to Binary Search](../../README.md)

# 🧩 #1713 — Minimum Operations to Make a Subsequence (Python)

## 📖 Problem Statement

You are given an array `target` that consists of **distinct** integers and another integer array `arr` that **can** have duplicates.

In one operation, you can insert any integer at any position in `arr`. For example, if `arr = [1,4,1,2]`, you can add `3` in the middle and make it `[1,4,_3_ ,1,2]`. Note that you can insert the integer at the very beginning or end of the array.

Return _the**minimum** number of operations needed to make _`target` _a**subsequence** of _`arr` _._

A **subsequence** of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the remaining elements' relative order. For example, `[2,7,4]` is a subsequence of `[4,_2_ ,3,_7_ ,2,1,_4_]` (the underlined elements), while `[2,4,2]` is not.

**Example 1:**
    
    
    **Input:** target = [5,1,3], arr = [9,4,2,3,4]
    **Output:** 2
    **Explanation:** You can add 5 and 1 in such a way that makes arr = [_5_ ,9,4,_1_ ,2,3,4], then target will be a subsequence of arr.
    

**Example 2:**
    
    
    **Input:** target = [6,4,8,1,3,2], arr = [4,7,6,2,3,8,6,1]
    **Output:** 3
    

**Constraints:**

  * `1 <= target.length, arr.length <= 10^5`
  * `1 <= target[i], arr[i] <= 10^9`
  * `target` contains no duplicates.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1713_MinimumOperationsToMakeASubsequence_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1713_minimum_operations_to_make_a_subsequence/Solution1713_MinimumOperationsToMakeASubsequence_Approach1_test.py) · [`Solution1713_MinimumOperationsToMakeASubsequence_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1713_minimum_operations_to_make_a_subsequence/Solution1713_MinimumOperationsToMakeASubsequence_Approach2_test.py)

### 🐍 Python 1: This example clears it | O(n log n) time and O(n) space — [`Solution1713_MinimumOperationsToMakeASubsequence_Approach1.py`](./Solution1713_MinimumOperationsToMakeASubsequence_Approach1.py)

#### 📝 Explanation

Consider:

    [6, 4 , 8 , 1 , 3 , 2 ]         target
    [4, 7 , 6 , 2 , 3 , 8 , 6, 1]   arr

`[4, 8, 1]` is the longest common subsequence here :
We know that we have to insert all other elements
except `[4 8 1]` in the arr from target; Hence:

    number of insertions required = len(target) - len( [4,8,1] )

Just write down the indices of each number in target;
            Now iterate through `arr` and if you find that the current number is in `target`. Write down its __index in target__;

    [6, 4 , 8 , 1 , 3 , 2 ]
     0  1   2   3   4   5

    [4, 7 , 6 , 2 , 3 , 8 , 6, 1]
     1  -   0   5   4   2   0  3        <= these are INDICES IN TARGET

This gives us a new index array:

    [1  -   0   5   4   2   0  3]   # index array

=> these indices should be STRICTLY INCREASING; FOR COMMON SUBSEQUENCE TO BE VALID; (because subsequences cannot be out of order);

If you note: `[1,2,3]` is the longest increasing subsequence in this index array and it corresponds to elements [4,8,1]; SURPRISE.  We found our longest common subsequence;

Therefore, the

    longest common subsequence in (target,arr) =
            lis ( 1  -   0   5   4   2   0  3 )

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/solutions/8645851/)_

```python
class Solution1713_MinimumOperationsToMakeASubsequence_Approach1:
    def minOperations(self, target: list[int], arr: list[int]) -> int:

        def lis(nums):
            # finds the longest common subsequence in an array
            subsequence = []
            for i in range(len(nums)):
                # X is the smallest number where nums[i] <= X
                X_idx = bisect_left(subsequence, nums[i])
                if X_idx == len(subsequence):
                    subsequence.append(nums[i])
                else:
                    subsequence[X_idx] = nums[i]
            return len(subsequence)


        target_idx_mapping = dict( [x,i] for i,x in enumerate(target) )

        indices_target_in_arr = [
            # index of arr[i] in target
            target_idx_mapping[x] for x in arr if x in target_idx_mapping
        ]

        longest_common_subsequence_len = lis(indices_target_in_arr)

        # number of deletions required = len(target) - common elements
        return len(target) - longest_common_subsequence_len
```

### 🐍 Python 2: Minimum Operations to Make a Subsequence — LIS & Binary Search Optimization for Sequence Alignment. — [`Solution1713_MinimumOperationsToMakeASubsequence_Approach2.py`](./Solution1713_MinimumOperationsToMakeASubsequence_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/solutions/8128055/)_

```python
from bisect import bisect_left

class Solution1713_MinimumOperationsToMakeASubsequence_Approach2:
    def minOperations(self, target: list[int], arr: list[int]) -> int:
        target_index_map = {num: i for i, num in enumerate(target)}

        # Create a list of indices from arr that exist in target
        transformed_arr = []
        for num in arr:
            if num in target_index_map:
                transformed_arr.append(target_index_map[num])

        # Find the length of the longest increasing subsequence (LIS)
        lis = []
        for index in transformed_arr:
            pos = bisect_left(lis, index)
            if pos == len(lis):
                lis.append(index)
            else:
                lis[pos] = index

        # The number of operations is the difference
        return len(target) - len(lis)
```
