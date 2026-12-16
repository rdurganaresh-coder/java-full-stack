[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1054 — Distant Barcodes (Python)

## 📖 Problem Statement

In a warehouse, there is a row of barcodes, where the `i^th` barcode is `barcodes[i]`.

Rearrange the barcodes so that no two adjacent barcodes are equal. You may return any answer, and it is guaranteed an answer exists.

**Example 1:**
    
    
    **Input:** barcodes = [1,1,1,2,2,2]
    **Output:** [2,1,2,1,2,1]
    

**Example 2:**
    
    
    **Input:** barcodes = [1,1,1,1,2,2,3,3]
    **Output:** [1,3,1,3,1,2,1,2]
    

**Constraints:**

  * `1 <= barcodes.length <= 10000`
  * `1 <= barcodes[i] <= 10000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1054_DistantBarcodes_test.py`](../../../../../../test/python/heaps/lc_1054_distant_barcodes/Solution1054_DistantBarcodes_test.py)

### 🐍 Python 1: 34 ms Beats 52.84% || with INDIAN tAdka || [CPP / Java / py]  -code — [`Solution1054_DistantBarcodes.py`](./Solution1054_DistantBarcodes.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine you're sorting boxes in a warehouse. Each box has a barcode, and you must arrange them so that no two identical barcodes are placed next to each other. The trick is to **start placing the barcodes with the highest frequency first, and keep them as far apart as possible.**

If we always place the most frequent barcode in the next available **spot** (skipping one index to leave room between same items), and if we run out of space, we start from index 1.

This way, the most frequent elements are spaced out first, which ensures no adjacent duplicates.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Count frequencies using a hash map.

2. Push barcodes into a max-heap based on their frequency.

3. Place barcodes in the result array at every second index (i = 0, 2, 4, ...).

4. If even indices are full, continue at odd indices (i = 1, 3, ...).

5. Return the result.

---

**Complexity**

- Time complexity: $$O(N log K)$$ where N is the number of barcodes and K is the number of unique barcodes.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(N + K)$$ for the result array, heap, and map.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Indian tAdka :)**

So bhai, ek godown mein barcodes pade hain (jaise box ke upar chipka hota hai number). Tumhe unko is tarah se arrange karna hai ki koi bhi 2 same barcode wale boxes side by side na ho.

Agar ek barcode zyada baar repeat ho raha hai, toh usko pehle use karna hai — sabse zyada quantity wale box ko sabse door door rakhna hai.

Hum kya karenge:

1. Sab barcode ke counts ginte hai (frequency).

2. Fir unko max-heap (priority queue) mein daalte hai, taaki humesha sabse zyada wala milta rahe.

3. Array ke har doosre index (0, 2, 4...) mein fill karenge.

4. Agar even index khatam ho gaya, toh odd (1,3,...) se bharna shuru.

_Explanation source: [original post](https://leetcode.com/problems/distant-barcodes/solutions/6954453/)_

```python
from collections import Counter
import heapq

class Solution1054_DistantBarcodes:
    def rearrangeBarcodes(self, barcodes):
        freq = Counter(barcodes)

        # Max heap (negative frequency)
        pq = [(-cnt, num) for num, cnt in freq.items()]
        heapq.heapify(pq)

        res = [0] * len(barcodes)
        i = 0

        while pq:
            cnt, num = heapq.heappop(pq)
            for _ in range(-cnt):
                if i >= len(barcodes):
                    i = 1
                res[i] = num
                i += 2

        return res
```
