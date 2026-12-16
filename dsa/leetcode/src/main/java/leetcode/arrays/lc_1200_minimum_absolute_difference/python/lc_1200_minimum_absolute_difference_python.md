[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1200 — Minimum Absolute Difference (Python)

## 📖 Problem Statement

Given an array of **distinct** integers `arr`, find all pairs of elements with the minimum absolute difference of any two elements.

Return a list of pairs in ascending order(with respect to pairs), each pair `[a, b]` follows

  * `a, b` are from `arr`
  * `a < b`
  * `b - a` equals to the minimum absolute difference of any two elements in `arr`



**Example 1:**
    
    
    **Input:** arr = [4,2,1,3]
    **Output:** [[1,2],[2,3],[3,4]]
    **Explanation:** The minimum absolute difference is 1. List all pairs with difference equal to 1 in ascending order.

**Example 2:**
    
    
    **Input:** arr = [1,3,6,10,15]
    **Output:** [[1,3]]
    

**Example 3:**
    
    
    **Input:** arr = [3,8,-10,23,19,-4,-14,27]
    **Output:** [[-14,-10],[19,23],[23,27]]
    

**Constraints:**

  * `2 <= arr.length <= 10^5`
  * `-10^6 <= arr[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1200_MinimumAbsoluteDifference_Approach1_test.py`](../../../../../../test/python/arrays/lc_1200_minimum_absolute_difference/Solution1200_MinimumAbsoluteDifference_Approach1_test.py) · [`Solution1200_MinimumAbsoluteDifference_Approach2_test.py`](../../../../../../test/python/arrays/lc_1200_minimum_absolute_difference/Solution1200_MinimumAbsoluteDifference_Approach2_test.py) · [`Solution1200_MinimumAbsoluteDifference_Approach3_test.py`](../../../../../../test/python/arrays/lc_1200_minimum_absolute_difference/Solution1200_MinimumAbsoluteDifference_Approach3_test.py)

### 🐍 Python 1: Simple Sort 🦉 — [`Solution1200_MinimumAbsoluteDifference_Approach1.py`](./Solution1200_MinimumAbsoluteDifference_Approach1.py)

#### 📝 Explanation

**Key Observation**

An optimal pair would always be an adjacent pair of values in the sorted array.
To solve the problem, we would simply sort the array and check every consecutive pair of values.

**Tip**

***Most of the time, if sorting the input does not complicate the problem, it's a good idea to sort it, see if that helps, and continue from there.***

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference/solutions/7524904/)_

```python
class Solution1200_MinimumAbsoluteDifference_Approach1:
    def minimumAbsDifference(self, arr: List[int]):
        arr.sort()
        min_diff = min(b - a for a, b in zip(arr, arr[1:]))
        return [[a, b] for a, b in zip(arr, arr[1:]) if b - a == min_diff]
```

### 🐍 Python 2: Counting/Radix sort vs sort|Beats 100% — [`Solution1200_MinimumAbsoluteDifference_Approach2.py`](./Solution1200_MinimumAbsoluteDifference_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Look the constraints
> 2 <= arr.length <= 10^5
-10^6 <= arr[i] <= 10^6

The proper implementation of counting sort is faster than using `std::sort`.
For comparion, a simple approach using `std::sort` is also done & very easy. Implementation C++, Python

Thanks to @Sergei & @Jordinario, look the description more carefully to find the key sentence
>Given an array of distinct integers arr

A bitset instead of freq array is sufficent for the counting sort

A specialized radix sort has the elapsed time 0ms &  beats 100%
**Approach**

<!-- Describe your approach to solving the problem. -->
Let's focus on the part of counting sort
1. Set `int freq[N]` as global variable for the memory need where `N=2e6+1`
2. let `n=|arr|`
3. `a` is the underline C-array for `arr`
4. Use `minmax_element(a, a+n)` to get min, max of `arr` or `a`
5. set `bias=minX, range=maxX-minX+1`
6. Clear `freq` what is need; not the whole array
7. Count `freq[a[i]-bias]++` for i=0,..,(n-1)
8. Set `minD=1e9, prevX=-1e9`
9. Proceed the nested loop as follows:

10. 1 loop finishes the job:

11. Revise the counting sort version by using bitset
12. Add a Python code in 3 lines
13. Thanks to @Sergei mentioning the radix sort. Redesign the radix sort which runs in exactly 2 rounds with 2048 buckets.
14. Apply the radix sort to the underline C-array for `arr` which reaches 0ms
15. Add 3rd version for counting sort which uses 1 less loop.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Counting sort: $O(n+range)$ where range=$\max(arr)-\min(arr)+1$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Counting sort: $O(range)$
**Code|Counting sort 8ms->5ms**

**Simple sort |C++ 15ms |Py3 47ms**

**3rd version of counting sort**

**Radix sort|0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference/solutions/7525007/)_

```python
class Solution1200_MinimumAbsoluteDifference_Approach2:
    def minimumAbsDifference(self, arr: List[int]) -> List[List[int]]:
        arr.sort()
        minD=min(y-x for x, y in pairwise(arr))
        return [ [x, y] for x, y in pairwise(arr) if y-x==minD]
```

### 🐍 Python 3: Optimized Sorting Approach with Simulation | O(NlogN) | O(1) — [`Solution1200_MinimumAbsoluteDifference_Approach3.py`](./Solution1200_MinimumAbsoluteDifference_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve this, we use an **Optimized Sorting Approach**.
Since we need the minimum difference between any two elements, the optimal strategy relies on the fact that the smallest difference always occurs between **adjacent elements in a sorted array**.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the array `arr` in ascending order.
2. Initialize `min_diff` to infinity.
3. Iterate through the sorted array to find the minimum difference between adjacent elements` arr[i+1] - arr[i]`.
4. Clear the result list if a smaller difference is found, or append to the list if the same minimum difference is found.

**Complexity**

- Time complexity:  $O(N \log N)$ due to sorting. The pass to collect pairs is linear $O(N)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$ ignoring the output list (or $O(\log N)$ for sorting stack)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference/solutions/7525170/)_

```python
class Solution1200_MinimumAbsoluteDifference_Approach3:
    def minimumAbsDifference(self, arr: List[int]) -> List[List[int]]:
        arr.sort()
        min_diff = float('inf')
        result = []

        for i in range(len(arr) - 1):
            curr_diff = arr[i+1] - arr[i]
            if curr_diff < min_diff:
                min_diff = curr_diff
                result = [[arr[i], arr[i+1]]]
            elif curr_diff == min_diff:
                result.append([arr[i], arr[i+1]])

        return result
```
