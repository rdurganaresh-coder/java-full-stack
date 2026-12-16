<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1659 — Maximize Grid Happiness

### *Dynamic Programming · Dynamic Programming, Bit Manipulation, Memoization, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1659** | 🔴 Hard | Dynamic Programming, Bit Manipulation, Memoization, Bitmask | [`Solution1659_MaximizeGridHappiness_Approach1.java`](./Solution1659_MaximizeGridHappiness_Approach1.java) · [`Solution1659_MaximizeGridHappiness_Approach2.java`](./Solution1659_MaximizeGridHappiness_Approach2.java) · [`Solution1659_MaximizeGridHappiness_Approach3.java`](./Solution1659_MaximizeGridHappiness_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-grid-happiness/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given four integers, `m`, `n`, `introvertsCount`, and `extrovertsCount`. You have an `m x n` grid, and there are two types of people: introverts and extroverts. There are `introvertsCount` introverts and `extrovertsCount` extroverts.

You should decide how many people you want to live in the grid and assign each of them one grid cell. Note that you **do not** have to have all the people living in the grid.

The **happiness** of each person is calculated as follows:

  * Introverts **start** with `120` happiness and **lose** `30` happiness for each neighbor (introvert or extrovert).
  * Extroverts **start** with `40` happiness and **gain** `20` happiness for each neighbor (introvert or extrovert).



Neighbors live in the directly adjacent cells north, east, south, and west of a person's cell.

The **grid happiness** is the **sum** of each person's happiness. Return _the**maximum possible grid happiness**._

**Example 1:**

