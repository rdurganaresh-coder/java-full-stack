<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1411 — Number of Ways to Paint N × 3 Grid

### *Dynamic Programming · Dynamic Programming, Graph Coloring*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1411** | 🔴 Hard | Dynamic Programming, Graph Coloring | [`Solution1411_NumberOfWaysToPaintN3Grid_Approach1.java`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach1.java) · [`Solution1411_NumberOfWaysToPaintN3Grid_Approach2.java`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach2.java) · [`Solution1411_NumberOfWaysToPaintN3Grid_Approach3.java`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a `grid` of size `n x 3` and you want to paint each cell of the grid with exactly one of the three colors: **Red** , **Yellow,** or **Green** while making sure that no two adjacent cells have the same color (i.e., no two cells that share vertical or horizontal sides have the same color).

Given `n` the number of rows of the grid, return _the number of ways_ you can paint this `grid`. As the answer may grow large, the answer **must be** computed modulo `10^9 + 7`.

**Example 1:**

![](./images/lc_1411_number_of_ways_to_paint_n_3_grid_img1.png)
    
    
    **Input:** n = 1
    **Output:** 12
    **Explanation:** There are 12 possible way to paint the grid as shown.
    

**Example 2:**
    
    
    **Input:** n = 5000
    **Output:** 30228214
    

**Constraints:**

  * `n == grid.length`
  * `1 <= n <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: Just check it out 👀 — you won’t be disappointed 🔥 | Beats 100%  — [`Solution1411_NumberOfWaysToPaintN3Grid_Approach1.java`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach1.java)

#### 📝 Explanation

**Intuition**

Let's break down the problem step by step:

- **What we need**: Paint n×3 grid with 3 colors (Red, Yellow, Green) where no adjacent cells share same color
- **Key observation 1**: For any row, there are only 2 pattern types based on color distribution
- **Pattern Type 1 (Alternating)**: Colors alternate - like RYR, YRY, GRG, RGR, YGY, GYG → 6 patterns
- **Pattern Type 2 (All Different)**: All different colors - like RGB, RGY, YRG, YGR, GRY, GYR → 6 patterns
- **Critical insight**: Each pattern type can transition to next row in specific ways
- **The trick**: Track count of each pattern type, not individual patterns → saves space!

**Why only 2 types matter?**
- Alternating patterns (6 total): first and last columns same, middle different (denoted as x)
- All different patterns (6 total): all three columns different (denoted as y)
- Both types have 6 variations each, total = 12 ways for first row

---

**Approach**

Breaking down the solution into clear steps:

**Step 1: Identify Pattern Types**
- **Type x (Alternating)**: 6 patterns (first and last column same)
- **Type y (All Different)**: 6 patterns (all three columns different)
- First row: `x = 6`, `y = 6`

**Step 2: Find Transition Rules**
- **x (Alternating) → next row**: Can form 3 Alternating + 2 All Different patterns
- **y (All Different) → next row**: Can form 2 Alternating + 2 All Different patterns

**Step 3: Dynamic Programming**
- For each row from 2 to n:
  - `new_x = (3 × x + 2 × y) % MOD`
  - `new_y = (2 × x + 2 × y) % MOD`
  - Update counts for next iteration

**Step 4: Calculate Final Answer**
- Total ways = `x + y`

**Why this works:**
- We only track pattern type counts, not individual patterns
- Transition rules are mathematically derived from valid color combinations
- DP builds answer row by row in O(n) time

---

**Algorithms Used**

**Primary Technique:** Dynamic Programming + Pattern Recognition

**Breakdown:**
- **Pattern Classification**: Group 12 patterns into 2 types (x: Alternating and y: All Different)
- **State Transition**: Calculate next row possibilities from current row
- **Space Optimization**: Only track 2 variables instead of all 12 patterns

---

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

---

**Alternative Approaches & Optimizations**

**Other techniques to solve this problem:**
1. Matrix Exponentiation - O(log n) time using matrix multiplication
2. Recursive DP with Memoization - O(n) time but O(n) space
3. Brute Force with Backtracking - O(3^(3n)) time (too slow)
4. State Machine DP - Track all 12 patterns separately
5. Combinatorics Formula - Direct mathematical formula (complex derivation)

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/solutions/7460568/)_

```java
import java.util.*;

