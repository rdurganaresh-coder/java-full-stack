[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2404 — Most Frequent Even Element (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the most frequent even element_.

If there is a tie, return the **smallest** one. If there is no such element, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [0,1,2,2,4,4,1]
    **Output:** 2
    **Explanation:**
    The even elements are 0, 2, and 4. Of these, 2 and 4 appear the most.
    We return the smallest one, which is 2.

**Example 2:**
    
    
    **Input:** nums = [4,4,4,9,2,4]
    **Output:** 4
    **Explanation:** 4 is the even element appears the most.
    

**Example 3:**
    
    
    **Input:** nums = [29,47,21,41,13,37,25,7]
    **Output:** -1
    **Explanation:** There is no even element.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2404_MostFrequentEvenElement_test.py`](../../../../../../test/python/arrays/lc_2404_most_frequent_even_element/Solution2404_MostFrequentEvenElement_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2404_MostFrequentEvenElement.py`](./Solution2404_MostFrequentEvenElement.py)

```python
from collections import Counter

class Solution2404_MostFrequentEvenElement:
    def mostFrequentEven(self, nums: list[int]) -> int:
        freq = Counter(x for x in nums if x % 2 == 0)
        if not freq:
            return -1
        m = max(freq.values())
        res = min(x for x, v in freq.items() if v == m)
        return res
```
