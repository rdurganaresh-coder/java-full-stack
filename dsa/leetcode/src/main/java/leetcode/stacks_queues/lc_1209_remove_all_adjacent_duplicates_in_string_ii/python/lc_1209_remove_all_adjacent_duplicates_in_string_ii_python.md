[← Back to Stacks & Queues](../../README.md)

# 🧩 #1209 — Remove All Adjacent Duplicates in String II (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`, a `k` **duplicate removal** consists of choosing `k` adjacent and equal letters from `s` and removing them, causing the left and the right side of the deleted substring to concatenate together.

We repeatedly make `k` **duplicate removals** on `s` until we no longer can.

Return _the final string after all such duplicate removals have been made_. It is guaranteed that the answer is **unique**.

**Example 1:**
    
    
    **Input:** s = "abcd", k = 2
    **Output:** "abcd"
    **Explanation:** There's nothing to delete.

**Example 2:**
    
    
    **Input:** s = "deeedbbcccbdaa", k = 3
    **Output:** "aa"
    **Explanation:** First delete "eee" and "ccc", get "ddbbbdaa"
    Then delete "bbb", get "dddaa"
    Finally delete "ddd", get "aa"

**Example 3:**
    
    
    **Input:** s = "pbbcggttciiippooaais", k = 2
    **Output:** "ps"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `2 <= k <= 10^4`
  * `s` only contains lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1209_RemoveAllAdjacentDuplicatesInStringIi_test.py`](../../../../../../test/python/stacks_queues/lc_1209_remove_all_adjacent_duplicates_in_string_ii/Solution1209_RemoveAllAdjacentDuplicatesInStringIi_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1209_RemoveAllAdjacentDuplicatesInStringIi.py`](./Solution1209_RemoveAllAdjacentDuplicatesInStringIi.py)

```python
class Solution1209_RemoveAllAdjacentDuplicatesInStringIi:
    def removeDuplicates(self, s: str, k: int) -> str:
        stack = []  # [char, count]

        for c in s:
            if stack and stack[-1][0] == c:
                stack[-1][1] += 1
            else:
                stack.append([c, 1])

            if stack[-1][1] == k:
                stack.pop()

        res = ""
        for char, count in stack:
            res += char * count

        return res
```
