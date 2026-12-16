<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1931 — Painting a Grid With Three Different Colors

### *Dynamic Programming · Dynamic Programming, Graph Coloring*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1931** | 🔴 Hard | Dynamic Programming, Graph Coloring | [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach1.java`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach1.java) · [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach2.java`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach2.java) · [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach3.java`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach3.java) | [Open Problem](https://leetcode.com/problems/painting-a-grid-with-three-different-colors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `m` and `n`. Consider an `m x n` grid where each cell is initially white. You can paint each cell **red** , **green** , or **blue**. All cells **must** be painted.

Return _the number of ways to color the grid with**no two adjacent cells having the same color**_. Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1931_painting_a_grid_with_three_different_colors_img1.png)
    
    
    **Input:** m = 1, n = 1
    **Output:** 3
    **Explanation:** The three possible colorings are shown in the image above.
    

**Example 2:**

![](./images/lc_1931_painting_a_grid_with_three_different_colors_img2.png)
    
    
    **Input:** m = 1, n = 2
    **Output:** 6
    **Explanation:** The six possible colorings are shown in the image above.
    

**Example 3:**
    
    
    **Input:** m = 5, n = 5
    **Output:** 580986
    

**Constraints:**

  * `1 <= m <= 5`
  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach1.java`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach1.java)

```java
import java.util.*;

public class Solution1931_PaintingAGridWithThreeDifferentColors_Approach1 {

    static final int mod = 1000000007;

    public int colorTheGrid(int m, int n) {
        // Hash mapping stores all valid coloration schemes for a single row that meet the requirements
        Map<Integer, List<Integer>> valid = new HashMap<>();
        // Enumerate masks that meet the requirements within the range [0, 3^m)
        int maskEnd = (int) Math.pow(3, m);
        for (int mask = 0; mask < maskEnd; ++mask) {
            List<Integer> color = new ArrayList<>();
            int mm = mask;
            for (int i = 0; i < m; ++i) {
                color.add(mm % 3);
                mm /= 3;
            }
            boolean check = true;
            for (int i = 0; i < m - 1; ++i) {
                if (color.get(i).equals(color.get(i + 1))) {
                    check = false;
                    break;
                }
            }
            if (check) {
                valid.put(mask, color);
            }
        }

        // Preprocess all (mask1, mask2) binary tuples, satisfying mask1 and mask2 When adjacent rows, the colors of the two cells in the same column are different
        Map<Integer, List<Integer>> adjacent = new HashMap<>();
        for (int mask1 : valid.keySet()) {
            for (int mask2 : valid.keySet()) {
                boolean check = true;
                for (int i = 0; i < m; ++i) {
                    if (
                        valid.get(mask1).get(i).equals(valid.get(mask2).get(i))
                    ) {
                        check = false;
                        break;
                    }
                }
                if (check) {
                    adjacent
                        .computeIfAbsent(mask1, k -> new ArrayList<>())
                        .add(mask2);
                }
            }
        }

        Map<Integer, Integer> f = new HashMap<>();
        for (int mask : valid.keySet()) {
            f.put(mask, 1);
        }
        for (int i = 1; i < n; ++i) {
            Map<Integer, Integer> g = new HashMap<>();
            for (int mask2 : valid.keySet()) {
                for (int mask1 : adjacent.getOrDefault(
                    mask2,
                    new ArrayList<>()
                )) {
                    g.put(
                        mask2,
                        (g.getOrDefault(mask2, 0) + f.getOrDefault(mask1, 0)) %
                        mod
                    );
                }
            }
            f = g;
        }

        int ans = 0;
        for (int num : f.values()) {
            ans = (ans + num) % mod;
        }
        return ans;
    }
}
```

### 💡 Approach 2: DP In-Depth |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach2.java`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given two integers `n` and `m`.
- Considering a grid of `m * n`, we can paint the rows and column with any of the three colours - **red, green or blue**.
- We need to find the number of patterns to paint the grid such that no adjacent cells of the grid have the same color.
- As this value can be very large so its supposed to be returned **modulo** `1e9 + 7`
---
**🚀 Using DP**

- Let's start with the step-wise approach for solving this problem :
**1️⃣ Step 1 → Counting Total Possible Ways**

