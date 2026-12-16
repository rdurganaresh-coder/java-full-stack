[← Back to Strings](../../README.md)

# 🧩 #2423 — Remove Letter To Equalize Frequency (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `word`, consisting of lowercase English letters. You need to select **one** index and **remove** the letter at that index from `word` so that the **frequency** of every letter present in `word` is equal.

Return __`true` _if it is possible to remove one letter so that the frequency of all letters in_`word` _are equal, and_`false` _otherwise_.

**Note:**

  * The **frequency** of a letter `x` is the number of times it occurs in the string.
  * You **must** remove exactly one letter and cannot choose to do nothing.



**Example 1:**
    
    
    **Input:** word = "abcc"
    **Output:** true
    **Explanation:** Select index 3 and delete it: word becomes "abc" and each character has a frequency of 1.
    

**Example 2:**
    
    
    **Input:** word = "aazz"
    **Output:** false
    **Explanation:** We must delete a character, so either the frequency of "a" is 1 and the frequency of "z" is 2, or vice versa. It is impossible to make all present letters have equal frequency.
    

**Constraints:**

  * `2 <= word.length <= 100`
  * `word` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2423_RemoveLetterToEqualizeFrequency_Approach1_test.py`](../../../../../../test/python/strings/lc_2423_remove_letter_to_equalize_frequency/Solution2423_RemoveLetterToEqualizeFrequency_Approach1_test.py) · [`Solution2423_RemoveLetterToEqualizeFrequency_Approach2_test.py`](../../../../../../test/python/strings/lc_2423_remove_letter_to_equalize_frequency/Solution2423_RemoveLetterToEqualizeFrequency_Approach2_test.py)

### 🐍 Python 1: best solution using hashmap — [`Solution2423_RemoveLetterToEqualizeFrequency_Approach1.py`](./Solution2423_RemoveLetterToEqualizeFrequency_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity:O(N*N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/remove-letter-to-equalize-frequency/solutions/6214018/)_

```python
class Solution2423_RemoveLetterToEqualizeFrequency_Approach1:
    def equalFrequency(self, word: str) -> bool:
        d = {}
        for i in word:
            if i in d:
                d[i] += 1
            else:
                d[i] = 1
        for char in list(d.keys()):
            d[char] -= 1
            if d[char] == 0:
                del d[char]
            if len(set(d.values())) == 1:
                return True
            if char in d:
                d[char] += 1
            else:
                d[char] = 1
        return False
```

### 🐍 Python 2: 🌟 Simplest Solution Python3 💯🔥 — [`Solution2423_RemoveLetterToEqualizeFrequency_Approach2.py`](./Solution2423_RemoveLetterToEqualizeFrequency_Approach2.py)

#### 📝 Explanation

**Step 1**

Use Counter and store every frequency of the values in freq

**Step 2**

Iterating to the freq list with range, then decrease one in the current element then check len of set equals to one, if current element is zero then check len of set equals to two, Then i increase the current element

_Explanation source: [original post](https://leetcode.com/problems/remove-letter-to-equalize-frequency/solutions/6430517/)_

```python
class Solution2423_RemoveLetterToEqualizeFrequency_Approach2:
    def equalFrequency(self, word: str) -> bool:
        c = Counter(word)
        freq = [v for v in c.values()]
        for i in range(len(freq)):
            freq[i] -= 1
            if len(set(freq)) == 1:
                return True
            if freq[i] == 0:
                if len(set(freq)) == 2:
                    return True
            freq[i] += 1
        return False
```
