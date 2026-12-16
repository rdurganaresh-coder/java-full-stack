[← Back to Strings](../../README.md)

# 🧩 #2490 — Circular Sentence (Python)

## 📖 Problem Statement

A **sentence** is a list of words that are separated by a**single** space with no leading or trailing spaces.

  * For example, `"Hello World"`, `"HELLO"`, `"hello world hello world"` are all sentences.



Words consist of **only** uppercase and lowercase English letters. Uppercase and lowercase English letters are considered different.

A sentence is **circular** if:

  * The last character of each word in the sentence is equal to the first character of its next word.
  * The last character of the last word is equal to the first character of the first word.



For example, `"leetcode exercises sound delightful"`, `"eetcode"`, `"leetcode eats soul" `are all circular sentences. However, `"Leetcode is cool"`, `"happy Leetcode"`, `"Leetcode"` and `"I like Leetcode"` are **not** circular sentences.

Given a string `sentence`, return `true` _if it is circular_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** sentence = "leetcode exercises sound delightful"
    **Output:** true
    **Explanation:** The words in sentence are ["leetcode", "exercises", "sound", "delightful"].
    - leetcod _e_ 's last character is equal to _e_ xercises's first character.
    - exercise _s_ 's last character is equal to _s_ ound's first character.
    - soun _d_ 's last character is equal to _d_ elightful's first character.
    - delightfu _l_ 's last character is equal to _l_ eetcode's first character.
    The sentence is circular.

**Example 2:**
    
    
    **Input:** sentence = "eetcode"
    **Output:** true
    **Explanation:** The words in sentence are ["eetcode"].
    - eetcod _e_ 's last character is equal to _e_ etcode's first character.
    The sentence is circular.

**Example 3:**
    
    
    **Input:** sentence = "Leetcode is cool"
    **Output:** false
    **Explanation:** The words in sentence are ["Leetcode", "is", "cool"].
    - Leetcod _e_ 's last character is **not** equal to _i_ s's first character.
    The sentence is **not** circular.

**Constraints:**

  * `1 <= sentence.length <= 500`
  * `sentence` consist of only lowercase and uppercase English letters and spaces.
  * The words in `sentence` are separated by a single space.
  * There are no leading or trailing spaces.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2490_CircularSentence_Approach1_test.py`](../../../../../../test/python/strings/lc_2490_circular_sentence/Solution2490_CircularSentence_Approach1_test.py) · [`Solution2490_CircularSentence_Approach2_test.py`](../../../../../../test/python/strings/lc_2490_circular_sentence/Solution2490_CircularSentence_Approach2_test.py) · [`Solution2490_CircularSentence_Approach3_test.py`](../../../../../../test/python/strings/lc_2490_circular_sentence/Solution2490_CircularSentence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2490_CircularSentence_Approach1.py`](./Solution2490_CircularSentence_Approach1.py)

```python
class Solution2490_CircularSentence_Approach1:
    def isCircularSentence(self, sentence: str) -> bool:
        # Use the split function to store the words in a list.
        words = sentence.split(" ")
        n = len(words)

        # Start comparing from the last character of the last word.
        last = words[n - 1][-1]

        for i in range(n):
            # If this character is not equal to the first character of current word, return
            # false.
            if words[i][0] != last:
                return False
            last = words[i][-1]

        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2490_CircularSentence_Approach2.py`](./Solution2490_CircularSentence_Approach2.py)

```python
class Solution2490_CircularSentence_Approach2:
    def isCircularSentence(self, sentence: str) -> bool:
        for i in range(len(sentence)):
            if sentence[i] == " " and sentence[i - 1] != sentence[i + 1]:
                return False
        return sentence[0] == sentence[len(sentence) - 1]
```

### 🐍 Python 3: 2490. Circular Sentence, Time complexity: O(len(words)), Space complexity: O(N) — [`Solution2490_CircularSentence_Approach3.py`](./Solution2490_CircularSentence_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(len(words))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/circular-sentence/solutions/6172413/)_

```python
class Solution2490_CircularSentence_Approach3:
    def isCircularSentence(self, sentence):
        words = sentence.split(' ')
        len_words = len(words)
        i = len_words - 2
        while (i >= -1):
            if (words[i+1][0] != words[i][-1]):
                return False
            i -= 1

        return True
```