- The number of ways to color a column is $$3^m$$ as let's say we have a column of size 4, the possible ways to use 3 colors would be.

---
**2️⃣ Step 2 → Removing Invalid Column Patterns**

- We simply now eliminate the patterns from the **total count** in which we are **colouring adjacent columns with the same colour**.

- Here basically for the first column, `pattern[0][0] == pattern[0][1]`, so we count it as `invalid` as **adjacent column cells** have **same color**.
- For the valid column coloring patterns, we store them in an array `good`.
---
**3️⃣ Step 3 → Removing Invalid Row Patterns**

- Now we traverse over the `m` rows from our `good` array and check for patterns where adjacent cells have the same color.
- Well the `good` array consists of valid columns so how do we check for rows here?
    - We have let's say two adjacent column patterns `X` and `Y`, so we check whether these two adjacent columns have any same color on adjacent cells.
- If they've the **same color** then we count them as **invalid** and set `rowValid[i][j] = 0`, else we count it as valid.
- For 2 columns `X` & `Y` we basically check like this :

- And here if any one of the **same conditions** is true then we count it as **invalid**, else its a valid pattern.
---
**4️⃣ Step 4 → DP over Columns**

- We now traverse over the `n` columns with `col`.
- We define `dp[col][X]` as the number of ways to color columns `[1...col]`, ending with pattern `X` at the column `col`.
- So now what we do is that for each column `X`, we look for every possible column `Y`, that is, what columns can we place next to `X` which would keep the coloring between adjacent cells unequal.
- So this is how our check looks like for let's say `n = 1 & m = 4` case,

- Here all the columns have unequal adjacents which were filtered out due to `Step 2`, now we simply check for all valid columns `Y` for our each column `X`.
---
**5️⃣ Step 5 → Summing Up Possible Ways**

- Now we simply sum up all the possible ways after filling `dp` upto column `n` and return the modulo `1e9 + 7` value of this as asked in the problem statement..
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/painting-a-grid-with-three-different-colors/solutions/6754794/)_

```java
import java.util.*;

public class Solution1931_PaintingAGridWithThreeDifferentColors_Approach2 {
    public int colorTheGrid(int m, int n) {
        final int mod = 1_000_000_007;
        int total = 1;
        for (int i = 0; i < m; i++) total *= 3;
        int[][] dp = new int[n+1][total];
        int[][] rowValid = new int[total][total];
        List<Integer> good = new ArrayList<>();
        List<Integer>[] pattern = new ArrayList[total];
        for (int i = 0; i < total; i++) pattern[i] = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            int val = i, valid = 1;
            for (int j = 0; j < m; j++) {
                pattern[i].add(val % 3);
                val /= 3;
            }
            for (int j = 1; j < m; j++) if (pattern[i].get(j).equals(pattern[i].get(j-1))) valid = 0;
            if (valid == 1) good.add(i);
        }
        for (int i : good) dp[1][i] = 1;
        for (int i : good) {
            for (int j : good) {
                rowValid[i][j] = 1;
                for (int k = 0; k < m; k++) if (pattern[i].get(k).equals(pattern[j].get(k))) rowValid[i][j] = 0;
            }
        }
        for (int col = 2; col <= n; col++) {
            for (int i : good) {
                long sum = 0;
                for (int j : good) if (rowValid[i][j] == 1) sum += dp[col-1][j];
                dp[col][i] = (int)(sum % mod);
            }
        }
        long ans = 0;
        for (int i = 0; i < total; i++) ans += dp[n][i];
        return (int)(ans % mod);
    }
}
```

### 💡 Approach 3: ✔️ Optimized Solution & Detail Explanation ✔️ | 🌟 O(N * K²) 🌟 | 🔥 DP + DFS + MA 🔥 — [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach3.java`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach3.java)

#### 📝 Explanation

---

---

---

**💡 Intuition**

The problem asks us to `count` how many ways to `color` an `m × n` **grid with 3 colors**, such that no **two adjacent cells** have the same `color`. Instead of **brute forcing the entire grid** we cleverly consider columns **one by one**. For each column, we list all valid `color` configurations that **obey the vertical adjacency rule**. Then, for **two consecutive columns**, we check which column **configurations can be placed side-by-side without violating the horizontal adjacency rule**. Using these valid `states` and transitions, we apply **dynamic programming** across columns to `count` all `valid` grid colorings **efficiently**.

