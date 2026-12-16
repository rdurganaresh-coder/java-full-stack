[← Back to Stacks & Queues](../../README.md)

# 🧩 #2000 — Reverse Prefix of Word (Python)

## 📖 Problem Statement

Given a **0-indexed** string `word` and a character `ch`, **reverse** the segment of `word` that starts at index `0` and ends at the index of the **first occurrence** of `ch` (**inclusive**). If the character `ch` does not exist in `word`, do nothing.

  * For example, if `word = "abcdefd"` and `ch = "d"`, then you should **reverse** the segment that starts at `0` and ends at `3` (**inclusive**). The resulting string will be `"_dcba_ efd"`.



Return _the resulting string_.

**Example 1:**
    
    
    **Input:** word = "_abcd_ efd", ch = "d"
    **Output:** "_dcba_ efd"
    **Explanation:** The first occurrence of "d" is at index 3. 
    Reverse the part of word from 0 to 3 (inclusive), the resulting string is "dcbaefd".
    

**Example 2:**
    
    
    **Input:** word = "_xyxz_ xe", ch = "z"
    **Output:** "_zxyx_ xe"
    **Explanation:** The first and only occurrence of "z" is at index 3.
    Reverse the part of word from 0 to 3 (inclusive), the resulting string is "zxyxxe".
    

**Example 3:**
    
    
    **Input:** word = "abcd", ch = "z"
    **Output:** "abcd"
    **Explanation:** "z" does not exist in word.
    You should not do any reverse operation, the resulting string is "abcd".
    

**Constraints:**

  * `1 <= word.length <= 250`
  * `word` consists of lowercase English letters.
  * `ch` is a lowercase English letter.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2000_ReversePrefixOfWord_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2000_reverse_prefix_of_word/Solution2000_ReversePrefixOfWord_Approach1_test.py) · [`Solution2000_ReversePrefixOfWord_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2000_reverse_prefix_of_word/Solution2000_ReversePrefixOfWord_Approach2_test.py) · [`Solution2000_ReversePrefixOfWord_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2000_reverse_prefix_of_word/Solution2000_ReversePrefixOfWord_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2000_ReversePrefixOfWord_Approach1.py`](./Solution2000_ReversePrefixOfWord_Approach1.py)

```python
class Solution2000_ReversePrefixOfWord_Approach1:
    def reversePrefix(self, word: str, ch: str) -> str:
        stack = []
        result = []

        index = 0
        while index < len(word):
            stack.append(word[index])
            # Found ch
            if word[index] == ch:
                # Add characters through ch to the result in reverse order
                while stack:
                    result.append(stack.pop())
                index += 1
                # Add the rest of the characters to result
                while index < len(word):
                    result.append(word[index])
                    index += 1
                return ''.join(result)
            index += 1

        return word
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2000_ReversePrefixOfWord_Approach2.py`](./Solution2000_ReversePrefixOfWord_Approach2.py)

```python
class Solution2000_ReversePrefixOfWord_Approach2:
    def reversePrefix(self, word: str, ch: str) -> str:
        ch_index = word.find(ch)
        if (ch_index == -1):
            return word

        result = ""

        for i in range(0, len(word)):
            # Add characters through ch to the result in reverse order
            if (i <= ch_index):
                result += word[ch_index - i]
            # Add the rest of the characters to result
            else:
                result += word[i]

        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2000_ReversePrefixOfWord_Approach3.py`](./Solution2000_ReversePrefixOfWord_Approach3.py)

```python
class Solution2000_ReversePrefixOfWord_Approach3:
    def reversePrefix(self, word: str, ch: str) -> str:
        # Add characters to the result in the original order
        result = list(word)
        left = 0

        for right in range(len(word)):
            # We found ch - reverse characters up to ch by swapping
            if result[right] == ch:
                while left < right:
                    result[right], result[left] = result[left], result[right]
                    left += 1
                    right -= 1
                return "".join(result)
        return word
```
