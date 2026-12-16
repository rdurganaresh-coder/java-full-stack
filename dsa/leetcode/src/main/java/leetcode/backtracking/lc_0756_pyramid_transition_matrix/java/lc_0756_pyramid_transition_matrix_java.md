<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #756 — Pyramid Transition Matrix

### *Backtracking · Hash Table, String, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#756** | 🟡 Medium | Hash Table, String, Backtracking, Bit Manipulation | [`Solution0756_PyramidTransitionMatrix_Approach1.java`](./Solution0756_PyramidTransitionMatrix_Approach1.java) · [`Solution0756_PyramidTransitionMatrix_Approach2.java`](./Solution0756_PyramidTransitionMatrix_Approach2.java) · [`Solution0756_PyramidTransitionMatrix_Approach3.java`](./Solution0756_PyramidTransitionMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/pyramid-transition-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are stacking blocks to form a pyramid. Each block has a color, which is represented by a single letter. Each row of blocks contains **one less block** than the row beneath it and is centered on top.

To make the pyramid aesthetically pleasing, there are only specific **triangular patterns** that are allowed. A triangular pattern consists of a **single block** stacked on top of **two blocks**. The patterns are given as a list of three-letter strings `allowed`, where the first two characters of a pattern represent the left and right bottom blocks respectively, and the third character is the top block.

  * For example, `"ABC"` represents a triangular pattern with a `'C'` block stacked on top of an `'A'` (left) and `'B'` (right) block. Note that this is different from `"BAC"` where `'B'` is on the left bottom and `'A'` is on the right bottom.



You start with a bottom row of blocks `bottom`, given as a single string, that you **must** use as the base of the pyramid.

Given `bottom` and `allowed`, return `true` _if you can build the pyramid all the way to the top such that**every triangular pattern** in the pyramid is in _`allowed` _, or_`false` _otherwise_.

**Example 1:**

![](./images/lc_0756_pyramid_transition_matrix_img1.jpg)
    
    
    **Input:** bottom = "BCD", allowed = ["BCC","CDE","CEA","FFF"]
    **Output:** true
    **Explanation:** The allowed triangular patterns are shown on the right.
    Starting from the bottom (level 3), we can build "CE" on level 2 and then build "A" on level 1.
    There are three triangular patterns in the pyramid, which are "BCC", "CDE", and "CEA". All are allowed.
    

**Example 2:**

![](./images/lc_0756_pyramid_transition_matrix_img2.jpg)
    
    
    **Input:** bottom = "AAAA", allowed = ["AAB","AAC","BCD","BBE","DEF"]
    **Output:** false
    **Explanation:** The allowed triangular patterns are shown on the right.
    Starting from the bottom (level 4), there are multiple ways to build level 3, but trying all the possibilites, you will get always stuck before building level 1.
    

**Constraints:**

  * `2 <= bottom.length <= 6`
  * `0 <= allowed.length <= 216`
  * `allowed[i].length == 3`
  * The letters in all input strings are from the set `{'A', 'B', 'C', 'D', 'E', 'F'}`.
  * All the values of `allowed` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0756_PyramidTransitionMatrix_Approach1.java`](./Solution0756_PyramidTransitionMatrix_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

Imagine building a pyramid out of colored blocks, but you can't just stack them randomly - there are specific rules for which blocks can sit on top of others. You start with a bottom row of blocks, and for every two blocks side by side, there must be exactly one block that's allowed to sit on top of them according to the rules.

**Key Insight:** Instead of trying to brute force every possible combination (which would be incredibly slow), we use smart searching - we explore possibilities row by row, but remember which configurations we've already tried and failed, so we don't waste time on dead ends.

---

Build the pyramid one row at a time, and at each step, only consider colors that are allowed by the rules for the two blocks below.

The solution uses what's called **depth-first search with memoization**. Instead of blindly trying everything, we systematically build upward, and when we realize a certain row configuration can't lead to the top, we remember that fact so we don't waste time trying it again later.

> We take the bottom row and try to build the next row above it. For each pair of blocks in the current row, we look at all the possible blocks that could sit on top of them according to the rules. We combine these possibilities to create all potential next rows, then recursively try to build from each of those rows. The trick is remembering which rows we've already failed on, so we don't redo work.

The real magic happens with **memoization** - keeping track of rows we know can't reach the top. Without this, the algorithm would be painfully slow for longer rows.

> Memoization is like leaving breadcrumbs: when you discover that starting with row "ABC" can't lead to a complete pyramid, you make a note of it. Later, if you encounter "ABC" again (from a different path), you immediately know it's a dead end without having to re-explore everything above it.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- From "BCD", we can build:
  - Over "BC": possible top is "C" (from "BCC")
  - Over "CD": possible top is "E" (from "CDE")
  - This gives us next row "CE"
- From "CE", we can build:
  - Over "CE": possible top is "A" (from "CEA")
  - This gives us next row "A" (the top)
- **Answer:** true

**💠 **Example 2**

**Analysis:**
- From "AAAA", we can try building:
  - Over first "AA": could be "B" or "C"
  - Over second "AA": could be "B" or "C"
  - Over third "AA": could be "B" or "C"
  - This creates many possible next rows (like "BBB", "BBC", "BCB", etc.)
- But no matter which combination we try, we'll eventually reach a row where we can't find a valid block to put on top
- **Answer:** false

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: BUILDING THE RULE MAP</span>**

**What's happening here:**
- We create a 6x6 array because letters are only 'A' to 'F' (6 letters)
- For each allowed rule like "ABC", we convert 'A' to index 0, 'B' to index 1
- We store at map[0][1] a list containing 'C' (the allowed top block)
- This gives us O(1) access to all possible top blocks for any pair of bottom blocks

**Think of it like this:** The map is like a rulebook that says, "If you see block A on the left and block B on the right, you're allowed to put C, D, or E on top (whatever the rules say)."

---

**<span style="color:#1E90FF">STEP 2: THE MAIN DFS FUNCTION</span>**

**The recursion strategy:**
1. **Base case:** If we're down to 1 block, we've successfully built the pyramid
2. **Memoization check:** Before doing any work, check if we already know whether this row can lead to success
3. **Generate possibilities:** Find all valid next rows that could sit above the current row
4. **Try each possibility:** Recursively attempt to build the rest of the pyramid from each possible next row
5. **Remember results:** Whether we succeed or fail, remember the outcome for this row

**Why memoization is crucial:** Without it, we might explore the same row configuration hundreds of times from different paths. With memoization, once we know a row is a dead end, we never waste time on it again.

---

**<span style="color:#1E90FF">STEP 3: GENERATING POSSIBLE NEXT ROWS</span>**

**This is where the actual pyramid building happens:**
- For each pair of adjacent blocks in the current row, look up what blocks can sit on top of them
- Combine all these possibilities to create complete next rows

**Example for row "ABC":**
- Position 0 (over A and B): might allow blocks ['X', 'Y']
- Position 1 (over B and C): might allow blocks ['Z']
- We combine these to get next rows: ["XZ", "YZ"]

**Important detail:** We use `current.clone()` because we're reusing the same `current` array for efficiency. If we just added `current`, we'd be adding references to the same array that gets modified, which would give us wrong results.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/pyramid-transition-matrix/solutions/7447812/)_

```java
import java.util.*;

