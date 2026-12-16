[← Back to Stacks & Queues](../../README.md)

# 🧩 #768 — Max Chunks To Make Sorted II (Python)

## 📖 Problem Statement

You are given an integer array `arr`.

We split `arr` into some number of **chunks** (i.e., partitions), and individually sort each chunk. After concatenating them, the result should equal the sorted array.

Return _the largest number of chunks we can make to sort the array_.

**Example 1:**
    
    
    **Input:** arr = [5,4,3,2,1]
    **Output:** 1
    **Explanation:**
    Splitting into two or more chunks will not return the required result.
    For example, splitting into [5, 4], [3, 2, 1] will result in [4, 5, 1, 2, 3], which isn't sorted.
    

**Example 2:**
    
    
    **Input:** arr = [2,1,3,4,4]
    **Output:** 4
    **Explanation:**
    We can split into two chunks, such as [2, 1], [3, 4, 4].
    However, splitting into [2, 1], [3], [4], [4] is the highest number of chunks possible.
    

**Constraints:**

  * `1 <= arr.length <= 2000`
  * `0 <= arr[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0768_MaxChunksToMakeSortedIi_test.py`](../../../../../../test/python/stacks_queues/lc_0768_max_chunks_to_make_sorted_ii/Solution0768_MaxChunksToMakeSortedIi_test.py)

### 🐍 Python 1: 🚀 From Multiset Matching to a Greedy Insight | O(N log N) → O(N) | Beats 100% | C++ — [`Solution0768_MaxChunksToMakeSortedIi.py`](./Solution0768_MaxChunksToMakeSortedIi.py)

#### 📝 Explanation

**Intuition**

My first accepted solution was inspired by **Minimum Window Substring**.

Instead of thinking about chunks directly, I compared the original array with its sorted version.

For every index,

- Add the current element from `arr`.
- Remove the current element from `sorted`.

Whenever both prefixes contain exactly the same multiset of elements, the frequency difference becomes empty, meaning we've completed one valid chunk.

It works perfectly, but still requires sorting.

After staring at the problem for a while, I realized we never actually need the sorted array.

The real question is:

> **When can we safely cut the array into two chunks?**

That single observation leads to the optimal O(N) solution.

---

**Approach 1 : Multiset Matching (O(N log N))**

Suppose

We maintain the frequency difference between the current prefixes.

**i = 0**

Not balanced yet.

---

**i = 1**

Now

Difference becomes empty.

Both prefixes contain exactly the same elements.

Hence

Repeat this until the end.

---

**Can we do better?**

Sorting is the only expensive operation.

So I asked myself,

> **What property actually makes a cut valid?**

Suppose we cut here.

After sorting both chunks independently,

every element in the left chunk must still stay before every element in the right chunk.

Therefore,

That's all we need.

No sorting.
No frequency maps.

---

**Approach 2 : Left Maximum + Right Minimum (O(N))**

**Step 1**

Precompute

Example

Build

---

**Step 2**

Traverse from left while maintaining

Now every split becomes a simple comparison.

---

**Dry Run**

| Split After | leftMax | rightMin | Can Cut? |
|------------:|--------:|---------:|:--------:|
| 0 | 2 | 1 | ❌ |
| 1 | 2 | 3 | ✅ |
| 2 | 3 | 4 | ✅ |
| 3 | 4 | 4 | ✅ |

Last chunk is automatic.

Answer

---

**Why does this work?**

Suppose we split after index `i`.

If

then after sorting each chunk independently,

every element in the left chunk is still guaranteed to come before every element in the right chunk.

Therefore the two chunks are completely independent and can be sorted separately.

---

**Optimal Code**

**C++**

---

**Complexity**

**Approach 1**

- Time : **O(N log N)**
- Space : **O(N)**

---

**Approach 2**

- Time : **O(N)**
- Space : **O(N)**

---

**🌟 Takeaway**

My first instinct was to compare the array with its sorted version and balance the frequencies of both prefixes.

That already gives a correct solution.

The optimization came from changing the question entirely.

Instead of asking

> **"Do both prefixes contain the same elements?"**

I asked

> **"What condition must always hold between two adjacent chunks?"**

The answer,

removes sorting completely and leads to the elegant linear-time solution.

---
**Java**

---
**Python3**

_Explanation source: [original post](https://leetcode.com/problems/max-chunks-to-make-sorted-ii/solutions/8391890/)_

```python
class Solution0768_MaxChunksToMakeSortedIi:
    def maxChunksToSorted(self, arr: List[int]) -> int:

        n = len(arr)

        # rMin[i] = minimum element from i ... n-1
        rMin = [0] * n
        rMin[-1] = arr[-1]

        for i in range(n - 2, -1, -1):
            rMin[i] = min(rMin[i + 1], arr[i])

        leftMax = arr[0]
        chunks = 0

        # Try every possible split.
        for i in range(n - 1):
            leftMax = max(leftMax, arr[i])

            # Every element on the left is <= every element on the right.
            if leftMax <= rMin[i + 1]:
                chunks += 1

        # Last chunk.
        return chunks + 1
```
