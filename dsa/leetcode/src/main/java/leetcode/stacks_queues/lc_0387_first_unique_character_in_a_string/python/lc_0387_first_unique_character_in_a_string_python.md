[← Back to Stacks & Queues](../../README.md)

# 🧩 #387 — First Unique Character in a String (Python)

## 📖 Problem Statement

Given a string `s`, find the **first** non-repeating character in it and return its index. If it **does not** exist, return `-1`.

**Example 1:**

**Input:** s = "leetcode"

**Output:** 0

**Explanation:**

The character `'l'` at index 0 is the first character that does not occur at any other index.

**Example 2:**

**Input:** s = "loveleetcode"

**Output:** 2

**Example 3:**

**Input:** s = "aabb"

**Output:** -1

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0387_FirstUniqueCharacterInAString_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0387_first_unique_character_in_a_string/Solution0387_FirstUniqueCharacterInAString_Approach1_test.py) · [`Solution0387_FirstUniqueCharacterInAString_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0387_first_unique_character_in_a_string/Solution0387_FirstUniqueCharacterInAString_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0387_FirstUniqueCharacterInAString_Approach1.py`](./Solution0387_FirstUniqueCharacterInAString_Approach1.py)

```python
class Solution0387_FirstUniqueCharacterInAString_Approach1:
    def firstUniqChar(self, s: str) -> int:
        """
        :type s: str
        :rtype: int
        """
        # build hash map: character and how often it appears
        count = collections.Counter(s)

        # find the index
        for idx, ch in enumerate(s):
            if count[ch] == 1:
                return idx     
        return -1
```

### 🐍 Python 2: 【Video】2 simple solutions - can be used for other problem! — [`Solution0387_FirstUniqueCharacterInAString_Approach2.py`](./Solution0387_FirstUniqueCharacterInAString_Approach2.py)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1**

We need to find the first unique character in the input string.

◽️ Question
What data should we keep to find the first unique character?

It's simple. We should keep frequency of each character. To do that, we use `HashMap`.

Let's count each character with `HashMap`. After itertaion, we will get `HashMap` like this.

We are sure `e` is out of target because frequecy of `e` is `3`. But we don't know which character is the first unique character with only `HashMap`.

That's why we iterate the input string again.

We found `l`, so we check `HashMap` to get frequcy of `l`. That is `1`.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(26)$$ → $$O(1)$$
`s` consists of only lowercase English letters.

**Solution 2**

Actually it's almost the same idea of solution 1 but we use ASCII value of `26` characters.

First of all, create array with 26 length.

Then we iterate the input string and calcuate

---

⭐️ Why a?

That's because ASCII values are

If we subtract each value from a value, we can decide index number of the array with 26 length above.

For example,

---
Values in the array will be frequecy of each character.

Now I believe you can understand what I will do next. After creating the array with freqency of each character, we iterate the input string from the beginning and find the first frequecy of `1`.

This technique can be used for many other problems, so keep in mind.

---

⭐️ Related Video

I explain 4 solutions and one of solutions is to use ASCII value.

---

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/first-unique-character-in-a-string/solutions/6975043/)_

```python
class Solution0387_FirstUniqueCharacterInAString_Approach2:
    def firstUniqChar(self, s: str) -> int:
        freq = {}

        for c in s:
            freq[c] = 1 + freq.get(c, 0)

        for i, c in enumerate(s):
            if freq[c] == 1:
                return i

        return -1
```
