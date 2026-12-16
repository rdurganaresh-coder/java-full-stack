<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #779 — K-th Symbol in Grammar

### *Bit Manipulation & Math · Math, Bit Manipulation, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#779** | 🟡 Medium | Math, Bit Manipulation, Recursion | [`Solution0779_KThSymbolInGrammar_Approach1.java`](./Solution0779_KThSymbolInGrammar_Approach1.java) · [`Solution0779_KThSymbolInGrammar_Approach2.java`](./Solution0779_KThSymbolInGrammar_Approach2.java) · [`Solution0779_KThSymbolInGrammar_Approach3.java`](./Solution0779_KThSymbolInGrammar_Approach3.java) | [Open Problem](https://leetcode.com/problems/k-th-symbol-in-grammar/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We build a table of `n` rows (**1-indexed**). We start by writing `0` in the `1^st` row. Now in every subsequent row, we look at the previous row and replace each occurrence of `0` with `01`, and each occurrence of `1` with `10`.

  * For example, for `n = 3`, the `1^st` row is `0`, the `2^nd` row is `01`, and the `3^rd` row is `0110`.



Given two integer `n` and `k`, return the `k^th` (**1-indexed**) symbol in the `n^th` row of a table of `n` rows.

**Example 1:**
    
    
    **Input:** n = 1, k = 1
    **Output:** 0
    **Explanation:** row 1: _0_
    

**Example 2:**
    
    
    **Input:** n = 2, k = 1
    **Output:** 0
    **Explanation:** 
    row 1: 0
    row 2: _0_ 1
    

**Example 3:**
    
    
    **Input:** n = 2, k = 2
    **Output:** 1
    **Explanation:** 
    row 1: 0
    row 2: 0 _1_
    

