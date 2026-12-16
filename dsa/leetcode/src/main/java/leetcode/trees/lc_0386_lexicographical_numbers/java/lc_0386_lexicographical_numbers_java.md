<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #386 — Lexicographical Numbers

### *Trees & Tries · Depth-First Search, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#386** | 🟡 Medium | Depth-First Search, Trie | [`Solution0386_LexicographicalNumbers_Approach1.java`](./Solution0386_LexicographicalNumbers_Approach1.java) · [`Solution0386_LexicographicalNumbers_Approach2.java`](./Solution0386_LexicographicalNumbers_Approach2.java) · [`Solution0386_LexicographicalNumbers_Approach3.java`](./Solution0386_LexicographicalNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/lexicographical-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return all the numbers in the range `[1, n]` sorted in lexicographical order.

You must write an algorithm that runs in `O(n)` time and uses `O(1)` extra space. 

**Example 1:**
    
    
    **Input:** n = 13
    **Output:** [1,10,11,12,13,2,3,4,5,6,7,8,9]
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** [1,2]
    

**Constraints:**

  * `1 <= n <= 5 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0386_LexicographicalNumbers_Approach1.java`](./Solution0386_LexicographicalNumbers_Approach1.java)

```java
import java.util.*;

public class Solution0386_LexicographicalNumbers_Approach1 {

    public List<Integer> lexicalOrder(int n) {
        List<Integer> lexicographicalNumbers = new ArrayList<>();
        // Start generating numbers from 1 to 9
        for (int start = 1; start <= 9; ++start) {
            generateLexicalNumbers(start, n, lexicographicalNumbers);
        }
        return lexicographicalNumbers;
    }

    private void generateLexicalNumbers(
        int currentNumber,
        int limit,
        List<Integer> result
    ) {
        // If the current number exceeds the limit, stop recursion
        if (currentNumber > limit) return;

        // Add the current number to the result
        result.add(currentNumber);

        // Try to append digits from 0 to 9 to the current number
        for (int nextDigit = 0; nextDigit <= 9; ++nextDigit) {
            int nextNumber = currentNumber * 10 + nextDigit;
            // If the next number is within the limit, continue recursion
            if (nextNumber <= limit) {
                generateLexicalNumbers(nextNumber, limit, result);
            } else {
                break; // No need to continue if nextNumber exceeds limit
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0386_LexicographicalNumbers_Approach2.java`](./Solution0386_LexicographicalNumbers_Approach2.java)

