[← Back to Dynamic Programming](../../README.md)

# 🧩 #718 — Maximum Length of Repeated Subarray (Python)

## 📖 Problem Statement

Given two integer arrays `nums1` and `nums2`, return _the maximum length of a subarray that appears in**both** arrays_.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
    **Output:** 3
    **Explanation:** The repeated subarray with maximum length is [3,2,1].
    

**Example 2:**
    
    
    **Input:** nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
    **Output:** 5
    **Explanation:** The repeated subarray with maximum length is [0,0,0,0,0].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach1_test.py`](../../../../../../test/python/dp/lc_0718_maximum_length_of_repeated_subarray/Solution0718_MaximumLengthOfRepeatedSubarray_Approach1_test.py) · [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach2_test.py`](../../../../../../test/python/dp/lc_0718_maximum_length_of_repeated_subarray/Solution0718_MaximumLengthOfRepeatedSubarray_Approach2_test.py) · [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach3_test.py`](../../../../../../test/python/dp/lc_0718_maximum_length_of_repeated_subarray/Solution0718_MaximumLengthOfRepeatedSubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach1.py`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach1.py)

```python
class Solution0718_MaximumLengthOfRepeatedSubarray_Approach1(object):
    def findLength(self, A, B):
        ans = 0
        Bstarts = collections.defaultdict(list)
        for j, y in enumerate(B):
            Bstarts[y].append(j)

        for i, x in enumerate(A):
            for j in Bstarts[x]:
                k = 0
                while i + k < len(A) and j + k < len(B) and A[i + k] == B[j + k]:
                    k += 1
                ans = max(ans, k)
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach2.py`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach2.py)

```python
class Solution0718_MaximumLengthOfRepeatedSubarray_Approach2(object):
    def findLength(self, A, B):
        def check(length):
            seen = set(tuple(A[i:i+length]) 
                       for i in range(len(A) - length + 1))
            return any(tuple(B[j:j+length]) in seen 
                       for j in range(len(B) - length + 1))

        lo, hi = 0, min(len(A), len(B)) + 1
        while lo < hi:
            mi = (lo + hi) // 2
            if check(mi):
                lo = mi + 1
            else:
                hi = mi
        return lo - 1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0718_MaximumLengthOfRepeatedSubarray_Approach3.py`](./Solution0718_MaximumLengthOfRepeatedSubarray_Approach3.py)

```python
class Solution0718_MaximumLengthOfRepeatedSubarray_Approach3(object):
    def findLength(self, A, B):
        memo = [[0] * (len(B) + 1) for _ in range(len(A) + 1)]
        for i in range(len(A) - 1, -1, -1):
            for j in range(len(B) - 1, -1, -1):
                if A[i] == B[j]:
                    memo[i][j] = memo[i + 1][j + 1] + 1
        return max(max(row) for row in memo)
```
