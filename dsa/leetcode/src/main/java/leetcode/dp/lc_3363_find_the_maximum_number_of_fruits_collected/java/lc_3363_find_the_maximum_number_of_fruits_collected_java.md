<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3363 — Find the Maximum Number of Fruits Collected

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3363** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1.java`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1.java) · [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2.java`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2.java) · [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3.java`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a game dungeon comprised of `n x n` rooms arranged in a grid.

You are given a 2D array `fruits` of size `n x n`, where `fruits[i][j]` represents the number of fruits in the room `(i, j)`. Three children will play in the game dungeon, with **initial** positions at the corner rooms `(0, 0)`, `(0, n - 1)`, and `(n - 1, 0)`.

The children will make **exactly** `n - 1` moves according to the following rules to reach the room `(n - 1, n - 1)`:

  * The child starting from `(0, 0)` must move from their current room `(i, j)` to one of the rooms `(i + 1, j + 1)`, `(i + 1, j)`, and `(i, j + 1)` if the target room exists.
  * The child starting from `(0, n - 1)` must move from their current room `(i, j)` to one of the rooms `(i + 1, j - 1)`, `(i + 1, j)`, and `(i + 1, j + 1)` if the target room exists.
  * The child starting from `(n - 1, 0)` must move from their current room `(i, j)` to one of the rooms `(i - 1, j + 1)`, `(i, j + 1)`, and `(i + 1, j + 1)` if the target room exists.



When a child enters a room, they will collect all the fruits there. If two or more children enter the same room, only one child will collect the fruits, and the room will be emptied after they leave.

Return the **maximum** number of fruits the children can collect from the dungeon.

**Example 1:**

**Input:** fruits = [[1,2,3,4],[5,6,8,7],[9,10,11,12],[13,14,15,16]]

**Output:** 100

**Explanation:**

![](./images/lc_3363_find_the_maximum_number_of_fruits_collected_img1.gif)

In this example:

  * The 1^st child (green) moves on the path `(0,0) -> (1,1) -> (2,2) -> (3, 3)`.
  * The 2^nd child (red) moves on the path `(0,3) -> (1,2) -> (2,3) -> (3, 3)`.
  * The 3^rd child (blue) moves on the path `(3,0) -> (3,1) -> (3,2) -> (3, 3)`.



In total they collect `1 + 6 + 11 + 16 + 4 + 8 + 12 + 13 + 14 + 15 = 100` fruits.

**Example 2:**

**Input:** fruits = [[1,1],[1,1]]

**Output:** 4

**Explanation:**

In this example:

  * The 1^st child moves on the path `(0,0) -> (1,1)`.
  * The 2^nd child moves on the path `(0,1) -> (1,1)`.
  * The 3^rd child moves on the path `(1,0) -> (1,1)`.



In total they collect `1 + 1 + 1 + 1 = 4` fruits.

**Constraints:**

  * `2 <= n == fruits.length == fruits[i].length <= 1000`
  * `0 <= fruits[i][j] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1.java`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1.java)

```java
import java.util.*;

public class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1 {

    public int maxCollectedFruits(int[][] fruits) {
        int n = fruits.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += fruits[i][i];
        }

        java.util.function.Supplier<Integer> dp = () -> {
            int[] prev = new int[n];
            int[] curr = new int[n];
            java.util.Arrays.fill(prev, Integer.MIN_VALUE);
            java.util.Arrays.fill(curr, Integer.MIN_VALUE);
            prev[n - 1] = fruits[0][n - 1];
            for (int i = 1; i < n - 1; ++i) {
                for (int j = Math.max(n - 1 - i, i + 1); j < n; ++j) {
                    int best = prev[j];
                    if (j - 1 >= 0) best = Math.max(best, prev[j - 1]);
                    if (j + 1 < n) best = Math.max(best, prev[j + 1]);
                    curr[j] = best + fruits[i][j];
                }
                int[] temp = prev;
                prev = curr;
                curr = temp;
            }
            return prev[n - 1];
        };

        ans += dp.get();

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                int temp = fruits[j][i];
                fruits[j][i] = fruits[i][j];
                fruits[i][j] = temp;
            }
        }

        ans += dp.get();
        return ans;
    }
}
```

### 💡 Approach 2: Using DP |✅With Images | [C++/Python/Java] — [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2.java`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2.java)

#### 📝 Explanation

**🚀 Using Dynamic Programming**

**1️⃣ Step 1 → Understanding The Problem**

- This is how the initial position looks like as given in the problem :

- Now the positions that each child can move into are :
**Child 1**

**Child 2**

**Child 3**

- So as we need to collect the maximum number of coins that the 3 children can collect by the end.
---
**2️⃣ Step 2 → Summing The Main Diagonal**

- As each child can make atmost `n - 1` moves to reach the end.
- The first child will only pass through the main diagonal of the grid inorder to reach the diagonal, that is, he will move through `(0,0), (1, 1)...(n - 1, n - 1)`
- So we firstly go ahead and calculate the sum of the diagonal of the `n * n` grid (the diagonal is visible in the image below).
- This helps us avoid checking for it later.
- We use a tracker `res`, to track the best sum or the maximum number of fruits that the children can collect (the result).

---
**3️⃣ Step 3 → Flipping the grid for Easier Code**

- This is just a step take in order to make the **implementation simpler**.
- There are two diagonals, right above and below the main diagonal as shown in the image below.

