<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3307 — Find the K-th Character in String Game II

### *Bit Manipulation & Math · Math, Bit Manipulation, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3307** | 🔴 Hard | Math, Bit Manipulation, Recursion | [`Solution3307_FindTheKThCharacterInStringGameIi_Approach1.java`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach1.java) · [`Solution3307_FindTheKThCharacterInStringGameIi_Approach2.java`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach2.java) · [`Solution3307_FindTheKThCharacterInStringGameIi_Approach3.java`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are playing a game. Initially, Alice has a string `word = "a"`.

You are given a **positive** integer `k`. You are also given an integer array `operations`, where `operations[i]` represents the **type** of the `i^th` operation.

Now Bob will ask Alice to perform **all** operations in sequence:

  * If `operations[i] == 0`, **append** a copy of `word` to itself.
  * If `operations[i] == 1`, generate a new string by **changing** each character in `word` to its **next** character in the English alphabet, and **append** it to the _original_ `word`. For example, performing the operation on `"c"` generates `"cd"` and performing the operation on `"zb"` generates `"zbac"`.



Return the value of the `k^th` character in `word` after performing all the operations.

**Note** that the character `'z'` can be changed to `'a'` in the second type of operation.

**Example 1:**

**Input:** k = 5, operations = [0,0,0]

**Output:** "a"

**Explanation:**

Initially, `word == "a"`. Alice performs the three operations as follows:

  * Appends `"a"` to `"a"`, `word` becomes `"aa"`.
  * Appends `"aa"` to `"aa"`, `word` becomes `"aaaa"`.
  * Appends `"aaaa"` to `"aaaa"`, `word` becomes `"aaaaaaaa"`.



**Example 2:**

**Input:** k = 10, operations = [0,1,0,1]

**Output:** "b"

**Explanation:**

Initially, `word == "a"`. Alice performs the four operations as follows:

  * Appends `"a"` to `"a"`, `word` becomes `"aa"`.
  * Appends `"bb"` to `"aa"`, `word` becomes `"aabb"`.
  * Appends `"aabb"` to `"aabb"`, `word` becomes `"aabbaabb"`.
  * Appends `"bbccbbcc"` to `"aabbaabb"`, `word` becomes `"aabbaabbbbccbbcc"`.



**Constraints:**

  * `1 <= k <= 10^14`
  * `1 <= operations.length <= 100`
  * `operations[i]` is either 0 or 1.
  * The input is generated such that `word` has **at least** `k` characters after all operations.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3307_FindTheKThCharacterInStringGameIi_Approach1.java`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach1.java)

```java
import java.util.*;

public class Solution3307_FindTheKThCharacterInStringGameIi_Approach1 {

