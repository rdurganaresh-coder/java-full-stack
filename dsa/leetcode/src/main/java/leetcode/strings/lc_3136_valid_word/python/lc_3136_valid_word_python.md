[← Back to Strings](../../README.md)

# 🧩 #3136 — Valid Word (Python)

## 📖 Problem Statement

A word is considered **valid** if:

  * It contains a **minimum** of 3 characters.
  * It contains only digits (0-9), and English letters (uppercase and lowercase).
  * It includes **at least** one **vowel**.
  * It includes **at least** one **consonant**.



You are given a string `word`.

Return `true` if `word` is valid, otherwise, return `false`.

**Notes:**

  * `'a'`, `'e'`, `'i'`, `'o'`, `'u'`, and their uppercases are **vowels**.
  * A **consonant** is an English letter that is not a vowel.



**Example 1:**

**Input:** word = "234Adas"

**Output:** true

**Explanation:**

This word satisfies the conditions.

**Example 2:**

**Input:** word = "b3"

**Output:** false

**Explanation:**

The length of this word is fewer than 3, and does not have a vowel.

**Example 3:**

**Input:** word = "a3$e"

**Output:** false

**Explanation:**

This word contains a `'$'` character and does not have a consonant.

**Constraints:**

  * `1 <= word.length <= 20`
  * `word` consists of English uppercase and lowercase letters, digits, `'@'`, `'#'`, and `'$'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3136_ValidWord_Approach1_test.py`](../../../../../../test/python/strings/lc_3136_valid_word/Solution3136_ValidWord_Approach1_test.py) · [`Solution3136_ValidWord_Approach2_test.py`](../../../../../../test/python/strings/lc_3136_valid_word/Solution3136_ValidWord_Approach2_test.py) · [`Solution3136_ValidWord_Approach3_test.py`](../../../../../../test/python/strings/lc_3136_valid_word/Solution3136_ValidWord_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3136_ValidWord_Approach1.py`](./Solution3136_ValidWord_Approach1.py)

```python
class Solution3136_ValidWord_Approach1:
    def isValid(self, word: str) -> bool:
        if len(word) < 3:
            return False

        has_vowel = False
        has_consonant = False

        for c in word:
            if c.isalpha():
                if c.lower() in "aeiou":
                    has_vowel = True
                else:
                    has_consonant = True
            elif not c.isdigit():
                return False

        return has_vowel and has_consonant
```

### 🐍 Python 2: Regular Expressions  || Beats 100% — [`Solution3136_ValidWord_Approach2.py`](./Solution3136_ValidWord_Approach2.py)

#### 📝 Explanation

Regular Expressions || NO REGEX  || INPUT VALIDATION FULL EXPLANATION || Beats 100%

The Problem asks us to $\color{PINK}\textbf{VALIDATE}$ the given string $\color{orange}\textbf{IF}$:
- It's an $\color{violet}\text{ALPHANUMERIC}.$
- Contains at least $\color{lightgreen}\text{one (1) VOWEL}$ and $\color{orange}\text{one (1) CONSONANT}$.
-  and the whole string is least $\color{cyan}\text{three (3) characters}$

**Let's examine the solution:**

Input validation is one of the $\color{violet}\text{MAIN USE CASES}$ of Regex.

$\color{cyan}\textbf{REGEX EXPLANATION}$

<div align='center'>

</div>

Many websites uses input validation, so it's no surprise JavaScript can utilize regex natively, and write in a single elegant line:

For Android and iOS:

---

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(1)~for~most~languages$

---

$\color{cyan}\textbf{NON-REGEX SOLUTION}$

>This is actually pretty straight forward, we literally just simulate exactly what the problem asks.

---

LET'S MAKE IT A ***BIT*** FASTER using BITMASKING:

---

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/valid-word/solutions/6955054/)_

```python
class Solution3136_ValidWord_Approach2:
    def isValid(self, word: str) -> bool:
        regex = r"(?i)(?=^.*[b-df-hj-np-tv-z])(?=.*[aieou])^[a-z0-9]{3,}$"
        return re.search(regex, word) is not None
```

### 🐍 Python 3: bitmask for vowel & bitset||beats 100% — [`Solution3136_ValidWord_Approach3.py`](./Solution3136_ValidWord_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's good to know that 'a'=97 & 'A'=65 in the ascii code.
Consider the mask for vowels=`1|(1<<('e'-'a'))|(1<<('o'-'a'))|(1<<('i'-'a'))|(1<<('u'-'a')) `

Both C++  & Python codes ae made.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary]
1. let `n=|word|`
2. if n<3an early stop returns 0
3. Set an array `unsigned char v[2]={0}` for reducing number of branches in the following loop
4. Let the mask for vowels=`1|(1<<('e'-'a'))|(1<<('o'-'a'))|(1<<('i'-'a'))|(1<<('u'-'a')) ` be given
5. Proceed the loop:

6. return `v[0]>0 && v[1]>0`
7. A variant is to declare `v` as `bitset<2>` which is also provided
8. Python does not have bitset, so use bitmask to finish the job. Its elapsed time is also 0ms

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code| C++ 0ms**

**Python code |0ms**

_Explanation source: [original post](https://leetcode.com/problems/valid-word/solutions/6959558/)_

```python
class Solution3136_ValidWord_Approach3:
    def isValid(self, word: str) -> bool:
        n=len(word)
        if n<3: return False
        vowels=1|(1<<(ord('e')-97))|(1<<(ord('o')-97))|(1<<(ord('i')-97))|(1<<(ord('u')-97))
        v=0
        for c in word:
            if  not (c.isalpha() or c.isdigit()): return False
            if c.isalpha():
                i=ord(c)-97 if ord(c)>=97 else ord(c)-65
                v|=(1<<((vowels>>i)&1))
        return v==3
```
