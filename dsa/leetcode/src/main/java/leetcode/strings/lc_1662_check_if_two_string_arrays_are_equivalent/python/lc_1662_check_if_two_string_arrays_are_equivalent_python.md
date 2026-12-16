[← Back to Strings](../../README.md)

# 🧩 #1662 — Check If Two String Arrays are Equivalent (Python)

## 📖 Problem Statement

Given two string arrays `word1` and `word2`, return __`true` _if the two arrays**represent** the same string, and _`false` _otherwise._

A string is **represented** by an array if the array elements concatenated **in order** forms the string.

**Example 1:**
    
    
    **Input:** word1 = ["ab", "c"], word2 = ["a", "bc"]
    **Output:** true
    **Explanation:**
    word1 represents string "ab" + "c" -> "abc"
    word2 represents string "a" + "bc" -> "abc"
    The strings are the same, so return true.

**Example 2:**
    
    
    **Input:** word1 = ["a", "cb"], word2 = ["ab", "c"]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** word1  = ["abc", "d", "defg"], word2 = ["abcddefg"]
    **Output:** true
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 10^3`
  * `1 <= word1[i].length, word2[i].length <= 10^3`
  * `1 <= sum(word1[i].length), sum(word2[i].length) <= 10^3`
  * `word1[i]` and `word2[i]` consist of lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1_test.py`](../../../../../../test/python/strings/lc_1662_check_if_two_string_arrays_are_equivalent/Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1_test.py) · [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2_test.py`](../../../../../../test/python/strings/lc_1662_check_if_two_string_arrays_are_equivalent/Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2_test.py) · [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3_test.py`](../../../../../../test/python/strings/lc_1662_check_if_two_string_arrays_are_equivalent/Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1.py`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1.py)

```python
class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1:
    def arrayStringsAreEqual(self, word1: List[str], word2: List[str]) -> bool:
        return ''.join(word1) == ''.join(word2)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2.py`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2.py)

```python
class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2:
    def arrayStringsAreEqual(self, word1: List[str], word2: List[str]) -> bool:
        list1 = []
        list2 = []
        for s in word1:
            for c in s:
                list1.append(c)
        for s in word2:
            for c in s:
                list2.append(c)
        if len(list1) != len(list2):
            return False
        for i in range(len(list1)):
            if list1[i] != list2[i]:
                return False
        return True
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3.py`](./Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3.py)

```python
class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3:
    def arrayStringsAreEqual(self, word1: List[str], word2: List[str]) -> bool:
        string_index = 0
        character_index = 0
        word2_len = len(word2)
        words2_len_list = [len(s) for s in word2]

        for s in word1:
            for c in s:
                if string_index >= word2_len or c != word2[string_index][character_index]:
                    return False
                character_index += 1
                if character_index == words2_len_list[string_index]:
                    string_index += 1
                    character_index = 0

        return string_index == word2_len
```
