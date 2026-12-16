[← Back to Strings](../../README.md)

# 🧩 #3330 — Find the Original Typed String I (Python)

## 📖 Problem Statement

Alice is attempting to type a specific string on her computer. However, she tends to be clumsy and **may** press a key for too long, resulting in a character being typed **multiple** times.

Although Alice tried to focus on her typing, she is aware that she may still have done this **at most** _once_.

You are given a string `word`, which represents the **final** output displayed on Alice's screen.

Return the total number of _possible_ original strings that Alice _might_ have intended to type.

**Example 1:**

**Input:** word = "abbcccc"

**Output:** 5

**Explanation:**

The possible strings are: `"abbcccc"`, `"abbccc"`, `"abbcc"`, `"abbc"`, and `"abcccc"`.

**Example 2:**

**Input:** word = "abcd"

**Output:** 1

**Explanation:**

The only possible string is `"abcd"`.

**Example 3:**

**Input:** word = "aaaa"

**Output:** 4

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3330_FindTheOriginalTypedStringI_Approach1_test.py`](../../../../../../test/python/strings/lc_3330_find_the_original_typed_string_i/Solution3330_FindTheOriginalTypedStringI_Approach1_test.py) · [`Solution3330_FindTheOriginalTypedStringI_Approach2_test.py`](../../../../../../test/python/strings/lc_3330_find_the_original_typed_string_i/Solution3330_FindTheOriginalTypedStringI_Approach2_test.py) · [`Solution3330_FindTheOriginalTypedStringI_Approach3_test.py`](../../../../../../test/python/strings/lc_3330_find_the_original_typed_string_i/Solution3330_FindTheOriginalTypedStringI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3330_FindTheOriginalTypedStringI_Approach1.py`](./Solution3330_FindTheOriginalTypedStringI_Approach1.py)

```python
class Solution3330_FindTheOriginalTypedStringI_Approach1:
    def possibleStringCount(self, word: str) -> int:
        n, ans = len(word), 1
        for i in range(1, n):
            if word[i - 1] == word[i]:
                ans += 1
        return ans
```

### 🐍 Python 2: 🔥🍥 NARUTO - HOW IT’S DONE? 🔥🍥 - STEP BY STEP SIMPLE EASIEST EXPLANATION 🧠 — [`Solution3330_FindTheOriginalTypedStringI_Approach2.py`](./Solution3330_FindTheOriginalTypedStringI_Approach2.py)

#### 📝 Explanation

**🗺️ Mission Scroll (Quick Story)**

*Alice = rookie ninja typist.*
Sometimes she holds a key too long, so one letter **clones itself** (like Naruto’s Kage Bunshin) inside the word.
She promises she did this **at most once**.
You see the *final* stretched word on the screen.

> 🔍 **Goal:** Count every original string Alice might have *meant*.

---

**🗣️ **Discussion Dōjō** 📜**

> *Kakashi strolls in with the problem scroll.*
> **Kakashi 😎:** “Team, time for a brain workout. Anyone see a shortcut?”
> **Naruto 🤔:** “Do we have to test all combos? That’s a ton of clones!”
> **Shikamaru 😌:** “Nah. Count each block once. Only one block went rogue.”
> **Sakura 📚:** “So for `abbcccc`, the `bb` gives one extra, `cccc` gives three. Easy math!”
> **Sasuke 😏:** “Hn. Add the one perfect string and we’re done—five answers.”
> **Naruto 😮:** “Wait, what if *two* blocks were over‑pressed?”
> **Kakashi 🖐️:** “Read the scroll, Naruto—**at most once**. Eyes up!”
> **You 👉:** *Quick quiz!* If the word is `"qwerty"`, how many originals?
> **Shikamaru 💡:** “Blocks all of length 1, so answer’s **1**. See? Troublesome—but trivial.”

---

**⚔️ Strategy — “Troublesome, but simple”**

1. **Slice word into blocks** of the same letter.

   > Example: `"abbcccc"` ⇒ `[a] [bb] [cccc]`
2. In a perfect world, each block is length 1.
3. If a block is length **L**, it *could* have been any size `1 … L`
   ⇒ `L - 1` extra possibilities for **that** block.
4. Only **one** block suffered Sticky‑Key, or none at all.
5. **Answer = 1 (no mistake) + Σ(L ‑ 1) for every block.**

One pass, no drama.

---

**🍜 Dry‑Run Walkthrough (“abbcccc”)**

| Step                             | Count so far |
| -------------------------------- | ------------ |
| Start with flawless word         | 1            |
| Block `bb` could be `b`          | +1 → 2       |
| Block `cccc` could be `c/cc/ccc` | +3 → 5       |
| **Total**                        | **5**        |

---

**🎯 Problem Recap (with samples)**

| Input word  | Blocks            | Answer | Why                        |
| ----------- | ----------------- | ------ | -------------------------- |
| `"abbcccc"` | `[a] [bb] [cccc]` | 5      | `1 + (2‑1) + (4‑1)`        |
| `"abcd"`    | `[a][b][c][d]`    | 1      | every block already size 1 |
| `"aaaa"`    | `[aaaa]`          | 4      | `1 + (4‑1)`                |

---

**💻 Code Scrolls**

---

**🧮 Chakra‑Cost Table**

| Method      | Time     | Space    |
| ----------- | -------- | -------- |
| One‑Pass    | **O(n)** | **O(1)** |
---

**🎉 Mission Complete!**

Sticky‑Key Jutsu neutralized, original scrolls counted.
Now go type softly—and maybe treat Naruto to ramen for learning restraint 🍜😄

**PLEASE UPVOTE 👍🏻**

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-typed-string-i/solutions/6904787/)_

```python
class Solution3330_FindTheOriginalTypedStringI_Approach2:
    def possibleStringCount(self, word: str) -> int:
        ans = 1         # flawless case
        i, n = 0, len(word)

        while i < n:
            j = i
            while j < n and word[j] == word[i]:
                j += 1              # walk to block end
            ans += (j - i - 1)      # add (L‑1) extra originals
            i = j                   # jump to next block
        return ans
```

### 🐍 Python 3: counting principle --- add vs subtract||C++100% Py3 1-liner — [`Solution3330_FindTheOriginalTypedStringI_Approach3.py`](./Solution3330_FindTheOriginalTypedStringI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Counting principle has both of addition & multiplication. Look at what LC said
> Although Alice tried to focus on her typing, she is aware that she may still have done this **at most once**.

Event occurs in either case. So, the adding rule is using for counting:
$$
cnt=1+\sum_{f_i=|seg[i]|}(f_i-1)=n+1-|segments|
$$
2nd approach is to use subtraction; Python 1-liner is made.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. 1 pass solution
2. initialize `f=1, cnt=1`
3. Let `prev='X'` be any impossible char for `word[0]`
4. Proceed the trasveral as follows

5. `cnt` is the answer
6. Subtraction is to use `n+1-|segments|`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++0ms**

**C++ using subtraction||0ms**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-typed-string-i/solutions/6904590/)_

```python
class Solution3330_FindTheOriginalTypedStringI_Approach3:
    def possibleStringCount(self, word: str) -> int:
        return len(word)-sum(word[i]!=word[i-1] for i in range(1, len(word)))
```
