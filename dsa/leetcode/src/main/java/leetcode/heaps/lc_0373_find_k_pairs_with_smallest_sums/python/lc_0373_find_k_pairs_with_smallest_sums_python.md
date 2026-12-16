[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #373 — Find K Pairs with Smallest Sums (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` sorted in **non-decreasing order** and an integer `k`.

Define a pair `(u, v)` which consists of one element from the first array and one element from the second array.

Return _the_ `k` _pairs_ `(u_1, v_1), (u_2, v_2), ..., (u_k, v_k)` _with the smallest sums_.

**Example 1:**
    
    
    **Input:** nums1 = [1,7,11], nums2 = [2,4,6], k = 3
    **Output:** [[1,2],[1,4],[1,6]]
    **Explanation:** The first 3 pairs are returned from the sequence: [1,2],[1,4],[1,6],[7,2],[7,4],[11,2],[7,6],[11,4],[11,6]
    

**Example 2:**
    
    
    **Input:** nums1 = [1,1,2], nums2 = [1,2,3], k = 2
    **Output:** [[1,1],[1,1]]
    **Explanation:** The first 2 pairs are returned from the sequence: [1,1],[1,1],[1,2],[2,1],[1,2],[2,2],[1,3],[1,3],[2,3]
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `-10^9 <= nums1[i], nums2[i] <= 10^9`
  * `nums1` and `nums2` both are sorted in **non-decreasing order**.
  * `1 <= k <= 10^4`
  * `k <= nums1.length * nums2.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0373_FindKPairsWithSmallestSums_test.py`](../../../../../../test/python/heaps/lc_0373_find_k_pairs_with_smallest_sums/Solution0373_FindKPairsWithSmallestSums_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0373_FindKPairsWithSmallestSums.py`](./Solution0373_FindKPairsWithSmallestSums.py)

```python
class Solution0373_FindKPairsWithSmallestSums:
    def kSmallestPairs(self, nums1: List[int], nums2: List[int], k: int) -> List[List[int]]:
        from heapq import heappush, heappop
        m = len(nums1)
        n = len(nums2)

        ans = []
        visited = set()

        minHeap = [(nums1[0] + nums2[0], (0, 0))]
        visited.add((0, 0))

        while k > 0 and minHeap:
            val, (i, j) = heappop(minHeap)
            ans.append([nums1[i], nums2[j]])

            if i + 1 < m and (i + 1, j) not in visited:
                heappush(minHeap, (nums1[i + 1] + nums2[j], (i + 1, j)))
                visited.add((i + 1, j))

            if j + 1 < n and (i, j + 1) not in visited:
                heappush(minHeap, (nums1[i] + nums2[j + 1], (i, j + 1)))
                visited.add((i, j + 1))
            k = k - 1

        return ans
```
