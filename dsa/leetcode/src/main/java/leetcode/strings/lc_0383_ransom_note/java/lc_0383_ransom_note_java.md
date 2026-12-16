<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #383 — Ransom Note

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#383** | 🟢 Easy | Hash Table, String, Counting | [`Solution0383_RansomNote.java`](./Solution0383_RansomNote.java) | [Open Problem](https://leetcode.com/problems/ransom-note/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `ransomNote` and `magazine`, return `true` _if_`ransomNote` _can be constructed by using the letters from_`magazine` _and_`false` _otherwise_.

Each letter in `magazine` can only be used once in `ransomNote`.

**Example 1:**
    
    
    **Input:** ransomNote = "a", magazine = "b"
    **Output:** false
    

**Example 2:**
    
    
    **Input:** ransomNote = "aa", magazine = "ab"
    **Output:** false
    

**Example 3:**
    
    
    **Input:** ransomNote = "aa", magazine = "aab"
    **Output:** true
    

**Constraints:**

  * `1 <= ransomNote.length, magazine.length <= 10^5`
  * `ransomNote` and `magazine` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Counting each character - 2 solutions — [`Solution0383_RansomNote.java`](./Solution0383_RansomNote.java)

#### 📝 Explanation

**Intuition**

Counting each character.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1**

Simply we count each character of `magazine` and count each character of `ransomNote`, we can solve this question.

To do that, we use `HashMap` to count each number of `magazine`.

Let's count each character of `magazine`. In the end,

Let's count each character of `ransomNote`. Basically, we subtract `-1` from `maga_hash`. And we have two important points.

Because we cannot create `ransomNote` with `magazine`.

Let's see one by one.

We can create `ransomNote` with `magazine`.

Quickly let's think about false case. Let's continue from the last part. What if we have `x`.

What if we have `e` instead of `x`

---

**Complexity**

- Time complexity: $$O(m + n)$$
m: the length of magazine.
n: the length of ransomNote.

- Space complexity: $$O(26)$$ → $$O(1)$$

**Step by Step Algorithm**

1. **Initialize a Hash Map**: A dictionary named `maga_hash` is created. This will be used to count the occurrences of each character in the `magazine`.

2. **Loop Through Magazine**: A `for` loop starts, iterating over each character `c` in the `magazine` string.

3. **Count Characters**: For each character `c`, the code updates `maga_hash`. It uses the `get` method to retrieve the current count of `c` in the dictionary (defaulting to `0` if `c` is not found), then adds `1` to this count. This effectively counts how many times each character appears in the `magazine`.

4. **Loop Through Ransom Note**: Another `for` loop starts, iterating over each character `c` in the `ransomNote`.

5. **Check Character Availability**: For each character `c` in the `ransomNote`, the code checks two conditions:
   - If `c` is not in `maga_hash`, it means the character does not exist in the `magazine`.
   - If the count of `c` in `maga_hash` is less than or equal to `0`, it means all occurrences of `c` have already been used.

6. **Return False if Not Constructible**: If either condition is true, the function immediately returns `False`, indicating that it is not possible to construct the `ransomNote` from the `magazine`.

7. **Decrement Character Count**: If the character `c` is available in sufficient quantity, the code decrements its count in `maga_hash` by `1`, indicating that one occurrence of `c` has been used.

8. **Return True if Constructible**: If the loop completes without returning `False`, it means all characters in `ransomNote` can be constructed using characters from `magazine`. Therefore, the function returns `True`.

---

**Solution 2**

This is similar to solution 1. We take unique characters of `ransomNote` and count them in `magazine`.

To get unique characters of `ransomNote`, we use `set`.

If we use `set` for `ransomNote`, we will get `abcde`. Let's count each character in the both strings.

If frequency of each character of `magazine` is less than `ransomNote`, we should return `false` immediately.

Now we are short of `c` **because we need two `c` for `ransomNote` but we have one `c` in `magazine`.** That means we cannot create `ransomNote` with `magazine`.

---

You can solve this question with similar idea.

**Complexity**

- Time complexity: $$O(k * (m + n)),$$
k: the number of unique characters in ransomNote.
m: the length of magazine.
n: the length of ransomNote.

- Space complexity: $$O(26)$$ → $$O(1)$$

**Step by Step Algorithm**

1. **Check Lengths**: The code checks if the length of `ransomNote` is greater than the length of `magazine`. If it is, the function immediately returns `False`, indicating that it is impossible to construct the `ransomNote` from the `magazine`.

2. **Loop Through Unique Characters**: A `for` loop begins, iterating over each unique character `c` in `ransomNote`. The `set(ransomNote)` creates a set of unique characters, ensuring that each character is processed only once.

3. **Count Characters in Magazine**: Inside the loop, the code checks the count of the character `c` in the `magazine` using `magazine.count(c)`. This method returns the number of times `c` appears in the `magazine`.

4. **Check Count Against Ransom Note**: The code compares the count of `c` in the `magazine` with its count in the `ransomNote`. If the count in the `magazine` is less than the count in the `ransomNote`, it means there are not enough characters available to construct the `ransomNote`. In this case, the function returns `False`.

5. **Return True if Constructible**: If the loop completes without returning `False`, it means all characters in the `ransomNote` can be constructed using characters from the `magazine`. Therefore, the function returns `True`.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My previous video**

**121 - Best Time to Buy and Sell Stock**

_Explanation source: [original post](https://leetcode.com/problems/ransom-note/solutions/6743962/)_

```java
import java.util.*;

public class Solution0383_RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> magaHash = new HashMap<>();

        for (char c : magazine.toCharArray()) {
            magaHash.put(c, magaHash.getOrDefault(c, 0) + 1);
        }

        for (char c : ransomNote.toCharArray()) {
            if (!magaHash.containsKey(c) || magaHash.get(c) <= 0) {
                return false;
            }
            magaHash.put(c, magaHash.get(c) - 1);
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0383_RansomNoteTest.java`](../../../../../../test/java/leetcode/strings/lc_0383_ransom_note/java/Solution0383_RansomNoteTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
