[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3371 — Identify the Largest Outlier in an Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`. This array contains `n` elements, where **exactly** `n - 2` elements are **special****numbers**. One of the remaining **two** elements is the _sum_ of these **special numbers** , and the other is an **outlier**.

An **outlier** is defined as a number that is _neither_ one of the original special numbers _nor_ the element representing the sum of those numbers.

**Note** that special numbers, the sum element, and the outlier must have **distinct** indices, but _may_ share the **same** value.

Return the **largest****** potential**outlier** in `nums`.

**Example 1:**

**Input:** nums = [2,3,5,10]

**Output:** 10

**Explanation:**

The special numbers could be 2 and 3, thus making their sum 5 and the outlier 10.

**Example 2:**

**Input:** nums = [-2,-1,-3,-6,4]

**Output:** 4

**Explanation:**

The special numbers could be -2, -1, and -3, thus making their sum -6 and the outlier 4.

**Example 3:**

**Input:** nums = [1,1,1,1,1,5,5]

**Output:** 5

**Explanation:**

The special numbers could be 1, 1, 1, 1, and 1, thus making their sum 5 and the other 5 as the outlier.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `-1000 <= nums[i] <= 1000`
  * The input is generated such that at least **one** potential outlier exists in `nums`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3371_IdentifyTheLargestOutlierInAnArray_test.py`](../../../../../../test/python/arrays/lc_3371_identify_the_largest_outlier_in_an_array/Solution3371_IdentifyTheLargestOutlierInAnArray_test.py)

### 🐍 Python 1: Python3 || 6 lines, sort and check  || T/S: 51% / 58% — [`Solution3371_IdentifyTheLargestOutlierInAnArray.py`](./Solution3371_IdentifyTheLargestOutlierInAnArray.py)

#### 📝 Explanation

Here's the intuition:
- The problem is equivalent to removing each distinct integer in `nums`, and then determining whether there still exists an integer in that revised array that is exactly half the sum  of that array.

Here's the plan:
1. We determine the sum of `nums`, construct a *Counter* for `nums`, and sort `the keys of the counter`in non-increasing order.

2. We iterate through the sorted keys with respect to the intuition above.
3. When we encounter an integer that meets the criterion above, we return it as the solution.

[https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/submissions/1467064288/](https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/submissions/1467064288/)

I could be wrong, but I think that time complexity is *O*(*N* + *M* log *M*) and space complexity is *O*(*M*), in which *N* ~ `len(nums)` and *M* ~ distinct integers in `nums`.

_Explanation source: [original post](https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/solutions/6098939/)_

```python
class Solution3371_IdentifyTheLargestOutlierInAnArray:
    def getLargestOutlier(self, nums: List[int]) -> int:

        ctr, sm = Counter(nums), sum(nums)
        cands = sorted(ctr, reverse = True)

        for n in cands:
            d, m = divmod(sm - n, 2)
            if m: continue

            if d in cands and (d != n or ctr[d] > 1): return n
```
