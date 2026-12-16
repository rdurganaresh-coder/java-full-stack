[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3424 — Minimum Cost to Make Arrays Identical (Python)

## 📖 Problem Statement

You are given two integer arrays `arr` and `brr` of length `n`, and an integer `k`. You can perform the following operations on `arr` _any_ number of times:

  * Split `arr` into _any_ number of **contiguous** subarrays and rearrange these subarrays in _any order_. This operation has a fixed cost of `k`.
  * Choose any element in `arr` and add or subtract a positive integer `x` to it. The cost of this operation is `x`.




Return the **minimum** total cost to make `arr` **equal** to `brr`.

**Example 1:**

**Input:** arr = [-7,9,5], brr = [7,-2,-5], k = 2

**Output:** 13

**Explanation:**

  * Split `arr` into two contiguous subarrays: `[-7]` and `[9, 5]` and rearrange them as `[9, 5, -7]`, with a cost of 2.
  * Subtract 2 from element `arr[0]`. The array becomes `[7, 5, -7]`. The cost of this operation is 2.
  * Subtract 7 from element `arr[1]`. The array becomes `[7, -2, -7]`. The cost of this operation is 7.
  * Add 2 to element `arr[2]`. The array becomes `[7, -2, -5]`. The cost of this operation is 2.



The total cost to make the arrays equal is `2 + 2 + 7 + 2 = 13`.

**Example 2:**

**Input:** arr = [2,1], brr = [2,1], k = 0

**Output:** 0

**Explanation:**

Since the arrays are already equal, no operations are needed, and the total cost is 0.

**Constraints:**

  * `1 <= arr.length == brr.length <= 10^5`
  * `0 <= k <= 2 * 10^10`
  * `-10^5 <= arr[i] <= 10^5`
  * `-10^5 <= brr[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3424_MinimumCostToMakeArraysIdentical_Approach1_test.py`](../../../../../../test/python/arrays/lc_3424_minimum_cost_to_make_arrays_identical/Solution3424_MinimumCostToMakeArraysIdentical_Approach1_test.py) · [`Solution3424_MinimumCostToMakeArraysIdentical_Approach2_test.py`](../../../../../../test/python/arrays/lc_3424_minimum_cost_to_make_arrays_identical/Solution3424_MinimumCostToMakeArraysIdentical_Approach2_test.py) · [`Solution3424_MinimumCostToMakeArraysIdentical_Approach3_test.py`](../../../../../../test/python/arrays/lc_3424_minimum_cost_to_make_arrays_identical/Solution3424_MinimumCostToMakeArraysIdentical_Approach3_test.py)

### 🐍 Python 1: Python3 ||  7 lines,  sort or don't sort     || T/S: 90% / 77% — [`Solution3424_MinimumCostToMakeArraysIdentical_Approach1.py`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/submissions/1515251965/](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/submissions/1515251965/)

I could be wrong, but I think that time complexity is *O*(*N* log*N*) and space complexity is *O*(*N*), in which *N* ~ `len(arr)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/solutions/6299595/)_

```python
class Solution3424_MinimumCostToMakeArraysIdentical_Approach1:
    def minCost(self, arr: List[int], 
                      brr: List[int], k: int) -> int:

        def score(a_list: List[int], b_list: List[int]):

            res = 0
            for a, b in zip (a_list, b_list):
                res+= abs(a - b)

            return res    


        return min(score(arr, brr) , 
                   score(sorted(arr), sorted(brr)) + k)
```

### 🐍 Python 2: Most Optimal Solution ✅Beats 100% | C++| Java | Python | JavaScript — [`Solution3424_MinimumCostToMakeArraysIdentical_Approach2.py`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach2.py)

#### 📝 Explanation

**⬆️Upvote if it helps ⬆️**

---

**Connect with me on Linkedin [Bijoy Sing]**

---

---

**Intuition 🧠**

The goal is to transform the array `arr` into `brr` by minimizing the cost of transformation. There are two possible approaches:
1. **Raw Cost**: Direct transformation without rearranging.
2. **Rearranged Cost**: Transformation after rearranging `arr`.

We aim to choose the method that gives the minimum cost.

**Approach 🔄**

1. **Raw Transformation** 🌱:
   - First, calculate the cost of transforming `arr` directly into `brr` by calculating the absolute difference between corresponding elements.

2. **Rearranged Transformation** 🔀:
   - Sort both `arr` and `brr`.
   - Then, calculate the cost of transforming the sorted `arr` into the sorted `brr`.
   - The rearrangement operation has a fixed cost `k`.

3. **Return Minimum** 🎯:
   - Return the minimum of the two costs (`raw` and `srt`).

**Complexity ⏱️**

- **Time Complexity**:
   - Sorting the arrays takes `O(n log n)`. Thus, the overall time complexity is $$O(n \log n)$$.

- **Space Complexity**:
   - We use extra space for temporary arrays, so the space complexity is $$O(n)$$.

**Example 🔍**

- **Example 1**:
   - `arr = [1, 5, 6]`, `brr = [3, 2, 7]`, and `k = 10`
   - **Raw Cost**: Transform `arr` into `brr` directly: the cost is `abs(1-3) + abs(5-2) + abs(6-7) = 2 + 3 + 1 = 6`.
   - **Rearranged Cost**: Sort both arrays: `arr = [1, 5, 6]` and `brr = [2, 3, 7]`. The cost is `k + abs(1-2) + abs(5-3) + abs(6-7) = 10 + 1 + 2 + 1 = 14`.
   - **Final Answer**: The minimum cost is `min(6, 14) = 6`.

**If you have any questions or need further clarification, feel free to drop a comment! 😊**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/solutions/6299552/)_

```python
class Solution3424_MinimumCostToMakeArraysIdentical_Approach2:
    def minCost(self, arr, brr, k):
        length = len(arr)

        raw = 0
        for i in range(length):
            raw += abs(arr[i] - brr[i])

        tmp = sorted(arr)
        dst = sorted(brr)

        srt = k
        for i in range(length):
            srt += abs(tmp[i] - dst[i])

        return min(raw, srt)
```

### 🐍 Python 3: python easy solution — [`Solution3424_MinimumCostToMakeArraysIdentical_Approach3.py`](./Solution3424_MinimumCostToMakeArraysIdentical_Approach3.py)

#### 📝 Explanation

**Intuition**

Use sorting to match two array if you need it. This means that for each number you need to find the closest one.
**Complexity**

- Time complexity:
O(nlogn)

- Space complexity:
O(nlogn)

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/solutions/6299309/)_

```python
class Solution3424_MinimumCostToMakeArraysIdentical_Approach3:
    def minCost(self, arr: List[int], brr: List[int], k: int) -> int:
        if arr == brr:
            return 0
        count_arr = Counter(arr)
        count_brr = Counter(arr)

        count = 0
        for a, b in zip(arr, brr):
            count += abs(a - b)

        with_rearrange = k
        arr.sort()
        brr.sort()
        for a, b in zip(arr, brr):
            with_rearrange += abs(a - b)

        return min(count, with_rearrange)
```
