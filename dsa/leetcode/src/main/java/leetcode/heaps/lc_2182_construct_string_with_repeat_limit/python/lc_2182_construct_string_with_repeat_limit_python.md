[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2182 — Construct String With Repeat Limit (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `repeatLimit`. Construct a new string `repeatLimitedString` using the characters of `s` such that no letter appears **more than** `repeatLimit` times **in a row**. You do **not** have to use all characters from `s`.

Return _the**lexicographically largest** _`repeatLimitedString` _possible_.

A string `a` is **lexicographically larger** than a string `b` if in the first position where `a` and `b` differ, string `a` has a letter that appears later in the alphabet than the corresponding letter in `b`. If the first `min(a.length, b.length)` characters do not differ, then the longer string is the lexicographically larger one.

**Example 1:**
    
    
    **Input:** s = "cczazcc", repeatLimit = 3
    **Output:** "zzcccac"
    **Explanation:** We use all of the characters from s to construct the repeatLimitedString "zzcccac".
    The letter 'a' appears at most 1 time in a row.
    The letter 'c' appears at most 3 times in a row.
    The letter 'z' appears at most 2 times in a row.
    Hence, no letter appears more than repeatLimit times in a row and the string is a valid repeatLimitedString.
    The string is the lexicographically largest repeatLimitedString possible so we return "zzcccac".
    Note that the string "zzcccca" is lexicographically larger but the letter 'c' appears more than 3 times in a row, so it is not a valid repeatLimitedString.
    

**Example 2:**
    
    
    **Input:** s = "aababab", repeatLimit = 2
    **Output:** "bbabaa"
    **Explanation:** We use only some of the characters from s to construct the repeatLimitedString "bbabaa". 
    The letter 'a' appears at most 2 times in a row.
    The letter 'b' appears at most 2 times in a row.
    Hence, no letter appears more than repeatLimit times in a row and the string is a valid repeatLimitedString.
    The string is the lexicographically largest repeatLimitedString possible so we return "bbabaa".
    Note that the string "bbabaaa" is lexicographically larger but the letter 'a' appears more than 2 times in a row, so it is not a valid repeatLimitedString.
    

**Constraints:**

  * `1 <= repeatLimit <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2182_ConstructStringWithRepeatLimit_Approach1_test.py`](../../../../../../test/python/heaps/lc_2182_construct_string_with_repeat_limit/Solution2182_ConstructStringWithRepeatLimit_Approach1_test.py) · [`Solution2182_ConstructStringWithRepeatLimit_Approach2_test.py`](../../../../../../test/python/heaps/lc_2182_construct_string_with_repeat_limit/Solution2182_ConstructStringWithRepeatLimit_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2182_ConstructStringWithRepeatLimit_Approach1.py`](./Solution2182_ConstructStringWithRepeatLimit_Approach1.py)

```python
class Solution2182_ConstructStringWithRepeatLimit_Approach1:
    def repeatLimitedString(self, s: str, repeatLimit: int) -> str:
        freq = [0] * 26
        for char in s:
            freq[ord(char) - ord("a")] += 1

        result = []
        current_char_index = 25  # Start from the largest character
        while current_char_index >= 0:
            if freq[current_char_index] == 0:
                current_char_index -= 1
                continue

            use = min(freq[current_char_index], repeatLimit)
            result.append(chr(current_char_index + ord("a")) * use)
            freq[current_char_index] -= use

            if freq[current_char_index] > 0:  # Need to add a smaller character
                smaller_char_index = current_char_index - 1
                while smaller_char_index >= 0 and freq[smaller_char_index] == 0:
                    smaller_char_index -= 1
                if smaller_char_index < 0:
                    break
                result.append(chr(smaller_char_index + ord("a")))
                freq[smaller_char_index] -= 1

        return "".join(result)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2182_ConstructStringWithRepeatLimit_Approach2.py`](./Solution2182_ConstructStringWithRepeatLimit_Approach2.py)

```python
class Solution2182_ConstructStringWithRepeatLimit_Approach2:
    def repeatLimitedString(self, s: str, repeatLimit: int) -> str:
        max_heap = [(-ord(c), cnt) for c, cnt in Counter(s).items()]
        heapify(max_heap)
        result = []

        while max_heap:
            char_neg, count = heappop(max_heap)
            char = chr(-char_neg)
            use = min(count, repeatLimit)
            result.append(char * use)

            if count > use and max_heap:
                next_char_neg, next_count = heappop(max_heap)
                result.append(chr(-next_char_neg))
                if next_count > 1:
                    heappush(max_heap, (next_char_neg, next_count - 1))
                heappush(max_heap, (char_neg, count - use))

        return "".join(result)
```
