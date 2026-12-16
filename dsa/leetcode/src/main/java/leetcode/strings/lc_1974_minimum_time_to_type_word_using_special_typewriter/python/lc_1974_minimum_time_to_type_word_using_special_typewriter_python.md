[← Back to Strings](../../README.md)

# 🧩 #1974 — Minimum Time to Type Word Using Special Typewriter (Python)

## 📖 Problem Statement

There is a special typewriter with lowercase English letters `'a'` to `'z'` arranged in a **circle** with a **pointer**. A character can **only** be typed if the pointer is pointing to that character. The pointer is **initially** pointing to the character `'a'`.

![](../java/images/lc_1974_minimum_time_to_type_word_using_special_typewriter_img1.jpg)

Each second, you may perform one of the following operations:

  * Move the pointer one character **counterclockwise** or **clockwise**.
  * Type the character the pointer is **currently** on.



Given a string `word`, return the**minimum** number of seconds to type out the characters in `word`.

**Example 1:**
    
    
    **Input:** word = "abc"
    **Output:** 5
    **Explanation:** The characters are printed as follows:
    - Type the character 'a' in 1 second since the pointer is initially on 'a'.
    - Move the pointer clockwise to 'b' in 1 second.
    - Type the character 'b' in 1 second.
    - Move the pointer clockwise to 'c' in 1 second.
    - Type the character 'c' in 1 second.
    

**Example 2:**
    
    
    **Input:** word = "bza"
    **Output:** 7
    **Explanation:** The characters are printed as follows:
    - Move the pointer clockwise to 'b' in 1 second.
    - Type the character 'b' in 1 second.
    - Move the pointer counterclockwise to 'z' in 2 seconds.
    - Type the character 'z' in 1 second.
    - Move the pointer clockwise to 'a' in 1 second.
    - Type the character 'a' in 1 second.
    

**Example 3:**
    
    
    **Input:** word = "zjpc"
    **Output:** 34
    **Explanation:**
    The characters are printed as follows:
    - Move the pointer counterclockwise to 'z' in 1 second.
    - Type the character 'z' in 1 second.
    - Move the pointer clockwise to 'j' in 10 seconds.
    - Type the character 'j' in 1 second.
    - Move the pointer clockwise to 'p' in 6 seconds.
    - Type the character 'p' in 1 second.
    - Move the pointer counterclockwise to 'c' in 13 seconds.
    - Type the character 'c' in 1 second.
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1_test.py`](../../../../../../test/python/strings/lc_1974_minimum_time_to_type_word_using_special_typewriter/Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1_test.py) · [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2_test.py`](../../../../../../test/python/strings/lc_1974_minimum_time_to_type_word_using_special_typewriter/Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2_test.py)

### 🐍 Python 1: ✅Easiest Solution || Beats 100% || All Languages — [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1.py`](./Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1.py)

#### 📝 Explanation

**Intuition**

The idea is to move a pointer ('a') on a circular keyboard (26 letters) to type the given word. Since the keyboard is circular, we calculate the shortest distance in both clockwise and counterclockwise directions and take the minimum. Each move costs time, plus one extra second for typing the letter.
**Approach**

1. Start at 'a' and initialize answer = 0.
2. For each character in word:
    · Compute the clockwise and counterclockwise distances.
    · Take the minimum of the two.
· Add 1 for typing the letter.
· Update the pointer to the current character.
3. Return the total time.
**Complexity**

- Time complexity: O(N) (where N is the length of word, as we iterate once).

- Space complexity: O(1) (only a few variables are used, no extra space).

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/solutions/6599331/)_

```python
class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach1:
    def minTimeToType(self, word: str) -> int:
        answer = 0
        pointer = 'a'

        for char in word:
            clockwise = abs(ord(char) - ord(pointer))
            counterclockwise = 26 - clockwise
            answer += min(clockwise, counterclockwise) + 1
            pointer = char

        return answer
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2.py`](./Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2.py)

```python
class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2:
    def minTimeToType(self, word: str) -> int:

        t, pos = 0, "a"
        for  w in word:
            dist = abs(ord(w) - ord(pos))
            t += min(dist, 26 - dist) + 1
            pos = w
        return t
```