```java
import java.util.*;

public class Solution0386_LexicographicalNumbers_Approach2 {

    public List<Integer> lexicalOrder(int n) {
        List<Integer> lexicographicalNumbers = new ArrayList<>();
        int currentNumber = 1;

        // Generate numbers from 1 to n
        for (int i = 0; i < n; ++i) {
            lexicographicalNumbers.add(currentNumber);

            // If multiplying the current number by 10 is within the limit, do it
            if (currentNumber * 10 <= n) {
                currentNumber *= 10;
            } else {
                // Adjust the current number by moving up one digit
                while (currentNumber % 10 == 9 || currentNumber >= n) {
                    currentNumber /= 10; // Remove the last digit
                }
                currentNumber += 1; // Increment the number
            }
        }

        return lexicographicalNumbers;
    }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON ||🫅DFS ||👍100% ||😊easy to understand — [`Solution0386_LexicographicalNumbers_Approach3.java`](./Solution0386_LexicographicalNumbers_Approach3.java)

#### 📝 Explanation

**🫅FoR CPP🫅**

**Intuition**

We want to generate numbers from `1` to `n` in **lexicographical order** (i.e., dictionary order).
For example, for `n = 13`, the result should be:
`["1","10","11","12","13","2","3","4","5","6","7","8","9"]`.

The idea is to simulate this lexicographical traversal **digit by digit** using a smart iterative method — rather than generating and sorting all numbers (which would cost extra time).

---
**Approach**

We simulate a **depth-first traversal** in lexicographical order without using recursion:

1. Start with `count = 1`.
2. Each iteration, push `count` into the result list.
3. If `count * 10 <= n`, go deeper (like moving to the left child in a tree):
   - Example: `1 → 10 → 100...`
4. If `count` can't go deeper:
   - If `count >= n`, go back up one level: `count /= 10`
   - Then move to the next sibling: `count++`
   - Remove any trailing zeros by dividing by 10 until it's clean (e.g., `count % 10 != 0`).

This ensures we traverse numbers in lexicographical order in **O(n)** time.

---
**Complexity**

- **Time complexity**:
  $$O(n)$$
  - We visit each number exactly once in a loop.

- **Space complexity**:
  $$O(1)$$ (excluding the output list)
  - Constant extra space is used. Output list takes $$O(n)$$ space.

---
**🫅FOR JAVA🫅**

**Intuition**

We need to return the numbers from `1` to `n` in **lexicographical (dictionary) order**.

A naive approach would be to:
1. Generate all numbers from `1` to `n`
2. Convert them to strings
3. Sort them lexicographically

However, that would involve string conversions and sorting, which would cost at least $$O(n \log n)$$ time.

Instead, we can simulate the process of visiting the numbers in lexicographical order using number arithmetic only.

---
**Approach**

We simulate a **preorder traversal** of a virtual 10-ary tree (each node representing a number).

Here's how:
1. Start from `count = 1`.
2. At each step:
   - Add `count` to the result list.
   - Try to go deeper (`count * 10`), which gives the next lexicographical number.
   - If going deeper exceeds `n`, backtrack:
     - If `count >= n`, move up (`count /= 10`)
     - Move to next number (`count++`)
     - Skip over trailing zeros using `while (count % 10 == 0) count /= 10`.

This approach ensures each number is visited in lexicographical order directly, without sorting.

---
**Complexity**

- **Time complexity**:
  $$O(n)$$
  - We visit each number exactly once.

- **Space complexity**:
  $$O(1)$$ (excluding output list)
  - Only a few variables are used. The list `result` stores the output.

---
**🫅FOR PYTHON🫅**

**Intuition**

The goal is to generate integers from `1` to `n` in **lexicographical (dictionary) order**.
For example, if `n = 13`, the expected output is:
`[1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9]`.

Instead of generating all numbers and sorting them as strings (which is slower), we can simulate this lexicographical order directly using number operations.

---
**Approach**

This algorithm mimics a **preorder traversal** of a virtual 10-ary tree:

- Begin with `current = 1`.
- At each step:
  - Add the `current` number to the result.
  - If `current * 10 <= n`, go deeper in the tree (next lexicographical prefix).
  - Otherwise:
    - If `current >= n`, backtrack by dividing `current` by 10.
    - Increment `current` to move to the next sibling.
    - Skip trailing zeros using `current //= 10` until it ends in a non-zero digit.

This avoids converting integers to strings and efficiently maintains the order.

---
**Complexity**

- **Time complexity**:
  $$O(n)$$
  - We visit each number from `1` to `n` once.

- **Space complexity**:
  $$O(1)$$ (excluding the output list)
  - Only a few variables are used regardless of input size.

---

_Explanation source: [original post](https://leetcode.com/problems/lexicographical-numbers/solutions/6821571/)_

```java
import java.util.*;

public class Solution0386_LexicographicalNumbers_Approach3 {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> result = new ArrayList<>();
        int count = 1;

        for (int i = 0; i < n; i++) {
            result.add(count);
            if (count * 10 <= n) {
                count *= 10;  // Move to next lexicographical level
            } else {
                if (count >= n) count /= 10;  // Backtrack if needed
                count++;
                while (count % 10 == 0) {
                    count /= 10;  // Skip trailing zeros
                }
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0386_LexicographicalNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0386_lexicographical_numbers/java/Solution0386_LexicographicalNumbers_Approach1Test.java)
- [`Solution0386_LexicographicalNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0386_lexicographical_numbers/java/Solution0386_LexicographicalNumbers_Approach2Test.java)
- [`Solution0386_LexicographicalNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0386_lexicographical_numbers/java/Solution0386_LexicographicalNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