**Constraints:**

  * `1 <= n <= 30`
  * `1 <= k <= 2^n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0779_KThSymbolInGrammar_Approach1.java`](./Solution0779_KThSymbolInGrammar_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Porblem Description**

The task is **constructing** a table consisting of `n` rows, with each row generated from the row immediately above it according to a specific **rule**.
The rule involves **replacing** each `0` with `01` and each `1` with `10` in the **previous** row.
The task is to **determine** the value of the `kth` element (1-indexed) in the `nth` row of this table.

- **Constraints:**
    - `1 <= n <= 30`
    - `1 <= k <= 2e(n - 1)`

---

**Intuition**

Hello there,\uD83D\uDE04

Let\'s zoom\uD83D\uDD0E in and examine the details in our today\'s problem.
The problem today wants us to calculate what is the `k-th` element in the `n-th` level of some tower.\uD83E\uDD28
- We have some rule to calculate current tower from previous one by:
    - Replace each `0` with `01`
    - Replace each `1` with `10`
    - First level is only `0`

**First** solution we will think of is our savior in all situations, **Brute Force** by **iterating** `n` loops and replace characters in each loop.
Unfortunately, It won\'t work. Let\'s see why.\uD83D\uDE22

We can see that the levels are growing **exponentially** and by the `30-th` row we will have `2^(n - 1)` element. which will eventually give us **TLE**.\uD83D\uDE14

Can we do better ?\uD83E\uDD14
There is some **observation**, did you see it ?\uD83E\uDD2F
Each time we hop from a row to the next row we only add the **inverse** of the elements of **previous** row. how?

- We can see that we have **two halves** in each level -except level one- where:
    - **first** element of **second half** is **inverse** of **first** element of **first half**.
    - **second** element of **second half** is inverse of **second** element of **first half**.
    - **third** element of **second half** is inverse of **third** element of **first half**.
    - And so on so forth.
And the first half of some level **exact** is the level before it.\uD83E\uDD2F

How can we utilize these great **observations** ?\uD83E\uDD29
- Since we want the `k-th` element why don\'t we look where it is in the row, the first half or second half.\uD83E\uDD28
    - If it in the **first half** then great we can proceed to the previous level since the `k-th` element in it will be the **exact** `k-th` element we are looking for.
    - If it in the **second half** then it is the **inverse** of the `(k - half elements in the row)` element in the first half then it is the inverse of `(k - half elements in the row)` element in the previous level.
Until we reach **level one** which is only `0`.

Let\'s this example where `n = 4` and `K = 6`.

**fourth** level:

`6-th` element is the **inverse** of the `second` element of the first half and previous level.

**third** level:

`second` element is the `second` element of the first half and previous level.

**second** level:

`second` element is the **inverse** of the `first` element of the first half and previous level.
The previous level is **first level** which is only `0`.

Since we **inversed** **two times**, then the `k-th` element is the **same** of the **first row** which is `0`.

And this is the solution for our today\'S problem I hope that you understood it\uD83D\uDE80\uD83D\uDE80

---

**Approach**

1. Initialize a boolean flag, `areValuesSame`, to **track** if the values of `k` and the **first** element in the row are the same.
2. Calculate the total **number** of elements in the `nth` row using the formula `2^(n-1)`.
3. Enter a **loop** that continues until you reach the **first** row (where `n` equals `1` and its element is `0`):
    - **Halve** the number of elements in the row by dividing `n` by 2.
    - **Check** if `k` is in the **second half** of the current row by comparing it to `n`.
    - If `k` is in the second half, **adjust** its value by **subtracting** new `n`, and **toggle** the value of `areValuesSame` (if it was `true`, make it `false`, and vice versa).
4. **Return** `0` if the `areValuesSame` flag indicates that the values are the same; otherwise, return `1`.

**Complexity**

- **Time complexity:** $O(N)$
Since we are start looping with $2^n$ elements and in each loop we divide `n` by two so the complexity is $O(log(2^N))$ which is $O(N)$.
- **Space complexity:** $O(1)$
Since we are using constant variables.

---

**Edit**

A good note from our friend [@kenlau](/kenlau).

Instead of using `pow(2, n - 1)` we can simply use shifting operation `1 << (n - 1)`.
`pow(2, n - 1)` has complexity of `O(log(N))` and `1 << (n - 1)` has complexity of `O(1)`.
simply `1 << (n - 1)` means that put `1` and shift it `n - 1` positions in its binary representation.
| Operation | Binary Representation | Integer |
| :--- | :---:| :---: |
| 1 << 0 | 00001 | 1 |
| 1 << 1 | 00010 | 2 |
| 1 << 2 | 00100 | 4 |
| 1 << 3 | 01000 | 8 |
| 1 << 4 | 10000 | 16 |

_Explanation source: [original post](https://leetcode.com/problems/k-th-symbol-in-grammar/solutions/4205730/)_

```java
import java.util.*;

public class Solution0779_KThSymbolInGrammar_Approach1 {
    public int depthFirstSearch(int n, int k, int rootVal) {
        if (n == 1) {
            return rootVal;
        }

        int totalNodes = (int) Math.pow(2, n - 1);

        // Target node will be present in the right half sub-tree of the current root node.
        if (k > (totalNodes / 2)) {
            int nextRootVal = (rootVal == 0) ? 1 : 0;
            return depthFirstSearch(n - 1, k - (totalNodes / 2), nextRootVal);
        }
        // Otherwise, the target node is in the left sub-tree of the current root node.
        else {
            int nextRootVal = (rootVal == 0) ? 0 : 1;
            return depthFirstSearch(n - 1, k, nextRootVal);
        }
    }

    public int kthGrammar(int n, int k) {
        return depthFirstSearch(n, k, 0);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0779_KThSymbolInGrammar_Approach2.java`](./Solution0779_KThSymbolInGrammar_Approach2.java)

```java
import java.util.*;

public class Solution0779_KThSymbolInGrammar_Approach2 {
    public int recursion(int n, int k) {
        // First row will only have one symbol '0'.
        if (n == 1) {
            return 0;
        }

        int totalElements = (int) Math.pow(2, (n - 1));
        int halfElements = totalElements / 2;

        // If the target is present in the right half, we switch to the respective left half symbol.
        if (k > halfElements) {
            return 1 - recursion(n, k - halfElements);
        }

        // Otherwise, we switch to the previous row.
        return recursion(n - 1, k);
    }

    public int kthGrammar(int n, int k) {
        return recursion(n, k);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0779_KThSymbolInGrammar_Approach3.java`](./Solution0779_KThSymbolInGrammar_Approach3.java)

```java
import java.util.*;

public class Solution0779_KThSymbolInGrammar_Approach3 {
    public int kthGrammar(int n, int k) {
        if (n == 1) {
            return 0;
        }

        // We assume the symbol at the target position is '1'.
        int symbol = 1;

        for (int currRow = n; currRow > 1; --currRow) {
            int totalElements = (int) Math.pow(2, (currRow - 1));
            int halfElements = totalElements / 2;

            // If 'k' lies in the right half symbol, then we flip over to the respective left half symbol.
            if (k > halfElements) {
                // Flip the symbol.
                symbol = 1 - symbol;
                // Change the position after flipping.
                k -= halfElements;
            }
        }

        // We reached the 1st row; if the symbol is not '0', we started with the wrong symbol.
        if (symbol != 0) {
            // Thus, the start symbol was '0', not '1'.
            return 0;
        }

        // The start symbol was indeed what we started with, a '1'.
        return 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0779_KThSymbolInGrammar_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0779_k_th_symbol_in_grammar/java/Solution0779_KThSymbolInGrammar_Approach1Test.java)
- [`Solution0779_KThSymbolInGrammar_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0779_k_th_symbol_in_grammar/java/Solution0779_KThSymbolInGrammar_Approach2Test.java)
- [`Solution0779_KThSymbolInGrammar_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0779_k_th_symbol_in_grammar/java/Solution0779_KThSymbolInGrammar_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