public class Solution1411_NumberOfWaysToPaintN3Grid_Approach1 {
    public int numOfWays(int n) {
        final int MOD = 1000000007;
        long x = 6, y = 6;
        
        for (int i = 2; i <= n; i++) {
            long new_x = (3 * x + 2 * y) % MOD;
            long new_y = (2 * x + 2 * y) % MOD;
            x = new_x;
            y = new_y;
        }
        
        return (int)((x + y) % MOD);
    }
}
```

### 💡 Approach 2: ✅ CLEAN CODE ✅ ⚡ Time: O(N) Space: O(1) ⚡ EXPLAINED — [`Solution1411_NumberOfWaysToPaintN3Grid_Approach2.java`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach2.java)

#### 📝 Explanation

Primarily coded in **Java**. Time/Space complexity for other codes may vary. Have used AI for this creation.

**What this code does?**

> 1. The code counts how many ways to color an n × 3 grid using 3 colors.
> 2. Adjacent cells (horizontal or vertical) cannot have the same color.
> 2. Each row can only be colored in two valid pattern types.
> 2. Pattern A (ABA): first and third cells have the same color.
> 2. Pattern B (ABC): all three cells have different colors.
> 2. A stores the number of ways ending with pattern ABA.
> 2. B stores the number of ways ending with pattern ABC.
> 2. For each new row, valid transitions update A and B.
> 2. The final answer is A + B, modulo 1e9 + 7.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/solutions/7460522/)_

```java
import java.util.*;

