[← Back to Dynamic Programming](../../README.md)

# 🧩 #1653 — Minimum Deletions to Make String Balanced (Python)

## 📖 Problem Statement

You are given a string `s` consisting only of characters `'a'` and `'b'`​​​​.

You can delete any number of characters in `s` to make `s` **balanced**. `s` is **balanced** if there is no pair of indices `(i,j)` such that `i < j` and `s[i] = 'b'` and `s[j]= 'a'`.

Return _the**minimum** number of deletions needed to make _`s` _**balanced**_.

**Example 1:**
    
    
    **Input:** s = "aababbab"
    **Output:** 2
    **Explanation:** You can either:
    Delete the characters at 0-indexed positions 2 and 6 ("aa _b_ abb _a_ b" -> "aaabbb"), or
    Delete the characters at 0-indexed positions 3 and 6 ("aab _a_ bb _a_ b" -> "aabbbb").
    

**Example 2:**
    
    
    **Input:** s = "bbaaaaabb"
    **Output:** 2
    **Explanation:** The only solution is to delete the first two characters.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is `'a'` or `'b'`​​.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1_test.py`](../../../../../../test/python/dp/lc_1653_minimum_deletions_to_make_string_balanced/Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1_test.py) · [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2_test.py`](../../../../../../test/python/dp/lc_1653_minimum_deletions_to_make_string_balanced/Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2_test.py) · [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3_test.py`](../../../../../../test/python/dp/lc_1653_minimum_deletions_to_make_string_balanced/Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1.py`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1.py)

```python
class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach1:
    def minimumDeletions(self, s: str) -> int:
        n = len(s)
        count_a = [0] * n
        count_b = [0] * n
        b_count = 0

        # First pass: compute count_b which stores the number of
        # 'b' characters to the left of the current position.
        for i in range(n):
            count_b[i] = b_count
            if s[i] == "b":
                b_count += 1

        a_count = 0
        # Second pass: compute count_a which stores the number of
        # 'a' characters to the right of the current position
        for i in range(n - 1, -1, -1):
            count_a[i] = a_count
            if s[i] == "a":
                a_count += 1

        min_deletions = n
        # Third pass: iterate through the string to find the minimum deletions
        for i in range(n):
            min_deletions = min(min_deletions, count_a[i] + count_b[i])
        return min_deletions
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2.py`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2.py)

```python
class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach2:
    def minimumDeletions(self, s: str) -> int:
        n = len(s)
        count_a = [0] * n
        a_count = 0

        # First pass: compute count_a which stores the number of
        # 'a' characters to the right of the current position
        for i in range(n - 1, -1, -1):
            count_a[i] = a_count
            if s[i] == "a":
                a_count += 1

        min_deletions = n
        b_count = 0
        # Second pass: compute minimum deletions on the fly
        for i in range(n):
            min_deletions = min(count_a[i] + b_count, min_deletions)
            if s[i] == "b":
                b_count += 1

        return min_deletions
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3.py`](./Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3.py)

```python
class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3:
    def minimumDeletions(self, s: str) -> int:
        n = len(s)
        a_count = sum(1 for ch in s if ch == "a")

        b_count = 0
        min_deletions = n

        # Second pass: iterate through the string to compute minimum deletions
        for ch in s:
            if ch == "a":
                a_count -= 1
            min_deletions = min(min_deletions, a_count + b_count)
            if ch == "b":
                b_count += 1

        return min_deletions
```
