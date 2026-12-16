[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #809 — Expressive Words (Python)

## 📖 Problem Statement

Sometimes people repeat letters to represent extra feeling. For example:

  * `"hello" -> "heeellooo"`
  * `"hi" -> "hiiii"`



In these strings like `"heeellooo"`, we have groups of adjacent letters that are all the same: `"h"`, `"eee"`, `"ll"`, `"ooo"`.

You are given a string `s` and an array of query strings `words`. A query word is **stretchy** if it can be made to be equal to `s` by any number of applications of the following extension operation: choose a group consisting of characters `c`, and add some number of characters `c` to the group so that the size of the group is **three or more**.

  * For example, starting with `"hello"`, we could do an extension on the group `"o"` to get `"hellooo"`, but we cannot get `"helloo"` since the group `"oo"` has a size less than three. Also, we could do another extension like `"ll" -> "lllll"` to get `"helllllooo"`. If `s = "helllllooo"`, then the query word `"hello"` would be **stretchy** because of these two extension operations: `query = "hello" -> "hellooo" -> "helllllooo" = s`.



Return _the number of query strings that are**stretchy**_.

**Example 1:**
    
    
    **Input:** s = "heeellooo", words = ["hello", "hi", "helo"]
    **Output:** 1
    **Explanation:** 
    We can extend "e" and "o" in the word "hello" to get "heeellooo".
    We can't extend "helo" to get "heeellooo" because the group "ll" is not size 3 or more.
    

**Example 2:**
    
    
    **Input:** s = "zzzzzyyyyy", words = ["zzyy","zy","zyy"]
    **Output:** 3
    

**Constraints:**

  * `1 <= s.length, words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `s` and `words[i]` consist of lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0809_ExpressiveWords_test.py`](../../../../../../test/python/two_pointers/lc_0809_expressive_words/Solution0809_ExpressiveWords_test.py)

### 🐍 Python 1: ✅ Pythonic groupby + zip | O(n) — [`Solution0809_ExpressiveWords.py`](./Solution0809_ExpressiveWords.py)

#### 📝 Explanation

**Intuition**

Stretching only changes how long a run of equal letters is, never which letters appear or in what order. So squeeze every string into runs:  becomes letters  with counts .

A word is stretchy when two things hold:
1. **Same skeleton:** the same letters in the same order.
2. **Legal stretches:** each run either keeps its size or grows to at least . That is  or , where  is the run in  and  is the run in the word.

The  splits a string into runs, and  turns them into a tuple of letters and a tuple of counts and then we just need to check the conditions.

**Complexity:** $O(n)$ time, where $n$ is the total length of  and all words; $O(|s| + \max|w|)$ space for the runs.

_Explanation source: [original post](https://leetcode.com/problems/expressive-words/solutions/8573888/)_

```python
class Solution0809_ExpressiveWords:
    def expressiveWords(self, s: str, words: list[str]) -> int:
        def groups(w):  # "heeello" -> ('h', 'e', 'l', 'o'), (1, 3, 2, 1)
            return zip(*((ch, len(list(gr))) for ch, gr in groupby(w)))

        chars, counts = groups(s)

        def stretchy(word: str) -> bool:
            wchars, wcounts = groups(word)
            return wchars == chars and all(c == w or c >= max(3, w) for c, w in zip(counts, wcounts))

        return sum(map(stretchy, words))
```
