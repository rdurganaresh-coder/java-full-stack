[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #561 — Array Partition (Python)

## 📖 Problem Statement

Given an integer array `nums` of `2n` integers, group these integers into `n` pairs `(a_1, b_1), (a_2, b_2), ..., (a_n, b_n)` such that the sum of `min(a_i, b_i)` for all `i` is **maximized**. Return _the maximized sum_.

**Example 1:**
    
    
    **Input:** nums = [1,4,3,2]
    **Output:** 4
    **Explanation:** All possible pairings (ignoring the ordering of elements) are:
    1. (1, 4), (2, 3) -> min(1, 4) + min(2, 3) = 1 + 2 = 3
    2. (1, 3), (2, 4) -> min(1, 3) + min(2, 4) = 1 + 2 = 3
    3. (1, 2), (3, 4) -> min(1, 2) + min(3, 4) = 1 + 3 = 4
    So the maximum possible sum is 4.

**Example 2:**
    
    
    **Input:** nums = [6,2,6,5,1,2]
    **Output:** 9
    **Explanation:** The optimal pairing is (2, 1), (2, 5), (6, 6). min(2, 1) + min(2, 5) + min(6, 6) = 1 + 2 + 6 = 9.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `nums.length == 2 * n`
  * `-10^4 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0561_ArrayPartition_Approach1_test.py`](../../../../../../test/python/arrays/lc_0561_array_partition/Solution0561_ArrayPartition_Approach1_test.py) · [`Solution0561_ArrayPartition_Approach2_test.py`](../../../../../../test/python/arrays/lc_0561_array_partition/Solution0561_ArrayPartition_Approach2_test.py)

### 🐍 Python 1: ✅✅ Most easy and intuitive solution you will find !!  — [`Solution0561_ArrayPartition_Approach1.py`](./Solution0561_ArrayPartition_Approach1.py)

#### 📝 Explanation

**Intuition**

If we want the sum of minimums to be as large as possible, we should avoid pairing a tiny number with a giant one. Sorting keeps things fair and prevents small numbers from getting bullied by big ones 🙂.

**Approach**

1. First, sort the array so everything is in order.
2. Once sorted, the best pairs are simply the neighbors.
3. In each pair, the smaller value sits at the even index, so we just grab those and add them up. No drama, no overthinking ✔️.

**Complexity**

- Time complexity: **O(n log n)**
Sorting does the heavy lifting in O(n log n)

- Space complexity: **O(1)**
The algorithm runs in O(1) extra space since everything happens in place, nice and tidy ✅.

_Explanation source: [original post](https://leetcode.com/problems/array-partition/solutions/7418331/)_

```python
class Solution0561_ArrayPartition_Approach1:
    def arrayPairSum(self, nums: List[int]) -> int:
        nums.sort()
        res = 0
        for i in range(0,len(nums),2):
            res += nums[i]
        return res
```

### 🐍 Python 2: ❤ Easy, Fast & Understandable Python Solution — [`Solution0561_ArrayPartition_Approach2.py`](./Solution0561_ArrayPartition_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks to pair up numbers in the array such that we maximize the sum of the minimums in each pair. By sorting the array, we ensure that we pair the smallest numbers together, which inherently maximizes our sum when we take the first number from each pair.

**Approach**

1. Sort the array in ascending order so that the smallest numbers are at the beginning.

2. Iterate through the sorted array by steps of 2, adding the first element of each pair to our sum because these are the minimum values of the pairs we can make.

**Complexity**

- Time complexity: O(NLogN)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/array-partition/solutions/6422030/)_

```python
class Solution0561_ArrayPartition_Approach2:
    def arrayPairSum(self, nums: List[int]) -> int:
        nums.sort()
        totalsum=0
        l = len(nums)
        for i in range(0,l,2):
            totalsum += nums[i]
        return totalsum
```