    public char kthCharacter(long k, int[] operations) {
        int ans = 0;
        int t;
        while (k != 1) {
            t = 63 - Long.numberOfLeadingZeros(k);
            if ((1L << t) == k) {
                t--;
            }
            k = k - (1L << t);
            if (operations[t] != 0) {
                ans++;
            }
        }
        return (char) ('a' + (ans % 26));
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3307_FindTheKThCharacterInStringGameIi_Approach2.java`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach2.java)

```java
import java.util.*;

public class Solution3307_FindTheKThCharacterInStringGameIi_Approach2 {

    public char kthCharacter(long k, int[] operations) {
        int ans = 0;
        k--;
        for (int i = 63 - Long.numberOfLeadingZeros(k); i >= 0; i--) {
            if (((k >> i) & 1) == 1) {
                ans += operations[i];
            }
        }
        return (char) ('a' + (ans % 26));
    }
}
```

### 💡 Approach 3: ✅ 100% Beats | Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution3307_FindTheKThCharacterInStringGameIi_Approach3.java`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Gist**

Imagine you're playing a game with letters. You start with the letter "a". Bob gives you instructions like:

1.  "Double your letters!" (e.g., "a" becomes "aa")
2.  "Shift all your letters forward!" (e.g., "a" becomes "b", "b" becomes "c", and "z" becomes "a" - like a circular alphabet).

The code figures out what the *k*-th letter (starting from 1, not 0!) would be after following all of Bob's instructions. The catch? You can't actually write out the entire giant word – it's too big! You have to be clever and figure it out using math and logic.

**The Code**

**Example:**

`k = 5, operations = [0, 0, 0]`

| Iteration (Outer Loop) | `i` | `len` | `len >= k` | Iteration (Inner Loop) | `j` | `half` | `k` | `shift` |
| :---------------------- | :-: | :---- | :--------- | :---------------------- | :-: | :----- | :-: | :------ |
| 1                      | 0   | 2     | No         | -                      | -   | -      | -   | -       |
| 2                      | 1   | 4     | No         | -                      | -   | -      | -   | -       |
| 3                      | 2   | 8     | Yes        | -                      | -   | -      | -   | -       |
| -                      | -   | -     | -         | 1                      | 2   | 4      | 5   | -       |
| -                      | -   | -     | -         | 2                      | 2   | 4      | 1   | 0       |
| -                      | -   | -     | -         | 3                      | 1   | 2      | 1   | 0       |
| -                      | -   | -     | -         | 4                      | 0   | 1      | 1   | 0       |

`return 'a'`

**Time and Space Complexity**

*   **Time Complexity: O(N)** - where N is the number of operations. Even though there's a nested loop, the *total* number of operations performed across *both* loops is at most proportional to N (the original number of operations). So it's still a linear time algorithm. Think of it like reading a book: You might skip around a little, but you're still basically reading the book from beginning to end.
*   **Space Complexity: O(1)** - Constant space. The amount of memory used doesn't depend on the size of the input. The code only uses a few variables (`shift`, `len`, `k`, etc.), regardless of how many operations there are. This is like carrying just a few coins in your pocket – it doesn't matter how rich you are, the coins take up the same small amount of space.

**Actions**

1.  **Calculate the Length:** Figure out how long the word will be after all the doubling operations.
2.  **Backtrack:** Starting from the end, undo the operations to find the *k*-th character.

    *   If it's a doubling operation, decide if `k` is in the first or second half of the word.
    *   If it's a shift operation, and `k` is in the shifted portion, adjust the `shift` value.
3.  **Return the Character:** Based on the final `shift` value, figure out what the *k*-th character would be (starting from "a").

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/solutions/6918225/)_

```java
import java.util.*;

public class Solution3307_FindTheKThCharacterInStringGameIi_Approach3 {
    public char kthCharacter(long k, int[] operations) {
        int shift = 0; // Keep track of how many times we've shifted the alphabet
        long len = 1;  // The current length of the "word" (starts with just "a")

        // Loop through the operations to find the operation where word gets K or more
        for (int i = 0; i < operations.length; i++) {
            len *= 2; // Each operation doubles the length
            if (len >= k) {
                // If the length is now big enough to contain the kth character...

                // Start going backwards through the operations
                for (int j = i; j >= 0; j--) {
                    long half = len / 2; // Length of the word *before* this operation
                    if (k > half) { // Is the kth character in the *second* half?
                        k -= half;      // Shift k so it references index within this second half
                        if (operations[j] == 1) shift++; // Shift the alphabet +1 if k came from shifted alphabet
                    }
                     //Otherwise the character is in the first half

                    len /= 2; // go back to half length
                }
                break; // Break: K < len, we went as deep as we had to go
            }
        }

        // Calculate result: Applying the total shift from 'a' and use modulo.
        return (char) ((shift % 26) + 'a');
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3307_FindTheKThCharacterInStringGameIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/java/Solution3307_FindTheKThCharacterInStringGameIi_Approach1Test.java)
- [`Solution3307_FindTheKThCharacterInStringGameIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/java/Solution3307_FindTheKThCharacterInStringGameIi_Approach2Test.java)
- [`Solution3307_FindTheKThCharacterInStringGameIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/java/Solution3307_FindTheKThCharacterInStringGameIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
