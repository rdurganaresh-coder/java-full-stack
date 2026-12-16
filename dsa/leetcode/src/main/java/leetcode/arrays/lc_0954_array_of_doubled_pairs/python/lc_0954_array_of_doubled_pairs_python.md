[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #954 — Array of Doubled Pairs (Python)

## 📖 Problem Statement

Given an integer array of even length `arr`, return `true` _if it is possible to reorder_`arr` _such that_`arr[2 * i + 1] = 2 * arr[2 * i]`_for every_`0 <= i < len(arr) / 2` _, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** arr = [3,1,3,6]
    **Output:** false
    

**Example 2:**
    
    
    **Input:** arr = [2,1,2,6]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [4,-2,2,-4]
    **Output:** true
    **Explanation:** We can take two groups, [-2,-4] and [2,4] to form [-2,-4,2,4] or [2,4,-2,-4].
    

**Constraints:**

  * `2 <= arr.length <= 3 * 10^4`
  * `arr.length` is even.
  * `-10^5 <= arr[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0954_ArrayOfDoubledPairs_Approach1_test.py`](../../../../../../test/python/arrays/lc_0954_array_of_doubled_pairs/Solution0954_ArrayOfDoubledPairs_Approach1_test.py) · [`Solution0954_ArrayOfDoubledPairs_Approach2_test.py`](../../../../../../test/python/arrays/lc_0954_array_of_doubled_pairs/Solution0954_ArrayOfDoubledPairs_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0954_ArrayOfDoubledPairs_Approach1.py`](./Solution0954_ArrayOfDoubledPairs_Approach1.py)

```python
class Solution0954_ArrayOfDoubledPairs_Approach1(object):
    def canReorderDoubled(self, A):
        count = collections.Counter(A)
        for x in sorted(A, key = abs):
            if count[x] == 0: continue
            if count[2*x] == 0: return False
            count[x] -= 1
            count[2*x] -= 1

        return True
```

### 🐍 Python 2: python3 — [`Solution0954_ArrayOfDoubledPairs_Approach2.py`](./Solution0954_ArrayOfDoubledPairs_Approach2.py)

```python
class Solution0954_ArrayOfDoubledPairs_Approach2:
    def canReorderDoubled(self, arr: List[int]) -> bool:
        freq = {}
        for i in arr:
            freq[i] = freq.get(i, 0) + 1

        arr.sort(key=lambda x: abs(x))
        for val in arr:
            if freq[val] == 0:
                continue
            target = val * 2
            if target in freq and freq[target] > 0:
                freq[val] -= 1
                freq[target] -= 1
            else:
                return False
        return True
```
