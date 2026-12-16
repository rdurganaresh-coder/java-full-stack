[← Back to Strings](../../README.md)

# 🧩 #2405 — Optimal Partition of String (Python)

## 📖 Problem Statement

Given a string `s`, partition the string into one or more **substrings** such that the characters in each substring are **unique**. That is, no letter appears in a single substring more than **once**.

Return _the**minimum** number of substrings in such a partition._

Note that each character should belong to exactly one substring in a partition.

**Example 1:**
    
    
    **Input:** s = "abacaba"
    **Output:** 4
    **Explanation:**
    Two possible partitions are ("a","ba","cab","a") and ("ab","a","ca","ba").
    It can be shown that 4 is the minimum number of substrings needed.
    

**Example 2:**
    
    
    **Input:** s = "ssssss"
    **Output:** 6
    **Explanation:** The only valid partition is ("s","s","s","s","s","s").
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only English lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2405_OptimalPartitionOfString_test.py`](../../../../../../test/python/strings/lc_2405_optimal_partition_of_string/Solution2405_OptimalPartitionOfString_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution2405_OptimalPartitionOfString.py`](./Solution2405_OptimalPartitionOfString.py)

```python
class Solution2405_OptimalPartitionOfString:
    def partitionString(self, s: str) -> int:
        c=0
        res=set()
        for i in s:
            if i in res:
                c=c+1
                res=set()
            res.add(i)
        return c+1
```
