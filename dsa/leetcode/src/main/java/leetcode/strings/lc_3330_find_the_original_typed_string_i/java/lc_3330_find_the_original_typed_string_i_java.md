<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3330 — Find the Original Typed String I

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3330** | 🟢 Easy | String | [`Solution3330_FindTheOriginalTypedStringI_Approach1.java`](./Solution3330_FindTheOriginalTypedStringI_Approach1.java) · [`Solution3330_FindTheOriginalTypedStringI_Approach2.java`](./Solution3330_FindTheOriginalTypedStringI_Approach2.java) · [`Solution3330_FindTheOriginalTypedStringI_Approach3.java`](./Solution3330_FindTheOriginalTypedStringI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-original-typed-string-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3330_FindTheOriginalTypedStringI_Approach1.java`](./Solution3330_FindTheOriginalTypedStringI_Approach1.java)

```java
import java.util.*;

public class Solution3330_FindTheOriginalTypedStringI_Approach1 {

    public int possibleStringCount(String word) {
        int n = word.length(), ans = 1;
        for (int i = 1; i < n; ++i) {
            if (word.charAt(i - 1) == word.charAt(i)) {
                ++ans;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: 🔥🍥 NARUTO - HOW IT’S DONE? 🔥🍥 - STEP BY STEP SIMPLE EASIEST EXPLANATION 🧠 — [`Solution3330_FindTheOriginalTypedStringI_Approach2.java`](./Solution3330_FindTheOriginalTypedStringI_Approach2.java)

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

```java
import java.util.*;

public class Solution3330_FindTheOriginalTypedStringI_Approach2 {
    public int possibleStringCount(String word) {
        long ans = 1;                               // flawless string
        for (int i = 0, n = word.length(); i < n; ) {
            int j = i;
            while (j < n && word.charAt(j) == word.charAt(i)) j++;
            ans += (j - i - 1);                     // L‑1 extras
            i = j;
        }
        return (int) ans;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3330_FindTheOriginalTypedStringI_Approach3.java`](./Solution3330_FindTheOriginalTypedStringI_Approach3.java)

#### 📝 Explanation

---

---

**🧠 Intuition**

If we have consecutive identical characters in a string, we can change any of them to something else (e.g., using one of the remaining 25 letters in the alphabet).
This allows generating new strings where only 1 character changes in such a group, and all other characters remain the same.

---

**🚀 Approach**

1. Iterate over the string and **count consecutive repeating characters**.
2. For every group of consecutive identical characters of length `count`, we can generate `count - 1` new strings (by changing one of them to another character).
3. Sum all such possible changes across the string and add 1 (the original string itself) to get the total number of possible strings.

---

**📊 Complexity**

* **Time complexity:** $O(n)$ — traversing the string once.
* **Space complexity:** $O(1)$ — only a few variables for tracking.

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-typed-string-i/solutions/6905563/)_

```java
import java.util.*;

public class Solution3330_FindTheOriginalTypedStringI_Approach3 {
  public int possibleStringCount(String word) {
    int ans = 1;
    int count = 1;
    char last = word.charAt(0);

    for (int i = 1; i < word.length(); i++) {
      if (word.charAt(i) != last) {
        ans += count - 1;
        count = 1;
        last = word.charAt(i);
      } else {
        count++;
      }
    }
    ans += count - 1;
    return ans;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3330_FindTheOriginalTypedStringI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3330_find_the_original_typed_string_i/java/Solution3330_FindTheOriginalTypedStringI_Approach1Test.java)
- [`Solution3330_FindTheOriginalTypedStringI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3330_find_the_original_typed_string_i/java/Solution3330_FindTheOriginalTypedStringI_Approach2Test.java)
- [`Solution3330_FindTheOriginalTypedStringI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3330_find_the_original_typed_string_i/java/Solution3330_FindTheOriginalTypedStringI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
