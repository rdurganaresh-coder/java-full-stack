<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1079 — Letter Tile Possibilities

### *Backtracking · Hash Table, String, Backtracking, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1079** | 🟡 Medium | Hash Table, String, Backtracking, Counting | [`Solution1079_LetterTilePossibilities_Approach1.java`](./Solution1079_LetterTilePossibilities_Approach1.java) · [`Solution1079_LetterTilePossibilities_Approach2.java`](./Solution1079_LetterTilePossibilities_Approach2.java) · [`Solution1079_LetterTilePossibilities_Approach3.java`](./Solution1079_LetterTilePossibilities_Approach3.java) | [Open Problem](https://leetcode.com/problems/letter-tile-possibilities/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` `tiles`, where each tile has one letter `tiles[i]` printed on it.

Return _the number of possible non-empty sequences of letters_ you can make using the letters printed on those `tiles`.

**Example 1:**
    
    
    **Input:** tiles = "AAB"
    **Output:** 8
    **Explanation:** The possible sequences are "A", "B", "AA", "AB", "BA", "AAB", "ABA", "BAA".
    

**Example 2:**
    
    
    **Input:** tiles = "AAABBC"
    **Output:** 188
    

**Example 3:**
    
    
    **Input:** tiles = "V"
    **Output:** 1
    

**Constraints:**

  * `1 <= tiles.length <= 7`
  * `tiles` consists of uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1079_LetterTilePossibilities_Approach1.java`](./Solution1079_LetterTilePossibilities_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 **Beats 100% | Algorithm: Factorial-Based Dynamic Counting | Explanation with Video 🔍**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Given a string `tiles`, each letter represents a tile. We need to compute the total number of distinct sequences that can be formed using one or more tiles. Some tiles may appear multiple times.

---

**Approach Overview (Algorithm: Factorial-Based Dynamic Counting)**

This approach uses **dynamic counting and combinatorics with factorials** to determine all possible unique tile sequences:

1. **Frequency Count of Characters:** Track how many times each tile appears using an array of size 26 (one for each alphabet letter).
2. **Factorials for Combinations:** Calculate factorials for all potential sequence lengths to enable fast calculation of permutations.
3. **Length Combinations:** For each character, compute how many sequences can be formed using 1, 2, ... `n` of that character.
4. **Dynamic Counting:** Recursively compute all valid combinations using backtracking, adding to the total count.
5. **Avoid Over-Counting:** Ensure duplicate permutations (from repeated tiles) are not counted multiple times.

---

**📝 Code Implementations**

---

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python Solution**

---

**🔵 C Solution**

---

**🟡 JavaScript Solution**

---

**⚡ Complexity Analysis**

- **Time Complexity:** `O(2^n)` — Each tile can be included or excluded, leading to exponential possibilities.
- **Space Complexity:** `O(n)` — Arrays for factorials and frequency counting.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/letter-tile-possibilities/solutions/6431718/)_

```java
import java.util.*;

public class Solution1079_LetterTilePossibilities_Approach1 {

    public int numTilePossibilities(String tiles) {
        Set<String> sequences = new HashSet<>();
        int len = tiles.length();
        boolean[] used = new boolean[len];

        // Generate all possible sequences including empty string
        generateSequences(tiles, "", used, sequences);

        // Subtract 1 to exclude empty string from count
        return sequences.size() - 1;
    }

    public void generateSequences(
        String tiles,
        String current,
        boolean[] used,
        Set<String> sequences
    ) {
        // Add current sequence to set
        sequences.add(current);

        // Try adding each unused character to current sequence
        for (int pos = 0; pos < tiles.length(); pos++) {
            if (!used[pos]) {
                used[pos] = true;
                generateSequences(
                    tiles,
                    current + tiles.charAt(pos),
                    used,
                    sequences
                );
                used[pos] = false;
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1079_LetterTilePossibilities_Approach2.java`](./Solution1079_LetterTilePossibilities_Approach2.java)

```java
import java.util.*;

public class Solution1079_LetterTilePossibilities_Approach2 {

    public int numTilePossibilities(String tiles) {
        // Track frequency of each uppercase letter (A-Z)
        int[] charCount = new int[26];
        for (char c : tiles.toCharArray()) {
            charCount[c - 'A']++;
        }

        // Find all possible sequences using character frequencies
        return findSequences(charCount);
    }

    private int findSequences(int[] charCount) {
        int totalCount = 0;

        // Try using each available character
        for (int pos = 0; pos < 26; pos++) {
            if (charCount[pos] == 0) {
                continue;
            }

            // Add current character and recurse
            totalCount++;
            charCount[pos]--;
            totalCount += findSequences(charCount);
            charCount[pos]++;
        }

        return totalCount;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1079_LetterTilePossibilities_Approach3.java`](./Solution1079_LetterTilePossibilities_Approach3.java)

```java
import java.util.*;

public class Solution1079_LetterTilePossibilities_Approach3 {

    public int numTilePossibilities(String tiles) {
        Set<String> seen = new HashSet<>();

        // Sort characters to handle duplicates efficiently
        char[] chars = tiles.toCharArray();
        Arrays.sort(chars);
        String sortedTiles = new String(chars);

        // Find all unique sequences and their permutations
        return generateSequences(sortedTiles, "", 0, seen) - 1;
    }

    private int factorial(int n) {
        if (n <= 1) {
            return 1;
        }

        int result = 1;
        for (int num = 2; num <= n; num++) {
            result *= num;
        }
        return result;
    }

    private int countPermutations(String seq) {
        // Count frequency of each character
        int[] charCount = new int[26];
        for (char ch : seq.toCharArray()) {
            charCount[ch - 'A']++;
        }

        // Calculate permutations using factorial formula
        int total = factorial(seq.length());
        for (int count : charCount) {
            total /= factorial(count);
        }
        return total;
    }

    private int generateSequences(
        String tiles,
        String current,
        int pos,
        Set<String> seen
    ) {
        if (pos >= tiles.length()) {
            // If new sequence found, count its unique permutations
            if (seen.add(current)) {
                return countPermutations(current);
            }
            return 0;
        }

        // Try including and excluding current character
        return (
            generateSequences(tiles, current, pos + 1, seen) +
            generateSequences(tiles, current + tiles.charAt(pos), pos + 1, seen)
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1079_LetterTilePossibilities_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1079_letter_tile_possibilities/java/Solution1079_LetterTilePossibilities_Approach1Test.java)
- [`Solution1079_LetterTilePossibilities_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1079_letter_tile_possibilities/java/Solution1079_LetterTilePossibilities_Approach2Test.java)
- [`Solution1079_LetterTilePossibilities_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1079_letter_tile_possibilities/java/Solution1079_LetterTilePossibilities_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
