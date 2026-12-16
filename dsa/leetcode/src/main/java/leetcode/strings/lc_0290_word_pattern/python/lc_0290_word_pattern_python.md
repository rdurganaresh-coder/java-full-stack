[← Back to Strings](../../README.md)

# 🧩 #290 — Word Pattern (Python)

## 📖 Problem Statement

Given a `pattern` and a string `s`, find if `s` follows the same pattern.

Here **follow** means a full match, such that there is a bijection between a letter in `pattern` and a **non-empty** word in `s`. Specifically:

  * Each letter in `pattern` maps to **exactly** one unique word in `s`.
  * Each unique word in `s` maps to **exactly** one letter in `pattern`.
  * No two letters map to the same word, and no two words map to the same letter.



**Example 1:**

**Input:** pattern = "abba", s = "dog cat cat dog"

**Output:** true

**Explanation:**

The bijection can be established as:

  * `'a'` maps to `"dog"`.
  * `'b'` maps to `"cat"`.



**Example 2:**

**Input:** pattern = "abba", s = "dog cat cat fish"

**Output:** false

**Example 3:**

**Input:** pattern = "aaaa", s = "dog cat cat dog"

**Output:** false

**Constraints:**

  * `1 <= pattern.length <= 300`
  * `pattern` contains only lower-case English letters.
  * `1 <= s.length <= 3000`
  * `s` contains only lowercase English letters and spaces `' '`.
  * `s` **does not contain** any leading or trailing spaces.
  * All the words in `s` are separated by a **single space**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0290_WordPattern_Approach1_test.py`](../../../../../../test/python/strings/lc_0290_word_pattern/Solution0290_WordPattern_Approach1_test.py) · [`Solution0290_WordPattern_Approach2_test.py`](../../../../../../test/python/strings/lc_0290_word_pattern/Solution0290_WordPattern_Approach2_test.py) · [`Solution0290_WordPattern_Approach3_test.py`](../../../../../../test/python/strings/lc_0290_word_pattern/Solution0290_WordPattern_Approach3_test.py)

### 🐍 Python 1: Python 3    ||    2 lines, w/ explanation    ||     T/S:  99%  /  84% — [`Solution0290_WordPattern_Approach1.py`](./Solution0290_WordPattern_Approach1.py)

#### 📝 Explanation

A *bijection* is both *onto* and *one-to-one*. The figure below illustrates:
-

These conditions for bijectivity are satisfied if and only if the following condition is true:
- *The count of domain elements (orange dots), the count of range elements (green dots) and the count of distinct mappings (arrows) are all equal.*

We can count the first two using `len(set())` and the third one by `len(set(zip_longest()))`.

[https://leetcode.com/problems/word-pattern/submissions/1960377510/](https://leetcode.com/problems/word-pattern/submissions/1960377510/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/word-pattern/solutions/2977027/)_

```python
class Solution0290_WordPattern_Approach1:
    def wordPattern(self, pattern: str, s: str) -> bool:

        s = s.split()

        return (len(set(pattern)) ==
                len(set(s)) ==
                len(set(zip_longest(pattern,s))))
```

### 🐍 Python 2: 【Video】No need for two hashmap. One hashmap solution! — [`Solution0290_WordPattern_Approach2.py`](./Solution0290_WordPattern_Approach2.py)

#### 📝 Explanation

**Intuition**

Using hashmap to keep pairs from pattern and s.

---

**Solution Video Link**

**[⭐️ 290. Word Pattern video is available from here](https://youtu.be/YsRiS4xqUso)**

Thank you for your support!

---

**Approach**

I think many people would intuitively think that they need to keep pairs of patterns and words, so in this case, using a hashmap is the simplest way to solve it.

We take one character from pattern and one word from s one by one. In the end,

We have this hashmap and it turns out a is linked to dog and b is linked to cat, that's why return `true`. This is a main strategy.

---

But there are many cases where the algorithm doesn't work.

In this case, when we reach `c` and `cat`, this pair is new, so the algorithm thinks this is unique combination.

In the end, it will work as all pairs are different pairs and return `true`. That is completely wrong.

**Why this happened?**

That's because `b` and `c` are pointing to `cat`. From this case, **we should check not only from pattern to s but also from s to pattern.**

The simplest way is to have two hashmap.

When we found c and cat,

We know that cat is already linked to b, so c can't be linked to cat, that's why we can return false.

---

You can implement this logic, but my solution goes one step further — what if we could only use one hashmap?

In this case, we will add both pattern-s and s-pattern combinations.

When we found b from pattern and c from s, another problem arises. If we keep `b:c` combination, we already have `b key` in hashmap, so the algorithm thinks b is already linked to a, b can't be linked to c, that's why we should return false.

But that is wrong answer.

**Why this happend?**

That's because we can't tell where b in hashmap is coming from. that `b` is acually coming from s(= one of words), current b is coming from pattern(one of characters). so that is true case.

**How can we avoid that trouble?**

My idea is to create unique keys.

For example,

so, now we can tell where b is coming from. In the end hashmap is like

All keys are unique, so we can return true in this case.

---
⭐️ Another word question

**[⭐️ 58. Length of Last Word video is available from here](https://youtu.be/8f0TlWnaWLQ)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Bonus**

I don't explain this. This is for your learning.

---

Thank you for reading my post.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/word-pattern/solutions/7313887/)_

```python
class Solution0290_WordPattern_Approach2:
    def wordPattern(self, pattern: str, s: str) -> bool:
        words = s.split(" ")
        if len(pattern) != len(words):
            return False

        seen = {}

        for p, w in zip(pattern, words):
            key_p = ("p", p)
            key_w = ("w", w)

            if key_p in seen and seen[key_p] != w:
                return False
            if key_w in seen and seen[key_w] != p:
                return False

            seen[key_p] = w
            seen[key_w] = p

        return True
```

### 🐍 Python 3: simple solution — [`Solution0290_WordPattern_Approach3.py`](./Solution0290_WordPattern_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to determine if a pattern string follows the same structure as a sequence of space-separated words in a given string s.

Each character in the pattern should uniquely map to a word in s. If a character is repeated in the pattern, it must map to the same word each time. Also, no two different characters can map to the same word

**Approach**

<!-- Describe your approach to solving the problem. -->
Split the input string s by spaces to extract individual words.

 we will Use a hash map to store the mapping from pattern characters to words.

we have to ensure no two characters map to the same word.

Iterate through the pattern and words simultaneously

here we do have two conditions possible:-
---

----
If the current character is already mapped:

Check if the mapped word matches the current word. If not, return false.

---
If the character is not yet mapped:

Check if the current word is already used. If yes, return false.

Otherwise, map the character to the word and mark the word as used.

If all checks pass, return true.
**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/word-pattern/solutions/7150954/)_

```python
class Solution0290_WordPattern_Approach3:
    def wordPattern(self, pattern: str, s: str) -> bool:
        words = s.strip().split()
        if len(pattern) != len(words):
            return False

        hm = {}
        used = set()

        for ch, word in zip(pattern, words):
            if ch in hm:
                if hm[ch] != word:
                    return False
            else:
                if word in used:
                    return False
                hm[ch] = word
                used.add(word)
        return True
```