![](./images/lc_1659_maximize_grid_happiness_img1.png)
    
    
    **Input:** m = 2, n = 3, introvertsCount = 1, extrovertsCount = 2
    **Output:** 240
    **Explanation:** Assume the grid is 1-indexed with coordinates (row, column).
    We can put the introvert in cell (1,1) and put the extroverts in cells (1,3) and (2,3).
    - Introvert at (1,1) happiness: 120 (starting happiness) - (0 * 30) (0 neighbors) = 120
    - Extrovert at (1,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
    - Extrovert at (2,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
    The grid happiness is 120 + 60 + 60 = 240.
    The above figure shows the grid in this example with each person's happiness. The introvert stays in the light green cell while the extroverts live on the light purple cells.
    

**Example 2:**
    
    
    **Input:** m = 3, n = 1, introvertsCount = 2, extrovertsCount = 1
    **Output:** 260
    **Explanation:** Place the two introverts in (1,1) and (3,1) and the extrovert at (2,1).
    - Introvert at (1,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
    - Extrovert at (2,1) happiness: 40 (starting happiness) + (2 * 20) (2 neighbors) = 80
    - Introvert at (3,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
    The grid happiness is 90 + 80 + 90 = 260.
    

**Example 3:**
    
    
    **Input:** m = 2, n = 2, introvertsCount = 4, extrovertsCount = 0
    **Output:** 240
    

**Constraints:**

  * `1 <= m, n <= 5`
  * `0 <= introvertsCount, extrovertsCount <= min(m * n, 6)`

---

## ☕ Java Solutions

### 💡 Approach 1: 1659. Maximize Grid Happiness solution in java🎊, beats 💯% — [`Solution1659_MaximizeGridHappiness_Approach1.java`](./Solution1659_MaximizeGridHappiness_Approach1.java)

```java
import java.util.*;

public class Solution1659_MaximizeGridHappiness_Approach1 {
    private int m, n;
    private int totalCells;
    private int maxMask;
    private int topPower;
    private int[][][][] memo;
    private final int[][] pairScore = {
        {0, 0, 0},
        {0, -60, -10},
        {0, -10, 40}
    };
    public int getMaxGridHappiness(
        int m, int n, int introvertsCount, int extrovertsCount) {
        if (m < n) {
            int temp = m;
            m = n;
            n = temp;
        }
        this.m = m;
        this.n = n;
        this.totalCells = m * n;
        maxMask = 1;
        for (int i = 0; i < n; i++) 
            maxMask *= 3;
        topPower = 1;
        for (int i = 1; i < n; i++) 
            topPower *= 3;
        memo = new int[totalCells][introvertsCount + 1][extrovertsCount + 1][maxMask];
        for (int pos = 0; pos < totalCells; pos++) {
            for (int intro = 0; intro <= introvertsCount; intro++) {
                for (int extro = 0; extro <= extrovertsCount; extro++) 
                    Arrays.fill(memo[pos][intro][extro], -1);
            }
        }
        return dfs(0, introvertsCount, extrovertsCount, 0);
    }
    private int dfs(int pos, int introLeft, int extroLeft, int mask) {
        if (pos == totalCells) return 0;
        if (memo[pos][introLeft][extroLeft][mask] != -1) return memo[pos][introLeft][extroLeft][mask];
        int col = pos % n;
        int top = mask / topPower;
        int left = (col == 0) ? 0 : mask % 3;
        int shiftedMask = (mask % topPower) * 3;
        int best = dfs(pos + 1, introLeft, extroLeft, shiftedMask);
        if (introLeft > 0) {
            int gain = 120 + pairScore[1][top] + pairScore[1][left];
            best = Math.max(best, gain + dfs(pos + 1, introLeft - 1, extroLeft, shiftedMask + 1)
            );
        }
        if (extroLeft > 0) {
            int gain = 40 + pairScore[2][top] + pairScore[2][left];
            best = Math.max( best, gain + dfs(pos + 1, introLeft, extroLeft - 1, shiftedMask + 2)
            );
        }
        memo[pos][introLeft][extroLeft][mask] = best;
        return best;
    }
}
```

### 💡 Approach 2: Java solution — [`Solution1659_MaximizeGridHappiness_Approach2.java`](./Solution1659_MaximizeGridHappiness_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-grid-happiness/solutions/7588051/)_

```java
import java.util.*;

public class Solution1659_MaximizeGridHappiness_Approach2 {

    int m, n;
    Map<String, Integer> memo = new HashMap<>();
    List<int[]> masks = new ArrayList<>();
    List<Integer> maskIntro = new ArrayList<>();
    List<Integer> maskExtro = new ArrayList<>();
    List<Integer> innerScore = new ArrayList<>();

    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        this.m = m;
        this.n = n;

        int maxMask = (int) Math.pow(3, n);

        // Precompute all row masks
        for (int mask = 0; mask < maxMask; mask++) {
            int[] cells = decode(mask);
            masks.add(cells);

            int intro = 0, extro = 0;
            int score = 0;

            for (int i = 0; i < n; i++) {
                if (cells[i] == 1) {
                    intro++;
                    score += 120;
                }
                if (cells[i] == 2) {
                    extro++;
                    score += 40;
                }

                if (i > 0) {
                    score += interaction(cells[i], cells[i - 1]);
                }
            }

            maskIntro.add(intro);
            maskExtro.add(extro);
            innerScore.add(score);
        }

        return dfs(0, 0, introvertsCount, extrovertsCount);
    }

    private int dfs(int row, int prevMask, int introLeft, int extroLeft) {
        if (row == m) return 0;

        String key = row + "," + prevMask + "," + introLeft + "," + extroLeft;
        if (memo.containsKey(key)) return memo.get(key);

        int res = 0;

        for (int mask = 0; mask < masks.size(); mask++) {
            if (maskIntro.get(mask) > introLeft || maskExtro.get(mask) > extroLeft)
                continue;

            int score = innerScore.get(mask);
            score += crossScore(prevMask, mask);

            res = Math.max(res,
                    score + dfs(row + 1,
                            mask,
                            introLeft - maskIntro.get(mask),
                            extroLeft - maskExtro.get(mask)));
        }

        memo.put(key, res);
        return res;
    }

    private int crossScore(int prevMask, int curMask) {
        int[] prev = decode(prevMask);
        int[] cur = masks.get(curMask);

        int score = 0;
        for (int i = 0; i < n; i++) {
            score += interaction(prev[i], cur[i]);
        }
        return score;
    }

    private int interaction(int a, int b) {
        if (a == 0 || b == 0) return 0;

        if (a == 1 && b == 1) return -60;
        if (a == 1 && b == 2) return -10;
        if (a == 2 && b == 1) return -10;
        if (a == 2 && b == 2) return 40;

        return 0;
    }

    private int[] decode(int mask) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = mask % 3;
            mask /= 3;
        }
        return arr;
    }
}
```

### 💡 Approach 3: Easy Java Code Solution — [`Solution1659_MaximizeGridHappiness_Approach3.java`](./Solution1659_MaximizeGridHappiness_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-grid-happiness/solutions/7559111/)_

```java
import java.util.*;

public class Solution1659_MaximizeGridHappiness_Approach3 {
    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        // introvert = -1, extrovert = 1
        return dfs(m, n, 0, introvertsCount, extrovertsCount, 0, 0, new Integer[m+1][introvertsCount+1][extrovertsCount+1][(1 << (n+1))][(1 << (n+1))]);
    }
    public int dfs(int m, int n, int row, int in_count, int ex_count, int prev_in_pos, int prev_ex_pos, Integer[][][][][] dp) {
        if(dp[row][in_count][ex_count][prev_in_pos][prev_ex_pos] != null)
            return dp[row][in_count][ex_count][prev_in_pos][prev_ex_pos];
        if((in_count == 0 && ex_count == 0) || (row == m)) 
            return 0;
        List<int[]> possible_permutations = new ArrayList<int[]>();  // get all possible ways to fill a row**** with given number of introverts & extroverts
        int[] aux = new int[n];
        getPermutations(in_count, ex_count, aux, 0, possible_permutations, n);
        
        int ans = 0;
        for(int[] possible : possible_permutations) {
            int curr_in_count = in_count, curr_ex_count = ex_count;
            int curr_in_pos = 0, curr_ex_pos = 0;
            for(int i = 0; i < n; i++) {
                if(possible[i] == 0)
                    continue;
                if(possible[i] == -1) {
                    curr_in_count--;
                    curr_in_pos |= (1 << i);
                }
                else {
                    curr_ex_count--;
                    curr_ex_pos |= (1 << i);
                }
            }
            int curr_row_val = calculate(possible, prev_in_pos, prev_ex_pos, n);            
            int rest_rows_val = dfs(m, n, row+1, curr_in_count, curr_ex_count, curr_in_pos, curr_ex_pos, dp);
            ans = Math.max(ans, curr_row_val + rest_rows_val);
        }
        return dp[row][in_count][ex_count][prev_in_pos][prev_ex_pos] = ans;
    }
    // for each row, find happiness (keeping in account : left, right and upper neighors, for people in this row) and
    //                              (keeping in account : lower neighbors for people in previous row)
    public int calculate(int[] currRow, int prev_in_pos, int prev_ex_pos, int columns) {
         int res = 0;
         // vertical neighbors
         for(int i = 0; i < columns; i++) {
             if(currRow[i] == 0)                                continue;
             if(currRow[i] == 1) {
                 res += 40;
                 if( (prev_in_pos & (1 << i)) != 0)             res += (20 - 30);       // -30 : because previous upper neighbor is introvert
                 else if( (prev_ex_pos & (1 << i)) != 0 )       res += (20 + 20);
             }
             else {
                 res += 120;
                 if( (prev_in_pos & (1 << i)) != 0)             res += (-30 - 30);
                 else if( (prev_ex_pos & (1 << i)) != 0 )       res += (-30 + 20);
             }
         }
         // horizontal neighbors
         for(int i = 0; i < columns; i++) {
             if(currRow[i] == 0)                                continue;
             if(currRow[i] == -1) {
                 if(i-1 >= 0 && currRow[i-1] != 0)              res += (-30);
                 if(i+1 < columns && currRow[i+1] != 0)         res += (-30);
             }
             else {
                 if(i-1 >= 0 && currRow[i-1] != 0)              res += (20);
                 if(i+1 < columns && currRow[i+1] != 0)         res += (20);
             }
         }
         return res;
    }
    public void getPermutations(int in_count, int ex_count, int[] curr, int index, List<int[]> possible_permutations, int len) {
        if((in_count == 0 && ex_count == 0) || index == len) {
            int[] arr = new int[len];
            for(int i = 0; i < len; i++)
                arr[i] = curr[i];
            possible_permutations.add(arr);
            return;
        }
        if(in_count > 0) {
            curr[index] = -1;
            getPermutations(in_count-1, ex_count, curr, index+1, possible_permutations, len);
            curr[index] = 0;
        }
        if(ex_count > 0) {
            curr[index] = 1;
            getPermutations(in_count, ex_count-1, curr, index+1, possible_permutations, len);
            curr[index] = 0;
        }
        getPermutations(in_count, ex_count, curr, index+1, possible_permutations, len);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1659_MaximizeGridHappiness_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1659_maximize_grid_happiness/java/Solution1659_MaximizeGridHappiness_Approach1Test.java)
- [`Solution1659_MaximizeGridHappiness_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1659_maximize_grid_happiness/java/Solution1659_MaximizeGridHappiness_Approach2Test.java)
- [`Solution1659_MaximizeGridHappiness_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1659_maximize_grid_happiness/java/Solution1659_MaximizeGridHappiness_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
