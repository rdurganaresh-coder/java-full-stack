[← Back to Binary Search](../../README.md)

# 🧩 #2089 — Find Target Indices After Sorting Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a target element `target`.

A **target index** is an index `i` such that `nums[i] == target`.

Return _a list of the target indices of_ `nums` after _sorting_`nums` _in**non-decreasing** order_. If there are no target indices, return _an**empty** list_. The returned list must be sorted in **increasing** order.

**Example 1:**
    
    
    **Input:** nums = [1,2,5,2,3], target = 2
    **Output:** [1,2]
    **Explanation:** After sorting, nums is [1,_**2**_ ,_**2**_ ,3,5].
    The indices where nums[i] == 2 are 1 and 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,5,2,3], target = 3
    **Output:** [3]
    **Explanation:** After sorting, nums is [1,2,2,_**3**_ ,5].
    The index where nums[i] == 3 is 3.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,5,2,3], target = 5
    **Output:** [4]
    **Explanation:** After sorting, nums is [1,2,2,3,_**5**_].
    The index where nums[i] == 5 is 4.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i], target <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2089_FindTargetIndicesAfterSortingArray_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2089_find_target_indices_after_sorting_array/Solution2089_FindTargetIndicesAfterSortingArray_Approach1_test.py) · [`Solution2089_FindTargetIndicesAfterSortingArray_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2089_find_target_indices_after_sorting_array/Solution2089_FindTargetIndicesAfterSortingArray_Approach2_test.py) · [`Solution2089_FindTargetIndicesAfterSortingArray_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2089_find_target_indices_after_sorting_array/Solution2089_FindTargetIndicesAfterSortingArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2089_FindTargetIndicesAfterSortingArray_Approach1.py`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach1.py)

```python
class Solution2089_FindTargetIndicesAfterSortingArray_Approach1:
    def targetIndices(self, nums: List[int], target: int) -> List[int]:
        n = len(nums)
        nums.sort()
        res = []
        for i in range(n):
            if nums[i] == target:
                res.append(i)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2089_FindTargetIndicesAfterSortingArray_Approach2.py`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach2.py)

```python
class Solution2089_FindTargetIndicesAfterSortingArray_Approach2:
    def targetIndices(self, nums: List[int], target: int) -> List[int]:
        cnt1 = 0  # Number of elements less than target
        cnt2 = 0  # Number of elements equal to target
        for num in nums:
            if num < target:
                cnt1 += 1
            elif num == target:
                cnt2 += 1
        res = list(range(cnt1, cnt1 + cnt2))  # Array of indices
        return res
```

### 🐍 Python 3: ✅ Bisect Without Sorting | Count < and <= | O(n) Explained | 1 Line — [`Solution2089_FindTargetIndicesAfterSortingArray_Approach3.py`](./Solution2089_FindTargetIndicesAfterSortingArray_Approach3.py)

#### 📝 Explanation

**Intuition**

**After sorting, the targets form one block.** Smaller values come first, then every copy of , then the larger values. So the answer is the range from the first copy to the last one, which is exactly what  finds:

**Bisect is just counting.** In a sorted array,  stops right after the values , so it equals how many values are smaller than .  stops right after the values , so it equals how many values are at most . A count doesn't depend on the order, so the sort can go.

Example:
- values : just , so
- values : , so
- answer:  ✅ (sorted: )

**Approach: Count < and <= | O(n)**

1.  is the number of values .
2.  is the number of values .
3. Return . If  is missing,  and the list is empty.

**Complexity:** $O(n)$ time and $O(1)$ extra space besides the answer.

**Bonus: One Line**

_Explanation source: [original post](https://leetcode.com/problems/find-target-indices-after-sorting-array/solutions/8578835/)_

```python
class Solution2089_FindTargetIndicesAfterSortingArray_Approach3:
    def targetIndices(self, nums: List[int], target: int) -> List[int]:
        left = sum(x < target for x in nums)  # bisect_left: the values that come before the targets
        right = sum(x <= target for x in nums)  # bisect_right: the values up to the last target
        return list(range(left, right))
```
