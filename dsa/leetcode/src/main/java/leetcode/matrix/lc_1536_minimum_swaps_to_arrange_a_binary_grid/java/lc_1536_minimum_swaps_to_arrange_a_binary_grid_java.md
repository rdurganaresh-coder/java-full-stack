<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1536 — Minimum Swaps to Arrange a Binary Grid

### *Matrices & Grids · Array, Greedy, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1536** | 🟡 Medium | Array, Greedy, Matrix | [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1.java`](./Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1.java) · [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2.java`](./Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2.java) · [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3.java`](./Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` binary `grid`, in one step you can choose two **adjacent rows** of the grid and swap them.

A grid is said to be **valid** if all the cells above the main diagonal are **zeros**.

Return _the minimum number of steps_ needed to make the grid valid, or **-1** if the grid cannot be valid.

The main diagonal of a grid is the diagonal that starts at cell `(1, 1)` and ends at cell `(n, n)`.

**Example 1:**

![](./images/lc_1536_minimum_swaps_to_arrange_a_binary_grid_img1.jpg)
    
    
    **Input:** grid = [[0,0,1],[1,1,0],[1,0,0]]
    **Output:** 3
    

**Example 2:**

![](./images/lc_1536_minimum_swaps_to_arrange_a_binary_grid_img2.jpg)
    
    
    **Input:** grid = [[0,1,1,0],[0,1,1,0],[0,1,1,0],[0,1,1,0]]
    **Output:** -1
    **Explanation:** All rows are similar, swaps have no effect on the grid.
    

**Example 3:**

![](./images/lc_1536_minimum_swaps_to_arrange_a_binary_grid_img3.jpg)
    
    
    **Input:** grid = [[1,0,0],[1,1,0],[1,1,1]]
    **Output:** 0
    

**Constraints:**

  * `n == grid.length` `== grid[i].length`
  * `1 <= n <= 200`
  * `grid[i][j]` is either `0` or `1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1.java`](./Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1.java)

```java
import java.util.*;

public class Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1 {

    public int minSwaps(int[][] grid) {
        int n = grid.length;
        int[] pos = new int[n];
        Arrays.fill(pos, -1);
        for (int i = 0; i < n; ++i) {
            for (int j = n - 1; j >= 0; --j) {
                if (grid[i][j] == 1) {
                    pos[i] = j;
                    break;
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int k = -1;
            for (int j = i; j < n; ++j) {
                if (pos[j] <= i) {
                    ans += j - i;
                    k = j;
                    break;
                }
            }
            if (k >= 0) {
                for (int j = k; j > i; --j) {
                    int temp = pos[j];
                    pos[j] = pos[j - 1];
                    pos[j - 1] = temp;
                }
            } else {
                return -1;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: ⭐ Understand in 2 Minutes | Count → Find → Swap | 100% Beats — [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2.java`](./Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2.java)

#### 📝 Explanation

**Intuition**

- To make the grid valid, every row i must have at least (n - i - 1) trailing zeros. Because:
  - Row 0 → needs n-1 zeros
  - Row 1 → needs n-2 zeros
  - Row 2 → needs n-3 zeros
  - ...
  - Last row → needs 0 zeros
- So instead of swapping the whole grid, we:
  - Count trailing zeros in each row.
  - Try to place a valid row at each position.
  - If a valid row is below, bring it up using adjacent swaps.
  - Count swaps.
  - If no row satisfies requirement → return -1.
**Approach**

- Create array zeros[] storing trailing zeros of each row.
- For each index i:
  - Required zeros = n - i - 1
  - Find first row j ≥ i where zeros[j] >= required
  - If not found → return -1
  - Move row j to i using adjacent swaps
  - Add swaps to answer
- Return total swaps
- This works because:
  - We greedily fix rows from top to bottom.
  - Bringing the closest valid row minimizes swaps.

**Complexity**

- Time complexity: O(n²)
- Space complexity: O(n)

**Example**

**Greedy Solution Walkthrough (n = 3)**

**Input**

**Step 1: Count trailing zeros**

**Step 2: Requirement per position (n - i - 1)**

**Step 3: Greedy simulation**

**Final Grid**

Total Swaps = 3

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/solutions/7618778/)_

```java
import java.util.*;

public class Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2 {
    public int minSwaps(int[][] grid) {
        int n = grid.length;
        int[] zeros = new int[n];
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = n - 1; j >= 0 && grid[i][j] == 0; j--) {
                count++;
            }
            zeros[i] = count;
        }

        int swaps = 0;

        for (int i = 0; i < n; i++) {
            int needed = n - i - 1;
            int j = i;
            while (j < n && zeros[j] < needed) j++;

            if (j == n) return -1;
            while (j > i) {
                int temp = zeros[j];
                zeros[j] = zeros[j - 1];
                zeros[j - 1] = temp;
                j--;
                swaps++;
            }
        }

        return swaps;
    }
}
```