**📜🔢 Approach**

`Step 1` **Generate all valid column states**

- Each `state` represents a **vertical arrangement of colors** in a column.
- A `valid` column `state` has no two **adjacent rows** with the same color.
- Use a **recursive** or **iterative** approach to generate all these valid states.

`Step 2` **Build transitions between states**

- Two column states `a` and `b` are compatible if **no cells in the same row** have the same `color`.
- For each `valid` state `a`, find all states `b` that are **compatible** with it.
- Store these **compatible states** as transitions for **quick lookup**.

`Step 3` **Initialize DP**

- Start with the first `column`.
- The number of ways to `color` the first **column** using each valid state is `1`.

`Step 4` **DP across columns**

- For each next **column**
    - For each previous **column** state `prev`, and each compatible `next` state next

        - Add the `count` of ways to form `prev` to `next`.
        - Take `modulo` to avoid **overflow**.

`Step 5` **Sum results**

- After processing all **columns**, `sum` the ways for all **states** in the last `column`.
- Return this sum modulo `MOD`.

**⏳📊 Complexity**

- Time complexity  : $$O(N * K²)$$
- Space complexity : $$O(K)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/painting-a-grid-with-three-different-colors/solutions/6754881/)_

```java
import java.util.*;

public class Solution1931_PaintingAGridWithThreeDifferentColors_Approach3 
{
    private static final int MOD = 1_000_000_007;

    public int colorTheGrid(int m, int n) 
    {
        // Step 1: Generate all valid column states (no same color in adjacent rows)
        List<int[]> states = new ArrayList<>();
        generateStates(m, new int[m], 0, states);

        // Step 2: Build transitions between states (no same color in same row)
        Map<String, List<String>> transitions = new HashMap<>();
        for (int[] a : states) 
        {
            String keyA = Arrays.toString(a);
            transitions.putIfAbsent(keyA, new ArrayList<>());
        
            for (int[] b : states) 
            {
                if (isCompatible(a, b)) 
                {
                    transitions.get(keyA).add(Arrays.toString(b));
                }
            }
        }

        // Step 3: Initialize DP for the first column (each valid state counts as 1)
        Map<String, Integer> dp = new HashMap<>();
        for (int[] state : states) 
        {
            dp.put(Arrays.toString(state), 1);
        }

        // Step 4: DP over columns - count ways to build columns sequentially
        for (int col = 1; col < n; col++) 
        {
            Map<String, Integer> newDp = new HashMap<>();
            for (String prev : dp.keySet()) 
            {
                int count = dp.get(prev);
                for (String next : transitions.get(prev)) 
                {
                    newDp.put(next, (newDp.getOrDefault(next, 0) + count) % MOD);
                }
            }

            dp = newDp;
        }

        // Step 5: Sum all possible final column configurations
        int result = 0;
        for (int val : dp.values()) 
        {
            result = (result + val) % MOD;
        }
        
        return result;
    }

    // Generate all valid columns with no adjacent cells of same color vertically
    private void generateStates(int m, int[] current, int row, List<int[]> states) 
    {
        if (row == m) 
        {
            states.add(Arrays.copyOf(current, m));
            return;
        }
        
        for (int color = 1; color <= 3; color++) 
        {
            if (row > 0 && current[row - 1] == color)
            {
                continue;  // avoid vertical conflict
            } 
            
            current[row] = color;
            generateStates(m, current, row + 1, states);
        }
    }

    // Check if two columns are compatible horizontally (no same color in any row)
    private boolean isCompatible(int[] a, int[] b) 
    {
        for (int i = 0; i < a.length; i++) 
        {
            if (a[i] == b[i])
            {
                return false;
            } 
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1931_painting_a_grid_with_three_different_colors/java/Solution1931_PaintingAGridWithThreeDifferentColors_Approach1Test.java)
- [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1931_painting_a_grid_with_three_different_colors/java/Solution1931_PaintingAGridWithThreeDifferentColors_Approach2Test.java)
- [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1931_painting_a_grid_with_three_different_colors/java/Solution1931_PaintingAGridWithThreeDifferentColors_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