- Now if we flip the matrix (take its transpose), that is, swap all the rows with the columns.
- Then the right above diagonal turns to the right below diagonal after swapping.

- This is used as it helps us avoid two different codes for 2 different children, by just flipping the grid.

---
**4️⃣ Step 4 → Tracking the Best Coin Sum**

- We maintain an array `prev` where only `prev[n - 1] = grid[0][n - 1]`, while everything else is **unreachable**.
- Then for each next row from `1 to n - 2`, we build a fresh `curr` array.
- As kids can only go to `j - 1`, `j`, `j + 1` so we need to track the best fruit count at each column as they go down.
- For every column `j` where `prev[j]` is **reachable**, we try moving to `j − 1`, `j`, and `j + 1` in the new row, and take the best sum.
- Then we swap `prev` and `curr` at the end.

---
**5️⃣ Step 5 → Accumulating the Best Total**

- After the row `n - 2`, we add the value `prev[n - 1]` to our `res` as its the best total for the off-diagonal path from top corner to bottom corner.

---

**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/solutions/7052997/)_

```java
import java.util.*;

public class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2 {
    public int maxCollectedFruits(int[][] grid) {
        int n = grid.length, res = 0;
        for (int i = 0; i < n; i++) {
            res += grid[i][i];
        }
        for (int pass = 0; pass < 2; pass++) {
            if (pass == 1) {
                for (int i = 0; i < n; i++) {
                    for (int j = i + 1; j < n; j++) {
                        int tmp = grid[i][j];
                        grid[i][j] = grid[j][i];
                        grid[j][i] = tmp;
                    }
                }
            }
            int[] prev = new int[n], curr = new int[n];
            Arrays.fill(prev, -1);
            prev[n - 1] = grid[0][n - 1];
            for (int row = 1; row < n - 1; row++) {
                Arrays.fill(curr, -1);
                for (int i = 0; i < n; i++) {
                    if (prev[i] < 0) continue;
                    if (i > 0)  curr[i - 1] = Math.max(curr[i - 1], prev[i] + grid[row][i - 1]);
                    if (i < n - 1) curr[i + 1] = Math.max(curr[i + 1], prev[i] + grid[row][i + 1]);
                    curr[i] = Math.max(curr[i], prev[i] + grid[row][i]);
                }
                int[] tmp = prev; prev = curr; curr = tmp;
            }
            res += prev[n - 1];
        }
        return res;
    }
}
```

### 💡 Approach 3: Recursion To Memoisation Smooth Transition, NO GPT + Diagram Matrix Explained || Easy Code — [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3.java`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3.java)

#### 📝 Explanation

**Video Explanation**

[ Video Language is Hindi, But English Audio Available in setting in few Hours ]

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

<details>
<summary><b>Observation : Region where child can move</b> (click)</summary>

>

> Why Recursion ?

</details>

>
<details>
<summary><b>Observation : Recursion Condition</b> (click)</summary>

</details>

>

> Time complexity: $$O( 3^N  )$$ Space complexity: $$O( 1 )$$ Stack Space : $$O( N )$$

> Time complexity: $$O( N^2 )$$ Space complexity: $$O( N^2 )$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/solutions/7053008/)_

```java
import java.util.*;

public class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3 {
    int n;

    // row = i, col = j
    private int dfs3(int row, int col, int[][] mat) {
        if (row < 0 || col < 0 || row >= n || col >= n) return 0;

        int val = mat[row][col];
        int res = 0;

        if (row == col) {
            res = Math.max(res, dfs3(row + 1, col + 1, mat));
        } else if (row - 1 == col) {
            res = Math.max(res, Math.max(
                dfs3(row + 1, col + 1, mat),
                dfs3(row, col + 1, mat)
            ));
        } else {
            res = Math.max(res, Math.max(
                dfs3(row + 1, col + 1, mat),
                Math.max(dfs3(row, col + 1, mat), dfs3(row - 1, col + 1, mat))
            ));
        }

        return val + res;
    }

    private int dfs2(int row, int col, int[][] mat) {
        if (row < 0 || col < 0 || row >= n || col >= n) return 0;

        int val = mat[row][col];
        int res = 0;

        if (row == col) {
            res = Math.max(res, dfs2(row + 1, col + 1, mat));
        } else if (row == col - 1) {
            res = Math.max(res, Math.max(
                dfs2(row + 1, col + 1, mat),
                dfs2(row + 1, col, mat)
            ));
        } else {
            res = Math.max(res, Math.max(
                dfs2(row + 1, col + 1, mat),
                Math.max(dfs2(row + 1, col, mat), dfs2(row + 1, col - 1, mat))
            ));
        }

        return val + res;
    }

    public int maxCollectedFruits(int[][] mat) {
        n = mat.length;
        int total = 0;

        // child - 1
        // he will eat all diagonal fruits, so set them to 0 
        for (int i = 0; i < n; i++) {
            total += mat[i][i];
            mat[i][i] = 0;
        }

        // child - 2
        total += dfs3(n - 1, 0, mat);
        // child - 3
        total += dfs2(0, n - 1, mat);

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3363_find_the_maximum_number_of_fruits_collected/java/Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1Test.java)
- [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3363_find_the_maximum_number_of_fruits_collected/java/Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2Test.java)
- [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3363_find_the_maximum_number_of_fruits_collected/java/Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
