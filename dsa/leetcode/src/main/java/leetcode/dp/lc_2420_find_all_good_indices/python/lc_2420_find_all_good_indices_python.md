[← Back to Dynamic Programming](../../README.md)

# 🧩 #2420 — Find All Good Indices (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n` and a positive integer `k`.

We call an index `i` in the range `k <= i < n - k` **good** if the following conditions are satisfied:

  * The `k` elements that are just **before** the index `i` are in **non-increasing** order.
  * The `k` elements that are just **after** the index `i` are in **non-decreasing** order.



Return _an array of all good indices sorted in**increasing** order_.

**Example 1:**
    
    
    **Input:** nums = [2,1,1,1,3,4,1], k = 2
    **Output:** [2,3]
    **Explanation:** There are two good indices in the array:
    - Index 2. The subarray [2,1] is in non-increasing order, and the subarray [1,3] is in non-decreasing order.
    - Index 3. The subarray [1,1] is in non-increasing order, and the subarray [3,4] is in non-decreasing order.
    Note that the index 4 is not good because [4,1] is not non-decreasing.

**Example 2:**
    
    
    **Input:** nums = [2,1,1,2], k = 2
    **Output:** []
    **Explanation:** There are no good indices in this array.
    

**Constraints:**

  * `n == nums.length`
  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= k <= n / 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2420_FindAllGoodIndices_test.py`](../../../../../../test/python/dp/lc_2420_find_all_good_indices/Solution2420_FindAllGoodIndices_test.py)

### 🐍 Python 1: ✅ Three Simple Lines of Code — [`Solution2420_FindAllGoodIndices.py`](./Solution2420_FindAllGoodIndices.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/find-all-good-indices/solutions/7216895/)_

```python
class Solution2420_FindAllGoodIndices:
    def goodIndices(self, a: List[int], k: int) -> List[int]:
        f = lambda a:[*accumulate(pairwise(a),lambda q,p:1+q*ge(*p),initial=1)]
        b,w = f(a),f(a[::-1])[::-1]
        return [i for i in range(1,len(a)-1) if b[i-1]>=k<=w[i+1]]
```