### 💡 Approach 3: 🔥 Naruto Beats 100% Video Short Super Simple🔥 — [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3.java`](./Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3.java)

#### 📝 Explanation

**Understand The Question**

You have a square grid.

You can only:
👉 Swap **adjacent rows**

Goal:
Make sure everything **above the diagonal** is 0.

---

**What Does “Above Diagonal” Mean?**

So:

* Row 0 → needs 2 zeros at the end
* Row 1 → needs 1 zero at the end
* Row 2 → needs 0 zeros

👉 That’s the only rule.

We only care about **how many zeros are at the end of each row**.

---

**Why Only Trailing Zeros Matter?**

Because the cells that must be zero are always on the **right side** of each row.

So we convert each row into:

That simplifies the problem.

---

**Example (Step-by-Step)**

**Grid:**

**Count trailing zeros**

So we store:

**Required Zeros Per Row**

For n = 3:

Formula:

**Step-by-step (with grids)**

**Step 0 — Swapping row 2 upward**

Initial:

Swap rows **2 ↔ 1**:

Swap rows **1 ↔ 0**:

New trailing order:

Now,

**Step 1 — Swapping row 2 upward**

Current grid:

Swap rows **2 ↔ 1**:

New trailing order:

Now,

**Step 2 — No change (need = 0)**

Grid stays:

Trailing stays:

**✔ Total swaps = 3**

---
---

**🍥 Extra: Naruto Analogy for Those Who Like It**

> (Skip if not interested)

**Forest of Death – Tower Climb Ordering**

Team 7 reaches the **Central Tower**.
Inside, several teams stand in a hallway of **locked floors**, each floor requiring a minimum number of scrolls.

**Naruto:**
“EH!? These floors need different numbers of scrolls!?”

**Sakura:**
“Yeah. The higher the floor, the **more scrolls** you need.
Floor 0 needs **2**,
Floor 1 needs **1**,
Floor 2 needs **0**.”

**Sasuke:**
“So we check how many scrolls each team has.
Team A has 2…
Team B has 0…
Team C has 1…”

**Kakashi:**
“And now put the team with **enough scrolls** at each floor.
But—”

**Naruto:**
“—we can only move teams **upward one step at a time**!?”

**Kakashi:**
“Exactly. No skipping. Each step is one ‘swap.’”

Teams start moving:

**Sakura:**
“Floor 0 needs a 2-scroll team.
Team A is at the back… move them up… step by step.”

**Naruto:**
“This is slow!”

**Sasuke:**
“That’s the rule. Adjacent moves only.”

They place each team at the correct floor, one requirement at a time.

**Kakashi:**
“If a floor needs a 2-scroll team and none exist…
you fail the exam.”

**Naruto:**
“Got it!
We’re just finding a team that meets the requirement and pushing them up!”

**Kakashi:**
“Exactly. Same thing your grid does.”

**Table Showing the Steps**

Teams are represented as their scroll counts: [2, 0, 1]
Exactly like your trailing-zero list.

| Floor (Position) | Need | Found at Row | Swaps | New Order |
| ---------------- | ---- | ------------ | ----- | --------- |
| 0                | 2    | 2            | 2     | [2, 0, 1] |
| 1                | 1    | 2            | 1     | [2, 1, 0] |
| 2                | 0    | 2            | 0     | [2, 1, 0] |

This is exactly the action Team 7 saw inside the Tower —
**find the team with enough scrolls → move them upward step-by-step → lock the floor → continue.**

>**Just like Naruto’s teams needed enough scrolls to reach each floor and were moved upward step-by-step, we move rows upward using swaps until each row meets the trailing-zero requirement.**

---
---

**Full Flow**

---

**Complexity Analysis**

Time Complexity:

Because for each row, we may scan and swap.

Space Complexity:

For storing trailing zero counts.

---

**Upvote If It Helped 👍**

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/solutions/7618781/)_

```java
import java.util.*;

public class Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3 {
    public int minSwaps(int[][] grid) {
        int n = grid.length;
        int[] trailing = new int[n];

        // Count trailing zeros
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = n - 1; j >= 0; j--) {
                if (grid[i][j] == 0) count++;
                else break;
            }
            trailing[i] = count;
        }

        int swaps = 0;

        for (int i = 0; i < n; i++) {
            int required = n - 1 - i;
            int j = i;

            // Find suitable row
            while (j < n && trailing[j] < required) {
                j++;
            }

            if (j == n) return -1; // no valid row meets requirement

            // Bubble row upward using adjacent swaps
            while (j > i) {
                int temp = trailing[j];
                trailing[j] = trailing[j - 1];
                trailing[j - 1] = temp;
                swaps++;
                j--;
            }
        }

        return swaps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1536_minimum_swaps_to_arrange_a_binary_grid/java/Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach1Test.java)
- [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1536_minimum_swaps_to_arrange_a_binary_grid/java/Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2Test.java)
- [`Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1536_minimum_swaps_to_arrange_a_binary_grid/java/Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
