[← Back to Strings](../../README.md)

# 🧩 #1324 — Print Words Vertically (Python)

## 📖 Problem Statement

Given a string `s`. Return all the words vertically in the same order in which they appear in `s`.  
Words are returned as a list of strings, complete with spaces when is necessary. (Trailing spaces are not allowed).  
Each word would be put on only one column and that in one column there will be only one word.

**Example 1:**
    
    

    **Input:** s = "HOW ARE YOU"

    **Output:** ["HAY","ORO","WEU"]

    **Explanation:** Each word is printed vertically. 

     "HAY"

     "ORO"

     "WEU"

    

**Example 2:**
    
    

    **Input:** s = "TO BE OR NOT TO BE"

    **Output:** ["TBONTB","OEROOE","   T"]

    **Explanation:** Trailing spaces is not allowed. 

    "TBONTB"

    "OEROOE"

    "   T"

    

**Example 3:**
    
    

    **Input:** s = "CONTEST IS COMING"

    **Output:** ["CIC","OSO","N M","T I","E N","S G","T"]

    

**Constraints:**

  * `1 <= s.length <= 200`
  * `s` contains only upper case English letters.
  * It's guaranteed that there is only one space between 2 words.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1324_PrintWordsVertically_Approach1_test.py`](../../../../../../test/python/strings/lc_1324_print_words_vertically/Solution1324_PrintWordsVertically_Approach1_test.py) · [`Solution1324_PrintWordsVertically_Approach2_test.py`](../../../../../../test/python/strings/lc_1324_print_words_vertically/Solution1324_PrintWordsVertically_Approach2_test.py)

### 🐍 Python 1: EASY | PYTHON — [`Solution1324_PrintWordsVertically_Approach1.py`](./Solution1324_PrintWordsVertically_Approach1.py)

#### 📝 Explanation

**PLEASE UPVOTE IF YOU LIKE IT !**

**Intuition**

The problem asks us to print words vertically such that letters of each word align in columns. The main challenge lies in managing unequal word lengths and removing trailing spaces from the result.

**Approach**

1. **Split the string:** Use `split()` to divide the sentence into individual words.
2. **Find the longest word:** The number of vertical lines equals the length of the longest word.
3. **Iterate character-wise:** For each character index `i`, build a string using the `i`th character of each word.
4. **Handle missing characters:** If a word doesn’t have a character at position `i`, append a space instead.
5. **Trim trailing spaces:** Use `rstrip()` to remove any unnecessary spaces at the end of each vertical word.
6. **Store results:** Append each processed vertical string into a result list.

**Complexity**

- **Time Complexity:** O(n * m) , where `n` is the number of words and `m` is the length of the longest word. Each character of every word may be checked once.
- **Space Complexity:** O(n * m)  due to the output list storing the transformed vertical strings.

_Explanation source: [original post](https://leetcode.com/problems/print-words-vertically/solutions/7306641/)_

```python
from typing import List

class Solution1324_PrintWordsVertically_Approach1:
    def printVertically(self, s: str) -> List[str]:
        words = s.split()
        res = []

        # Find the length of the longest word
        max_len = max(len(word) for word in words)

        # Build each vertical word
        for i in range(max_len):
            curr_word = ""
            for word in words:
                if i < len(word):
                    curr_word += word[i]
                else:
                    curr_word += " "
            res.append(curr_word.rstrip())  # remove trailing spaces

        return res
```

### 🐍 Python 2: problem explanation with detailed solution - [CPP / java / py] — [`Solution1324_PrintWordsVertically_Approach2.py`](./Solution1324_PrintWordsVertically_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given a string of words separated by single spaces. We need to print the words vertically, where each vertical line is constructed by picking the i-th character from each word and aligning them top-to-bottom.

For example, from "`HOW ARE YOU`", we want:

- We split the sentence into words.

- We find the longest word length to know how many vertical lines we need.

- Then for each index i from 0 to max_word_length, we build a string by taking the i-th character of each word (or space if the word is too short).

- We remove trailing spaces from each vertical line before adding it to the result.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use stringstream to split the input sentence into individual words.

2. Keep track of the maximum length of any word.

3. For each character index up to the max word length:

    - Construct the vertical word by taking that character from each word.

    - Add spaces for words shorter than the current index.

    - Trim trailing spaces from the constructed string.

Append to result.
**Complexity**

- Time complexity:$$O(n * m)$$ where n is the number of words and m is the max word length.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n * m)$$ for storing the output and intermediate words.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/print-words-vertically/solutions/6645791/)_

```python
class Solution1324_PrintWordsVertically_Approach2:
    def printVertically(self, s: str) -> List[str]:
        words = s.split()
        max_len = max(len(word) for word in words)
        result = []

        for i in range(max_len):
            vertical = ''
            for word in words:
                if i < len(word):
                    vertical += word[i]
                else:
                    vertical += ' '
            # Trim trailing spaces
            result.append(vertical.rstrip())
        return result
```