public class Solution0756_PyramidTransitionMatrix_Approach1 {
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        List<Character>[][] map = new List[6][6];
        Map<String, Boolean> memo = new HashMap<>();
        
        for (String al : allowed) {
            int a = al.charAt(0) - 'A';
            int b = al.charAt(1) - 'A';
            if (map[a][b] == null) map[a][b] = new ArrayList<>();
            map[a][b].add(al.charAt(2));
        }
        
        return dfs(bottom.toCharArray(), map, memo);
    }
}
```

### 💡 Approach 2: 📝 Re-worded for Clarity || DFS + Memoization || Heavy, but constraint-accepted — [`Solution0756_PyramidTransitionMatrix_Approach2.java`](./Solution0756_PyramidTransitionMatrix_Approach2.java)

#### 📝 Explanation

>## REWORDED FOR CLARITY

> **=== GOAL ===**
You are given the bottom row of a pyramid. Your task is to determine if it is possible to build the pyramid all the way to the top (where only 1 block remains).

> **=== INPUTS===**
> 1. bottom: A string representing the sequence of blocks in the base row.
> 2. allowed: A list of strings representing the rules for stacking blocks.

>**=== BUILDING RULES ===**
A pyramid is built layer by layer. If a row has N blocks, the row directly above it must have N-1 blocks.
>To determine which block can go on top, you look at the two blocks directly beneath it:
>- Let's call the left block beneath 'L'.
>- Let's call the right block beneath 'R'.
>- Let's call the new block on top 'T'.
> You can only place block 'T' on top of 'L' and 'R' if the string "LRT" exists in the 'allowed' list.

>**=== EXAMPLE LOGIC ===**
If 'allowed' contains "ABC":
>- You see an 'A' block next to a 'B' block in your current row.
>- You are allowed to place a 'C' block on top of them in the next row.

>**=== NOTE ===**
Sometimes, multiple blocks might be allowed on top of the same pair (e.g., allowed contains "ABC" and "ABD"). In this case, you can choose either 'C' or 'D'. You need to find if there is AT LEAST ONE VALID PATH of choices that allows you to complete the entire pyramid.

>=== RETURN ===
>- Return 'true' if you can successfully build valid rows all the way up to the single top block.
>- Return 'false' if you get stuck at any level (i.e., there is a pair of blocks with no valid block to put on top, or no combination leads to a full pyramid).

**Intuition**

The problem asks if *any* valid pyramid exists, not to count how many variations are possible. This structure suggests a Depth-First Search (DFS). We try to build the pyramid row by row. If we reach a point where the current row cannot support any valid next row, we backtrack.

**Approach**

1.  **State Representation**: A state is defined by the current string `bottom`.
2.  **Transitions**: For a current row `bottom`, we generate all possible `next_row` strings. A `next_row` is valid if every adjacent pair in `bottom` produces the corresponding character in `next_row` based on the `allowed` patterns.
3.  **Memoization**: We store the results of `solve(bottom)` in a map `memo[bottom] -> boolean`. If we encounter the same row configuration again, we return the stored result to avoid redundant computations.
4.  **Base Case**: If `len(bottom) == 1`, we have reached the top; return `true`.

**Complexity**

-   **Time**: $O(A^{N})$, where $N$ is the length of the bottom string and $A$ is the size of the alphabet. In the worst case, we explore a massive state space, but memoization and the "return early" nature of DFS prune the tree significantly.
-   **Space**: $O(N^2)$ for recursion depth and storing intermediate strings.

---

>### Why Bottom-Up (BFS) is Not Optimal here

>A BFS approach (Level Order Traversal) will be where you generate all possible valid rows of length N-1, then N-2, etc. However, BFS is exhaustive.

>State Explosion: BFS forces you to generate and store every possible valid row for the current level before moving to the next. If the input allows many combinations, the number of valid rows can grow exponentially, leading to Memory Limit Exceeded (MLE).

>Opportunistic vs. Exhaustive: The problem asks for a boolean result (does one path exist?). Top-Down DFS is opportunistic; it dives deep into one promising branch. If it finds a solution, it returns True immediately, skipping the computation of thousands of other potential branches that BFS would have processed unnecessarily.

_Explanation source: [original post](https://leetcode.com/problems/pyramid-transition-matrix/solutions/7447085/)_

```java
import java.util.*;

