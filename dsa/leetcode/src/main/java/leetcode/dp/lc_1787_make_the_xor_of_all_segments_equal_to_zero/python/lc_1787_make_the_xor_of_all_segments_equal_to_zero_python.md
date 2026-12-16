[← Back to Dynamic Programming](../../README.md)

# 🧩 #1787 — Make the XOR of All Segments Equal to Zero (Python)

## 📖 Problem Statement

You are given an array `nums`​​​ and an integer `k`​​​​​. The XOR of a segment `[left, right]` where `left <= right` is the `XOR` of all the elements with indices between `left` and `right`, inclusive: `nums[left] XOR nums[left+1] XOR ... XOR nums[right]`.

Return _the minimum number of elements to change in the array_ such that the `XOR` of all segments of size `k`​​​​​​ is equal to zero.

**Example 1:**
    
    
    **Input:** nums = [1,2,0,3,0], k = 1
    **Output:** 3
    **Explanation:** Modify the array from [_**1**_ ,_**2**_ ,0,_**3**_ ,0] to from [_**0**_ ,_**0**_ ,0,_**0**_ ,0].
    

**Example 2:**
    
    
    **Input:** nums = [3,4,5,2,1,7,3,4,7], k = 3
    **Output:** 3
    **Explanation:** Modify the array from [3,4,**_5_** ,**_2_** ,**_1_** ,7,3,4,7] to [3,4,**_7_** ,**_3_** ,**_4_** ,7,3,4,7].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,4,1,2,5,1,2,6], k = 3
    **Output:** 3
    **Explanation:** Modify the array from [1,2,**_4,_** 1,2,**_5_** ,1,2,**_6_**] to [1,2,**_3_** ,1,2,**_3_** ,1,2,**_3_**].

**Constraints:**

  * `1 <= k <= nums.length <= 2000`
  * `​​​​​​0 <= nums[i] < 2^10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1_test.py`](../../../../../../test/python/dp/lc_1787_make_the_xor_of_all_segments_equal_to_zero/Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1_test.py) · [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2_test.py`](../../../../../../test/python/dp/lc_1787_make_the_xor_of_all_segments_equal_to_zero/Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2_test.py)

### 🐍 Python 1: Make the XOR of All Segments Equal to Zero. — [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1.py`](./Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/solutions/8132789/)_

```python
class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1:
    def minChanges(self, nums: List[int], k: int) -> int:
        freq = defaultdict(lambda: defaultdict(int))
        for i, x in enumerate(nums): freq[i%k][x] += 1 # freq by row

        n = 1 << 10
        dp = [0] + [-inf]*(n-1)
        for i in range(k): 
            mx = max(dp)
            tmp = [0]*n
            for x, c in enumerate(dp): 
                for xx, cc in freq[i].items(): 
                    tmp[x^xx] = max(tmp[x^xx], c + cc, mx)
            dp = tmp 
        return len(nums) - dp[0]
```

### 🐍 Python 2: 1787. Make the XOR of All Segments Equal to Zero — [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2.py`](./Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/solutions/6281954/)_

```python
from collections import defaultdict, Counter

class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2:
    def minChanges(self, nums, k):
        MASK_LIMIT = 1 << 10

        occurrences = defaultdict(Counter)
        for idx, num in enumerate(nums):
            occurrences[idx % k][num] += 1

        table = [[0] * MASK_LIMIT for _ in range(k + 1)]
        for i in range(1, MASK_LIMIT):
            table[0][i] = -float('inf')

        for i in range(1, k + 1):
            row_max = max(table[i - 1])

            for j in range(MASK_LIMIT):
                for bit in occurrences[i - 1]:
                    table[i][j] = max(table[i][j], row_max, table[i - 1][j ^ bit] + occurrences[i - 1][bit])

        return len(nums) - table[k][0]
```
