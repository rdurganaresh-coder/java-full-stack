[← Back to Strings](../../README.md)

# 🧩 #2828 — Check if a String Is an Acronym of Words (Python)

## 📖 Problem Statement

Given an array of strings `words` and a string `s`, determine if `s` is an **acronym** of words.

The string `s` is considered an acronym of `words` if it can be formed by concatenating the **first** character of each string in `words` **in order**. For example, `"ab"` can be formed from `["apple", "banana"]`, but it can't be formed from `["bear", "aardvark"]`.

Return `true` _if_`s` _is an acronym of_`words` _, and_`false` _otherwise._

**Example 1:**
    
    
    **Input:** words = ["alice","bob","charlie"], s = "abc"
    **Output:** true
    **Explanation:** The first character in the words "alice", "bob", and "charlie" are 'a', 'b', and 'c', respectively. Hence, s = "abc" is the acronym. 
    

**Example 2:**
    
    
    **Input:** words = ["an","apple"], s = "a"
    **Output:** false
    **Explanation:** The first character in the words "an" and "apple" are 'a' and 'a', respectively. 
    The acronym formed by concatenating these characters is "aa". 
    Hence, s = "a" is not the acronym.
    

**Example 3:**
    
    
    **Input:** words = ["never","gonna","give","up","on","you"], s = "ngguoy"
    **Output:** true
    **Explanation:** By concatenating the first character of the words in the array, we get the string "ngguoy". 
    Hence, s = "ngguoy" is the acronym.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 10`
  * `1 <= s.length <= 100`
  * `words[i]` and `s` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1_test.py`](../../../../../../test/python/strings/lc_2828_check_if_a_string_is_an_acronym_of_words/Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1_test.py) · [`Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach2_test.py`](../../../../../../test/python/strings/lc_2828_check_if_a_string_is_an_acronym_of_words/Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach2_test.py)

### 🐍 Python 1: 🌟 Simplest Solution Python3 💯🔥 — [`Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1.py`](./Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1.py)

#### 📝 Explanation

**Approach**

First IF CONDITION is for we need to check is that length of the list and string is equal.

Then i loop to words and then i check the first letter in that word and firt letter in string is equal or not, then if it wrong then return FALSE otherwise it will loop to next like that easy-peasy if you don't get this code just write in book and go with the loop then you will get it.

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/solutions/6299339/)_

```python
class Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1:
    def isAcronym(self, words: List[str], s: str) -> bool:
        if len(s) != len(words):
            return False
        for i in range(len(words)):
            if words[i][0] != s[i]:
                return False
        return True
```

### 🐍 Python 2: Python code | Beats 100% | Simple approach — [`Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach2.py`](./Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- Loop through each word in the list
- add the first letter to separate column
- compare and return the boolean values

**Complexity**

- Time complexity: 0ms - Beats 100%

- Space complexity: Beats 87%

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/solutions/7095848/)_

```python
class Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach2:
    def isAcronym(self, words: List[str], s: str) -> bool:
        s1 = ""
        for word in words:
            s1 += word[0]
        return True if s1 == s else False
```