public class Solution0756_PyramidTransitionMatrix_Approach2 {
    Map<String, List<Character>> map = new HashMap<>();
    Map<String, Boolean> memo = new HashMap<>();

    public boolean pyramidTransition(String bottom, List<String> allowed) {
        for (String s : allowed) {
            String key = s.substring(0, 2);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s.charAt(2));
        }
        return solve(bottom);
    }

    private boolean solve(String bottom) {
        if (bottom.length() == 1) return true;
        if (memo.containsKey(bottom)) return memo.get(bottom);

        // Try to generate a valid next row and solve recursively
        boolean result = generateNextRow(bottom, 0, new StringBuilder());
        memo.put(bottom, result);
        return result;
    }

    // Helper to generate next row candidates (DFS within the level)
    private boolean generateNextRow(String bottom, int idx, StringBuilder currentNext) {
        if (idx == bottom.length() - 1) {
            // Full next row built, proceed to next level
            return solve(currentNext.toString());
        }

        String key = bottom.substring(idx, idx + 2);
        if (!map.containsKey(key)) return false;

        for (char val : map.get(key)) {
            currentNext.append(val);
            if (generateNextRow(bottom, idx + 1, currentNext)) return true;
            currentNext.deleteCharAt(currentNext.length() - 1); // backtrack
        }
        
        return false;
    }
}
```

### 💡 Approach 3: 🌟119ms | Beats 86.49% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0756_PyramidTransitionMatrix_Approach3.java`](./Solution0756_PyramidTransitionMatrix_Approach3.java)

#### 📝 Explanation

**🌟 Daily Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. I convert `allowed` into a fast lookup table
   `(left + right) → possible top characters`

2. I use DFS to simulate pyramid building.

3. At each step:

   * I build the **next row character by character**
   * This avoids storing huge intermediate lists

4. If I ever reach a row of length `1`, I return `true`.

5. If a row fails completely:

   * I store it in a **memo / invalid set**
   * Next time, I skip it immediately

---

_Explanation source: [original post](https://leetcode.com/problems/pyramid-transition-matrix/solutions/7447195/)_

```java
import java.util.*;

public class Solution0756_PyramidTransitionMatrix_Approach3 {
    Map<String, List<Character>> rules = new HashMap<>();
    Set<String> bad = new HashSet<>();

    public boolean pyramidTransition(String bottom, List<String> allowed) {
        for (String s : allowed) {
            rules.computeIfAbsent(s.substring(0, 2), k -> new ArrayList<>())
                 .add(s.charAt(2));
        }
        return dfs(bottom, 0, new StringBuilder());
    }

    private boolean dfs(String row, int idx, StringBuilder next) {
        if (row.length() == 1) return true;

        if (idx == row.length() - 1) {
            String nextRow = next.toString();
            if (bad.contains(nextRow)) return false;
            boolean ok = dfs(nextRow, 0, new StringBuilder());
            if (!ok) bad.add(nextRow);
            return ok;
        }

        String key = row.substring(idx, idx + 2);
        if (!rules.containsKey(key)) return false;

        for (char c : rules.get(key)) {
            next.append(c);
            if (dfs(row, idx + 1, next)) return true;
            next.deleteCharAt(next.length() - 1);
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0756_PyramidTransitionMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0756_pyramid_transition_matrix/java/Solution0756_PyramidTransitionMatrix_Approach1Test.java)
- [`Solution0756_PyramidTransitionMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0756_pyramid_transition_matrix/java/Solution0756_PyramidTransitionMatrix_Approach2Test.java)
- [`Solution0756_PyramidTransitionMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0756_pyramid_transition_matrix/java/Solution0756_PyramidTransitionMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
