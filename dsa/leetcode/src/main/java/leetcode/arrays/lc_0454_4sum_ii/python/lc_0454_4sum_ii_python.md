[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #454 — 4Sum II (Python)

## 📖 Problem Statement

Given four integer arrays `nums1`, `nums2`, `nums3`, and `nums4` all of length `n`, return the number of tuples `(i, j, k, l)` such that:

  * `0 <= i, j, k, l < n`
  * `nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0`



**Example 1:**
    
    
    **Input:** nums1 = [1,2], nums2 = [-2,-1], nums3 = [-1,2], nums4 = [0,2]
    **Output:** 2
    **Explanation:**
    The two tuples are:
    1. (0, 0, 0, 1) -> nums1[0] + nums2[0] + nums3[0] + nums4[1] = 1 + (-2) + (-1) + 2 = 0
    2. (1, 1, 0, 0) -> nums1[1] + nums2[1] + nums3[0] + nums4[0] = 2 + (-1) + (-1) + 0 = 0
    

**Example 2:**
    
    
    **Input:** nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
    **Output:** 1
    

**Constraints:**

  * `n == nums1.length`
  * `n == nums2.length`
  * `n == nums3.length`
  * `n == nums4.length`
  * `1 <= n <= 200`
  * `-2^28 <= nums1[i], nums2[i], nums3[i], nums4[i] <= 2^28`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0454_Problem4sumIi_test.py`](../../../../../../test/python/arrays/lc_0454_4sum_ii/Solution0454_Problem4sumIi_test.py)

### 🐍 Python 1: ✅ Two Simple Lines of Code — [`Solution0454_Problem4sumIi.py`](./Solution0454_Problem4sumIi.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1**

Time complexity: $$O(n^2)$$. Space complexity: $$O(n)$$.

[Ref](https://leetcode.com/problems/4sum-ii/solutions/93917/easy-2-lines-o-n-2-python)

**Code #2**

Time complexity: $$O(n^2)$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/4sum-ii/solutions/6713875/)_

```python
class Solution0454_Problem4sumIi:
    def fourSumCount(self, a: List[int], b: List[int], w: List[int], o: List[int]) -> int:
        z = Counter(v+u for v in a for u in b)
        return sum(z[-p-q] for p in w for q in o)
```
