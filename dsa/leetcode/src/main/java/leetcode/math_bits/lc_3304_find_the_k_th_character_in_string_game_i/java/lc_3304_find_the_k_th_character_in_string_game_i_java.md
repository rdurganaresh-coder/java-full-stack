<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3304 — Find the K-th Character in String Game I

### *Bit Manipulation & Math · Math, Bit Manipulation, Recursion, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3304** | 🟢 Easy | Math, Bit Manipulation, Recursion, Simulation | [`Solution3304_FindTheKThCharacterInStringGameI_Approach1.java`](./Solution3304_FindTheKThCharacterInStringGameI_Approach1.java) · [`Solution3304_FindTheKThCharacterInStringGameI_Approach2.java`](./Solution3304_FindTheKThCharacterInStringGameI_Approach2.java) · [`Solution3304_FindTheKThCharacterInStringGameI_Approach3.java`](./Solution3304_FindTheKThCharacterInStringGameI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are playing a game. Initially, Alice has a string `word = "a"`.

You are given a **positive** integer `k`.

Now Bob will ask Alice to perform the following operation **forever** :

  * Generate a new string by **changing** each character in `word` to its **next** character in the English alphabet, and **append** it to the _original_ `word`.



For example, performing the operation on `"c"` generates `"cd"` and performing the operation on `"zb"` generates `"zbac"`.

Return the value of the `k^th` character in `word`, after enough operations have been done for `word` to have **at least** `k` characters.

**Example 1:**

**Input:** k = 5

**Output:** "b"

**Explanation:**

Initially, `word = "a"`. We need to do the operation three times:

  * Generated string is `"b"`, `word` becomes `"ab"`.
  * Generated string is `"bc"`, `word` becomes `"abbc"`.
  * Generated string is `"bccd"`, `word` becomes `"abbcbccd"`.



**Example 2:**

**Input:** k = 10

**Output:** "c"

**Constraints:**

  * `1 <= k <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3304_FindTheKThCharacterInStringGameI_Approach1.java`](./Solution3304_FindTheKThCharacterInStringGameI_Approach1.java)

```java
import java.util.*;

public class Solution3304_FindTheKThCharacterInStringGameI_Approach1 {

    public char kthCharacter(int k) {
        int ans = 0;
        int t;
        while (k != 1) {
            t = 31 - Integer.numberOfLeadingZeros(k);
            if ((1 << t) == k) {
                t--;
            }
            k = k - (1 << t);
            ans++;
        }
        return (char) ('a' + ans);
    }
}
```

### 💡 Approach 2: 🧠 Simple explanation for why O(1) 1-liner solution works! — [`Solution3304_FindTheKThCharacterInStringGameI_Approach2.java`](./Solution3304_FindTheKThCharacterInStringGameI_Approach2.java)

#### 📝 Explanation

**Ok, this problem can be solved with 1 line of code**

We are making use of a function that returns a number of set bits in a binary representation of k-1, also known as [Hamming weight](https://en.wikipedia.org/wiki/Hamming_weight), bit count, or **pop**ulation **count**.

*Note: we are subtracting 1 from k to get the proper 0-based index.*

**Why does this work?**

**1. Understanding length growth**

Each operation doubles the size of the word, so after k operations lengh of the word will the $$2^k$$.

**2. Getting the character at a specific index**

Let's find the character at a index `i`. This character was a result of adding 1 to a character from a previous string.

Given that we double the length every time, that previous character has index `i - p`, where `p` is the previous length of the word and the largest power of 2 <= `i`.

**3. Winding it back to the very begining**

Now that we have the recurisve formula:`getChar(i) = getChar(i - p) + 1`(where p is the largest power of 2 <= i), we can try to wind it back to the base case we know:`getChar(0) = 'a'`.

To do that, we must continuously divide i by the largest power of 2 <= i, and keep track how many divisions it would take, then add it to 'a'.

**4. Binary connection**

Base-2 representation of the number is based on a polynomial with 1's set such that the sum of specified powers of 2 makes up the number.  **Therefore, popcount essentially does all the work for us**, and returns us how many divisions we would have to perform.

**[POPCNT](https://en.wikipedia.org/wiki/SSE4#POPCNT_and_LZCNT) is a dedicated x86 CPU instruction, so the operation is O(1) and is as fast as it can be.**

---

**If it's still not quite clicked for you**

Notice that leftmost (or **m**ost **s**ignificant) **b**it, known as [MSB](https://en.wikipedia.org/wiki/Bit_numbering#Most_significant_bit), represents exactly p, the highest power of 2 less or equal than the given number. Then, dividing by that p continiously until we reach 0 we can get to the answer using the algorithm described above.

Examine this explicit solution and notice that it is exactly like popcount, but has $$O((\log k)^2)$$ time complexity.

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/solutions/6912907/)_

```java
import java.util.*;

public class Solution3304_FindTheKThCharacterInStringGameI_Approach2 {
    public char findKthCharacter(int k) {
        // convert the 1-based 'k' to a 0-based index
        int index = k - 1;
    
        // calculate the number of set bits
        // this will be the total number of times the character has been incremented
        int increments = 0;
            
        while (index > 0) {
            // find the largest power of 2 less than or equal to the current index
            // this represents the length of the string before the current char was generated
            long p = 1;
            while (p * 2 <= index) {
                p *= 2;
            }
    
            // since we must subtract p to find the parent index, it means our character
            // was in the second half of the string generation
            // so, we count an increment
            increments++;
    
            // subtract the largest power of two from the index
            index -= p;
        }
            
        // calculate the final character
        // start with 'a' and add the number of increments
        // use the modulo to handle the wrap-around from 'z' to 'a'
        // The result of ('a' + int) is an int, so we must cast it back to char
        return (char) ('a' + (increments % 26));
}
```

### 💡 Approach 3: Python3 || 1 line, bit_count  || 99% / 97% — [`Solution3304_FindTheKThCharacterInStringGameI_Approach3.java`](./Solution3304_FindTheKThCharacterInStringGameI_Approach3.java)

#### 📝 Explanation

Here's the intuition:
- The integer *k* is the number of times an individual character is transformed in the string generation, which corresponds directly to the number of set bits in the binary representation of *k* - 1. (The interested reader will observe this  with few moments of scratch-paper work.)

[https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/submissions/1684426056/](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/submissions/1684426056/)

I could be wrong, but I think that time complexity is *O*(log *N*) and space complexity is *O*(1), in which *N* ~ `k`.

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/solutions/5846352/)_

```java
import java.util.*;

public class Solution3304_FindTheKThCharacterInStringGameI_Approach3 {
    public char kthCharacter(int k) {

        int position = Integer.bitCount(k - 1);

        return (char) ('a' + position);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3304_FindTheKThCharacterInStringGameI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/java/Solution3304_FindTheKThCharacterInStringGameI_Approach1Test.java)
- [`Solution3304_FindTheKThCharacterInStringGameI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/java/Solution3304_FindTheKThCharacterInStringGameI_Approach2Test.java)
- [`Solution3304_FindTheKThCharacterInStringGameI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/java/Solution3304_FindTheKThCharacterInStringGameI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