public class Solution1411_NumberOfWaysToPaintN3Grid_Approach2 {
    public int numOfWays(int n) {
        final int MOD = 1_000_000_007;
        long A = 6, B = 6;
        
        for (int i = 2; i <= n; i++) {
            long newA = (2 * A + 2 * B) % MOD;
            long newB = (2 * A + 3 * B) % MOD;
            A = newA;
            B = newB;
        }
        
        return (int) ((A + B) % MOD);
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1411_NumberOfWaysToPaintN3Grid_Approach3.java`](./Solution1411_NumberOfWaysToPaintN3Grid_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have a grid with `n` rows and 3 columns that we need to paint using three colors (Red, Yellow, Green) with one simple rule: **adjacent cells cannot share the same color**. Adjacent means sharing a side—either horizontally within the same row or vertically between rows.

**Key Insight:** Instead of brute-forcing all possible colorings (which would be impossibly slow for large `n`), we realize that each row's coloring pattern depends only on the row above it. Surprisingly, there are only two types of valid row patterns when you have exactly 3 columns.

---

Look, when you think about painting one row of 3 cells with no adjacent same colors horizontally, there are really just two categories of patterns:

1. **ABA pattern** - where the first and last cells share the same color, and the middle one is different (like Red, Yellow, Red)
2. **ABC pattern** - where all three cells are different colors (like Red, Yellow, Green)

For a single row (n=1), there are 6 of each type, giving us the 12 total ways mentioned in the example.

The real magic happens when we add more rows. Each new row's pattern depends on the row above it because of vertical constraints. So instead of counting everything from scratch each time, we build up from the bottom.

> We track two numbers: how many ways to paint `i` rows where the last row is ABA type, and how many where the last row is ABC type. Then we use recurrence relations to build up to `n` rows.

The recurrence comes from figuring out how many valid next rows you can place under each type:
- If the current row is ABA, you can put 3 different ABA patterns or 2 different ABC patterns below it
- If the current row is ABC, you can put 2 different ABA patterns or 2 different ABC patterns below it

---

**EXAMPLES OF WORK**

**💠 **Example 1: n = 1**

**Analysis:**
- With just one row, we only worry about horizontal neighbors
- First cell: 3 choices
- Second cell: 2 choices (can't match first)
- Third cell: 2 choices (can't match second, but can match first)
- Total: 3 × 2 × 2 = 12 ways
- **Answer:** 12

**💠 **Example 2: n = 2**

**Analysis:**
- Start with the 12 possible first rows
- For each first row type (ABA or ABC), count how many valid second rows exist
- For ABA first row: 5 valid second rows (3 ABA + 2 ABC)
- For ABC first row: 4 valid second rows (2 ABA + 2 ABC)
- Total: 6 × 5 + 6 × 4 = 54 ways
- **Answer:** 54

**💠 **Example 3: n = 5000**

**Analysis:**
- Too large to compute manually
- Use recurrence relations with modulo arithmetic
- **Answer:** 30228214 (mod 10⁹+7)

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETUP AND MODULO CONSTANT</span>**

**What's happening here:**
- `MOD` is 1,000,000,007 - a large prime number commonly used in competitive programming to keep numbers manageable
- `aba` and `abc` represent our two states:
  - `aba`: number of ways to paint current grid where last row is ABA type
  - `abc`: number of ways to paint current grid where last row is ABC type
- For 1 row (n=1): 6 ABA patterns + 6 ABC patterns = 12 total ways

**Why long instead of int?** Because intermediate calculations might exceed 2 billion before we apply modulo.

---

**<span style="color:#1E90FF">STEP 2: THE MAIN ITERATION LOOP</span>**

**What's happening here:**
- We're building up from 1 row to `n` rows
- Each iteration adds one more row to the bottom of our grid
- The recurrence formulas come from careful counting:
  - `new_aba = 3*aba + 2*abc`: If last row was ABA, 3 ways to add another ABA row below; if last was ABC, 2 ways to add ABA below
  - `new_abc = 2*aba + 2*abc`: If last row was ABA, 2 ways to add ABC below; if last was ABC, 2 ways to add ABC below

**Visual example of transitions:**
- Current row: ABA (Red, Yellow, Red)
  Valid next rows (ABA type):
  1. Yellow, Red, Yellow
  2. Yellow, Green, Yellow
  3. Green, Red, Green
  Valid next rows (ABC type):
  1. Yellow, Red, Green
  2. Green, Red, Yellow

- Current row: ABC (Red, Yellow, Green)
  Valid next rows (ABA type):
  1. Yellow, Red, Yellow
  2. Green, Red, Green
  Valid next rows (ABC type):
  1. Yellow, Green, Red
  2. Green, Yellow, Red

**Why we take modulo each step:** To prevent integer overflow and keep numbers within bounds.

---

**<span style="color:#1E90FF">STEP 3: RETURNING THE FINAL ANSWER</span>**

**What's happening here:**
- After building all `n` rows, we add both possibilities (last row being ABA or ABC)
- Apply one final modulo operation to ensure the result is within the required range
- Cast back to `int` since the method signature returns `int`

**The final check:** For `n=1`, we get (6 + 6) % MOD = 12 ✓
For `n=2`, we get (30 + 24) % MOD = 54 ✓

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/solutions/7461777/)_

```java
import java.util.*;

public class Solution1411_NumberOfWaysToPaintN3Grid_Approach3 {
    public int numOfWays(int n) {
        int MOD = (int)1e9 + 7;  // → Define the modulo value for large numbers
        
        long aba = 6, abc = 6;   // → Base case: for n=1, we have 6 ABA patterns and 6 ABC patterns
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1411_NumberOfWaysToPaintN3Grid_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1411_number_of_ways_to_paint_n_3_grid/java/Solution1411_NumberOfWaysToPaintN3Grid_Approach1Test.java)
- [`Solution1411_NumberOfWaysToPaintN3Grid_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1411_number_of_ways_to_paint_n_3_grid/java/Solution1411_NumberOfWaysToPaintN3Grid_Approach2Test.java)
- [`Solution1411_NumberOfWaysToPaintN3Grid_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1411_number_of_ways_to_paint_n_3_grid/java/Solution1411_NumberOfWaysToPaintN3Grid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
