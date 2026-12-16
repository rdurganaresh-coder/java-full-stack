[← Back to Binary Search](../../README.md)

# 🧩 #2856 — Minimum Array Length After Pair Removals (Python)

## 📖 Problem Statement

Given an integer array `num` sorted in non-decreasing order.

You can perform the following operation any number of times:

  * Choose **two** indices, `i` and `j`, where `nums[i] < nums[j]`.
  * Then, remove the elements at indices `i` and `j` from `nums`. The remaining elements retain their original order, and the array is re-indexed.



Return the **minimum** length of `nums` after applying the operation zero or more times.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 0

**Explanation:**

![](../java/images/lc_2856_minimum_array_length_after_pair_removals_img1.gif)

**Example 2:**

**Input:** nums = [1,1,2,2,3,3]

**Output:** 0

**Explanation:**

![](../java/images/lc_2856_minimum_array_length_after_pair_removals_img2.gif)

**Example 3:**

**Input:** nums = [1000000000,1000000000]

**Output:** 2

**Explanation:**

Since both numbers are equal, they cannot be removed.

**Example 4:**

**Input:** nums = [2,3,4,4,4]

**Output:** 1

**Explanation:**

![](../java/images/lc_2856_minimum_array_length_after_pair_removals_img3.gif)

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `nums` is sorted in **non-decreasing** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2856_MinimumArrayLengthAfterPairRemovals_test.py`](../../../../../../test/python/binary_search/lc_2856_minimum_array_length_after_pair_removals/Solution2856_MinimumArrayLengthAfterPairRemovals_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution2856_MinimumArrayLengthAfterPairRemovals.py`](./Solution2856_MinimumArrayLengthAfterPairRemovals.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #1.2 - Unwrapped**

**Code #2**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/minimum-array-length-after-pair-removals/solutions/5414762/)_

```python
class Solution2856_MinimumArrayLengthAfterPairRemovals:
    def minLengthAfterRemovals(self, a: List[int]) -> int:
        return (len(a)%2,q:=max(Counter(a).values())*2-len(a))[q>0]
```
