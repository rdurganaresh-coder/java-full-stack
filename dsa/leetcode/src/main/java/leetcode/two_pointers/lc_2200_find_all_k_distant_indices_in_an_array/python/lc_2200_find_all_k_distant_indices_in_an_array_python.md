[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2200 — Find All K-Distant Indices in an Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and two integers `key` and `k`. A **k-distant index** is an index `i` of `nums` for which there exists at least one index `j` such that `|i - j| <= k` and `nums[j] == key`.

Return _a list of all k-distant indices sorted in**increasing order**_.

**Example 1:**
    
    
    **Input:** nums = [3,4,9,1,3,9,5], key = 9, k = 1
    **Output:** [1,2,3,4,5,6]
    **Explanation:** Here, nums[2] == key and nums[5] == key.
    - For index 0, |0 - 2| > k and |0 - 5| > k, so there is no j where |0 - j| <= k and nums[j] == key. Thus, 0 is not a k-distant index.
    - For index 1, |1 - 2| <= k and nums[2] == key, so 1 is a k-distant index.
    - For index 2, |2 - 2| <= k and nums[2] == key, so 2 is a k-distant index.
    - For index 3, |3 - 2| <= k and nums[2] == key, so 3 is a k-distant index.
    - For index 4, |4 - 5| <= k and nums[5] == key, so 4 is a k-distant index.
    - For index 5, |5 - 5| <= k and nums[5] == key, so 5 is a k-distant index.
    - For index 6, |6 - 5| <= k and nums[5] == key, so 6 is a k-distant index.
    Thus, we return [1,2,3,4,5,6] which is sorted in increasing order. 
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2], key = 2, k = 2
    **Output:** [0,1,2,3,4]
    **Explanation:** For all indices i in nums, there exists some index j such that |i - j| <= k and nums[j] == key, so every index is a k-distant index. 
    Hence, we return [0,1,2,3,4].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `key` is an integer from the array `nums`.
  * `1 <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2200_FindAllKDistantIndicesInAnArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/Solution2200_FindAllKDistantIndicesInAnArray_Approach1_test.py) · [`Solution2200_FindAllKDistantIndicesInAnArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/Solution2200_FindAllKDistantIndicesInAnArray_Approach2_test.py) · [`Solution2200_FindAllKDistantIndicesInAnArray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/Solution2200_FindAllKDistantIndicesInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2200_FindAllKDistantIndicesInAnArray_Approach1.py`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach1.py)

```python
class Solution2200_FindAllKDistantIndicesInAnArray_Approach1:
    def findKDistantIndices(
        self, nums: List[int], key: int, k: int
    ) -> List[int]:
        res = []
        n = len(nums)
        # traverse number pairs
        for i in range(n):
            for j in range(n):
                if nums[j] == key and abs(i - j) <= k:
                    res.append(i)
                    break  # early termination to prevent duplicate addition
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2200_FindAllKDistantIndicesInAnArray_Approach2.py`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach2.py)

```python
class Solution2200_FindAllKDistantIndicesInAnArray_Approach2:
    def findKDistantIndices(
        self, nums: List[int], key: int, k: int
    ) -> List[int]:
        res = []
        r = 0  # unjudged minimum index
        n = len(nums)
        for j in range(n):
            if nums[j] == key:
                l = max(r, j - k)
                r = min(n - 1, j + k) + 1
                for i in range(l, r):
                    res.append(i)
        return res
```

### 🐍 Python 3: 2-pointer vs Line sweep||C++ Py3 beats 100% — [`Solution2200_FindAllKDistantIndicesInAnArray_Approach3.py`](./Solution2200_FindAllKDistantIndicesInAnArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
2 pointers are used to solve this question in quick.
C++ & Python code are made.

2nd approach is to use line sweep which is also fast.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitles if necessary]
1. let `n=|nums|`
2. let the vector be given `ans` as the returning answer.
3. Proceed the following trasversal

4. Python code is also made in the similar way
5. The outer loop is to use enumerate-for loop; the inner loop is to use the while-loop
6. 2nd approach is to use the line sweep which is also fast.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
line sweep: $O(n+m)$ where $m=\max(nums)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(1)$
line sweep: $O(m)$
**Code|C++ 0ms**

**Python code|0ms**

**C++ line sweep|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-all-k-distant-indices-in-an-array/solutions/6878142/)_

```python
class Solution2200_FindAllKDistantIndicesInAnArray_Approach3:
    def findKDistantIndices(self, nums: List[int], key: int, k: int) -> List[int]:
        n=len(nums)
        ans=[]
        j=0
        for i, x in enumerate(nums):
            if x==key:
                up=min(n-1, i+k)
                j=max(j, i-k)
                while j<=up:
                    ans.append(j)
                    j+=1
        return ans
```
