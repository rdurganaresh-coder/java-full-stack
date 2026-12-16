[← Back to Binary Search](../../README.md)

# 🧩 #668 — Kth Smallest Number in Multiplication Table (Python)

## 📖 Problem Statement

Nearly everyone has used the [Multiplication Table](https://en.wikipedia.org/wiki/Multiplication_table). The multiplication table of size `m x n` is an integer matrix `mat` where `mat[i][j] == i * j` (**1-indexed**).

Given three integers `m`, `n`, and `k`, return _the_`k^th` _smallest element in the_`m x n` _multiplication table_.

**Example 1:**

![](../java/images/lc_0668_kth_smallest_number_in_multiplication_table_img1.jpg)
    
    
    **Input:** m = 3, n = 3, k = 5
    **Output:** 3
    **Explanation:** The 5^th smallest number is 3.
    

**Example 2:**

![](../java/images/lc_0668_kth_smallest_number_in_multiplication_table_img2.jpg)
    
    
    **Input:** m = 2, n = 3, k = 6
    **Output:** 6
    **Explanation:** The 6^th smallest number is 6.
    

**Constraints:**

  * `1 <= m, n <= 3 * 10^4`
  * `1 <= k <= m * n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/Solution0668_KthSmallestNumberInMultiplicationTable_Approach1_test.py) · [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/Solution0668_KthSmallestNumberInMultiplicationTable_Approach2_test.py) · [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/Solution0668_KthSmallestNumberInMultiplicationTable_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach1.py`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach1.py)

```python
class Solution0668_KthSmallestNumberInMultiplicationTable_Approach1(object):
    def findKthNumber(self, m, n, k):
        table = [i*j for i in range(1, m+1) for j in range(1, n+1)]
        table.sort()
        return table[k-1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach2.py`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach2.py)

```python
class Solution0668_KthSmallestNumberInMultiplicationTable_Approach2(object):
    def findKthNumber(self, m, n, k):
        heap = [(i, i) for i in range(1, m+1)]
        heapq.heapify(heap)

        for _ in xrange(k):
            val, root = heapq.heappop(heap)
            nxt = val + root
            if nxt <= root * n:
                heapq.heappush(heap, (nxt, root))

        return val
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach3.py`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach3.py)

```python
class Solution0668_KthSmallestNumberInMultiplicationTable_Approach3(object):
    def findKthNumber(self, m, n, k):
        def enough(x):
            count = 0
            for i in xrange(1, m+1):
                count += min(x // i, n)
            return count >= k

        lo, hi = 1, m * n
        while lo < hi:
            mi = (lo + hi) / 2
            if not enough(mi):
                lo = mi + 1
            else:
                hi = mi
        return lo
```
