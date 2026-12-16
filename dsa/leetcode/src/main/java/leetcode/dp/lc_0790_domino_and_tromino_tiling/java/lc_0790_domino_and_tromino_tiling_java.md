<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #790 — Domino and Tromino Tiling

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#790** | 🟡 Medium | Dynamic Programming | [`Solution0790_DominoAndTrominoTiling_Approach1.java`](./Solution0790_DominoAndTrominoTiling_Approach1.java) · [`Solution0790_DominoAndTrominoTiling_Approach2.java`](./Solution0790_DominoAndTrominoTiling_Approach2.java) | [Open Problem](https://leetcode.com/problems/domino-and-tromino-tiling/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have two types of tiles: a `2 x 1` domino shape and a tromino shape. You may rotate these shapes.

![](./images/lc_0790_domino_and_tromino_tiling_img1.jpg)

Given an integer n, return _the number of ways to tile an_ `2 x n` _board_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

In a tiling, every square must be covered by a tile. Two tilings are different if and only if there are two 4-directionally adjacent cells on the board such that exactly one of the tilings has both squares occupied by a tile.

**Example 1:**

![](./images/lc_0790_domino_and_tromino_tiling_img2.jpg)
    
    
    **Input:** n = 3
    **Output:** 5
    **Explanation:** The five different ways are shown above.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Recursion/Tabulation/Math [Bonus O(1) at end] | ✅With Images | Hashmap [C++/Python/Java] — [`Solution0790_DominoAndTrominoTiling_Approach1.java`](./Solution0790_DominoAndTrominoTiling_Approach1.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given a number `n` and we need to find in how many ways dominoes and trominoes can be arranged on a `n * n` board.
- Here is what a domino and tromino look like :

---

**💡 Approach 1 → Using Recursion [TLE]**

- We start at column `i = 0` with no pending half (i.e. `possible = false`) and recurse until we reach `i = n`.
---
**❓ What do the base cases do?**

- If we’ve exactly filled all columns and **no half-tile is left hanging** (`possible == false`), that’s 1 valid tiling.
- If a half-tile is pending (`possible == true`), it’s invalid → return `0`.

- We've gone past the end now so no valid way is possible.
---
**⚙️ How does the `possible` flag work?**

**When possible is false →**

- **No pending gap** at column `i`; both cells are empty.
- We've have three choices to cover column `i`:
1. **Vertical domino**
   - Place a `2 × 1` domino spanning both rows at column `i`.
   - Move to `i + 1` with `possible = false`.
2. **Two horizontal dominoes**
   - Place **one horizontal domino** on the **top row** covering `(i, i + 1)` and another on the **bottom row** covering `(i, i + 1)`.
   - Move to `i + 2` with `possible = false`.
3. **L-shaped tromino**
   - Place an L-shape covering both cells at column `i` **and** one cell at column `i + 1`.
   - This leaves the other cell at column `i + 1` empty (gap).
   - Move to `i + 2` with `possible = true`.
---
**When possible is true →**

- Exactly one cell at column `i` is **empty** (the other was filled by a previous L-shape).
- We **must** fill this gap so inorder to fill it,
- We've have two ways to handle it:
1. **Complete the mirrored L-shape**
   - Use the **other half** of an L-shaped tromino so it covers the gap **and** two cells at column `i`.
   - No new gap is created.
   - Move to `i + 1` with `possible = false`.
2. **Horizontal domino over the gap**
   - Place a horizontal domino over the empty cell and its neighbor in the same row at column `i + 1`.
   - This fills the gap but creates a new gap at column `i + 1`.
   - Move to `i+1` with `possible = true`.
---
**🧐 Why add `2L * dominoes(i + 2, n, true)`?**

- The factor **2** counts both **orientations** of the L-shape (mirror images).
- Similar to how you can see in the example given of

---
**🛠️ Recursion Implementation**

---
**🚀 Approach 2 → Using Tabulation**

- We now use **bottom-up tabulation** to build up a `dp` array of size `n + 1` iteratively.
---
**🧠 How are the base cases set?**

- `dp[0] = 1`  → only **one way** to tile an empty 2×0 board.
- `dp[1] = 1`  → only one **vertical domino**.
- `dp[2] = 2`  → either **two vertical** or **two horizontal** dominoes.
- `dp[3] = 5`  → 5 ways as shown in the image below

---
**💭 What’s the recurrence for `i ≥ 4`?**

- Here's a really nice digramatic explanation I found for this approach in the discussion section by @hd5870, you can refer this as well

---
**💻 Tabulation Implementation**

---
**🗒️ Approach 3 → Using Math**

- Unironically someone came up with the general formula for finding the solution of this problem for any `n` and I just found it really hilarious so here's the code for it.
- The mathematical general formula :

- This approach has a **time complexity** of $$O(log \ n)$$.
---
**📝 Math Formula Implementation**

---
**🔥 The Mythical O(1)**

- You should definitely use this one in an interview, here is what the interviewer would look like

_Explanation source: [original post](https://leetcode.com/problems/domino-and-tromino-tiling/solutions/6715436/)_

```java
import java.util.*;

public class Solution0790_DominoAndTrominoTiling_Approach1 {
    final long mod = 1000000007;

    public int numTilings(int n) {
        return (int)dominoes(0, n, false);
    }

    private long dominoes(int i, int n, boolean possible) {
        if (i == n) return possible ? 0 : 1;
        if (i > n) return 0;

        if (possible) {
            return (dominoes(i + 1, n, false) + dominoes(i + 1, n, true)) % mod;
        }

        return (dominoes(i + 1, n, false)
              + dominoes(i + 2, n, false)
              + 2 * dominoes(i + 2, n, true)) % mod;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0790_DominoAndTrominoTiling_Approach2.java`](./Solution0790_DominoAndTrominoTiling_Approach2.java)

#### 📝 Explanation

----

---

---

**💡 Intuition**

We need to count how many ways to tile a 2×n board using:

* Dominoes (1×2 or 2×1),
* Trominoes (L-shaped tiles covering 3 squares).

This is a **Dynamic Programming** problem where the state depends on the previous 3 states.

---

**✅ Approach (Bottom-Up DP)**

Let `dp[i]` = number of ways to tile a 2×i board.

**Base cases:**

* `dp[0] = 1`: empty board
* `dp[1] = 1`: one vertical domino
* `dp[2] = 2`: two vertical or two horizontal dominoes
* `dp[3] = 5`: manually count (3 domino-only options + 2 with trominoes)

**Transition formula:**

$$
dp[n] = 2 \cdot dp[n-1] + dp[n-3]
$$

Why?

* Extend `dp[n-1]` by a vertical domino in 2 ways (to cover extra tromino formations).
* Add new combinations from `dp[n-3]` due to L-shaped tromino patterns.

Take modulo `1e9 + 7` to handle large values.

---

**🧮 Complexity**

* **Time complexity**: O(n)
* **Space complexity**: O(n)
----

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/domino-and-tromino-tiling/solutions/6716200/)_

```java
import java.util.*;

public class Solution0790_DominoAndTrominoTiling_Approach2 {
    public int numTilings(int n) {
        int MOD = 1_000_000_007;
        if (n <= 1) return 1;
        if (n == 2) return 2;
        if (n == 3) return 5;

        long[] dp = new long[n + 1];
        dp[0] = 1; dp[1] = 1; dp[2] = 2; dp[3] = 5;

        for (int i = 4; i <= n; i++) {
            dp[i] = (2 * dp[i - 1] % MOD + dp[i - 3]) % MOD;
        }

        return (int) dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0790_DominoAndTrominoTiling_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0790_domino_and_tromino_tiling/java/Solution0790_DominoAndTrominoTiling_Approach1Test.java)
- [`Solution0790_DominoAndTrominoTiling_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0790_domino_and_tromino_tiling/java/Solution0790_DominoAndTrominoTiling_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
