[← Back to Binary Search](../../README.md)

# 🧩 #2111 — Minimum Operations to Make the Array K-Increasing (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `arr` consisting of `n` positive integers, and a positive integer `k`.

The array `arr` is called **K-increasing** if `arr[i-k] <= arr[i]` holds for every index `i`, where `k <= i <= n-1`.

  * For example, `arr = [4, 1, 5, 2, 6, 2]` is K-increasing for `k = 2` because: 
    * `arr[0] <= arr[2] (4 <= 5)`
    * `arr[1] <= arr[3] (1 <= 2)`
    * `arr[2] <= arr[4] (5 <= 6)`
    * `arr[3] <= arr[5] (2 <= 2)`
  * However, the same `arr` is not K-increasing for `k = 1` (because `arr[0] > arr[1]`) or `k = 3` (because `arr[0] > arr[3]`).



In one **operation** , you can choose an index `i` and **change** `arr[i]` into **any** positive integer.

Return _the**minimum number of operations** required to make the array K-increasing for the given _`k`.

**Example 1:**
    
    
    **Input:** arr = [5,4,3,2,1], k = 1
    **Output:** 4
    **Explanation:** For k = 1, the resultant array has to be non-decreasing.
    Some of the K-increasing arrays that can be formed are [5,_**6**_ ,_**7**_ ,_**8**_ ,_**9**_], [_**1**_ ,_**1**_ ,_**1**_ ,_**1**_ ,1], [_**2**_ ,_**2**_ ,3,_**4**_ ,_**4**_]. All of them require 4 operations.
    It is suboptimal to change the array to, for example, [_**6**_ ,_**7**_ ,_**8**_ ,_**9**_ ,_**10**_] because it would take 5 operations.
    It can be shown that we cannot make the array K-increasing in less than 4 operations.
    

**Example 2:**
    
    
    **Input:** arr = [4,1,5,2,6,2], k = 2
    **Output:** 0
    **Explanation:**
    This is the same example as the one in the problem description.
    Here, for every index i where 2 <= i <= 5, arr[i-2] <=**** arr[i].
    Since the given array is already K-increasing, we do not need to perform any operations.

**Example 3:**
    
    
    **Input:** arr = [4,1,5,2,6,2], k = 3
    **Output:** 2
    **Explanation:**
    Indices 3 and 5 are the only ones not satisfying arr[i-3] <= arr[i] for 3 <= i <= 5.
    One of the ways we can make the array K-increasing is by changing arr[3] to 4 and arr[5] to 5.
    The array will now be [4,1,5,_**4**_ ,6,_**5**_].
    Note that there can be other ways to make the array K-increasing, but none of them require less than 2 operations.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i], k <= arr.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2111_minimum_operations_to_make_the_array_k_increasing/Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach1_test.py) · [`Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2111_minimum_operations_to_make_the_array_k_increasing/Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach2_test.py) · [`Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2111_minimum_operations_to_make_the_array_k_increasing/Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3_test.py)

### 🐍 Python 1: Minimum Operations to Make the Array K-Increasing — LIS-Based Sequence Transformation Optimization. — [`Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach1.py`](./Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/solutions/8157171/)_

```python
class Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach1:
    def kIncreasing(self, arr: List[int], k: int) -> int:

        n = len(arr)
        keep = 0

        for i in range(k):
            g = []
            for j in range(i, n, k):
                x = arr[j]
                idx = bisect_right(g, x)
                if idx == len(g):
                    g.append(x)
                else:
                    g[idx] = x
            keep += len(g)

        return n - keep
```

### 🐍 Python 2: Python (Simple HashMap) — [`Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach2.py`](./Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/solutions/7518000/)_

```python
class Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach2:
    def kIncreasing(self, arr, k):
        n = len(arr)

        dict1 = defaultdict(list)

        for i in range(n):
            dict1[i%k].append(arr[i])

        def function(nums):
            res = []

            for num in nums:
                idx = bisect.bisect_right(res,num)

                if idx == len(res):
                    res.append(num)
                else:
                    res[idx] = num 

            return len(nums) - len(res)


        total = 0 

        for key,val in dict1.items():
            total += function(val)

        return total
```

### 🐍 Python 3: Group-by-K + Longest Non-Decreasing Subsequence (LNDS) — [`Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3.py`](./Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We can split the array into k groups, and check the LNDS (Longest non-decreasing sequence) for each group.
The minimum number of operations for a group is the number of elements in the group minus the length of its LNDS.
**Approach**

<!-- Describe your approach to solving the problem. -->
1.For each group starting at index i (0 <= i < k), collect the subsequence arr[i], arr[i+k],...
2.For each group,  compute the LNDS using a binary search approach (`bisect_right`).
3.The number of changes needed for this group is:
   `group length - LNDS length`
4.Sum the changes needed for all `k` groups.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 $$O(n \log n)$$
We compute the LNDS for each group using binary search.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
For storing temporary LIS arrays.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/solutions/6960721/)_

```python
class Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3:
    def kIncreasing(self, arr: List[int], k: int) -> int:
        n = len(arr)
        op = 0
        # Split into k groups, and compute the number of operations for each group length. 
        for i in range(k):
            seq = []
            j = i
            while j < n:
                seq.append(arr[j])
                j += k
            #Check LNDS
            lnds = []

            for num in seq:
                idx = bisect.bisect_right(lnds, num)
                if idx == len(lnds):
                    lnds.append(num)
                else:
                    lnds[idx] = num
            op += len(seq) - len(lnds) 
        return op
```
