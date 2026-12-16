<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #546 — Remove Boxes

### *Dynamic Programming · Array, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#546** | 🔴 Hard | Array, Dynamic Programming, Memoization | [`Solution0546_RemoveBoxes_Approach1.java`](./Solution0546_RemoveBoxes_Approach1.java) · [`Solution0546_RemoveBoxes_Approach2.java`](./Solution0546_RemoveBoxes_Approach2.java) | [Open Problem](https://leetcode.com/problems/remove-boxes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given several `boxes` with different colors represented by different positive numbers.

You may experience several rounds to remove boxes until there is no box left. Each time you can choose some continuous boxes with the same color (i.e., composed of `k` boxes, `k >= 1`), remove them and get `k * k` points.

Return _the maximum points you can get_.

**Example 1:**
    
    
    **Input:** boxes = [1,3,2,2,2,3,4,3,1]
    **Output:** 23
    **Explanation:**
    [1, 3, 2, 2, 2, 3, 4, 3, 1] 
    ----> [1, 3, 3, 4, 3, 1] (3*3=9 points) 
    ----> [1, 3, 3, 3, 1] (1*1=1 points) 
    ----> [1, 1] (3*3=9 points) 
    ----> [] (2*2=4 points)
    

**Example 2:**
    
    
    **Input:** boxes = [1,1,1]
    **Output:** 9
    

**Example 3:**
    
    
    **Input:** boxes = [1]
    **Output:** 1
    

**Constraints:**

  * `1 <= boxes.length <= 100`
  * `1 <= boxes[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: DP on Intervals + Count Carry (l, r, k) | Memoization | Explained — [`Solution0546_RemoveBoxes_Approach1.java`](./Solution0546_RemoveBoxes_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
At first glance, it may seem optimal to remove boxes as soon as possible to gain points.
However, the score depends on the square of the number of contiguous boxes removed, so removing boxes immediately is not always optimal.

The key insight is that delaying the removal of a box can be beneficial.
If we first remove the boxes in between, we can later merge boxes of the same color and remove them together for a larger score.

Therefore, the order of removals matters, and the problem requires dynamic programming over intervals with an extra state to track how many same-colored boxes have already been grouped.

**Approach**

<!-- Describe your approach to solving the problem. -->
We use a 3D Dynamic Programming solution.

Let dp[l][r][k] represent the maximum score obtainable from the subarray boxes[l..r], where k boxes of the same color as boxes[l] are already grouped to the left.

For each state, we consider two possibilities:

Remove boxes[l] immediately
Remove the group of (k + 1) boxes and solve the remaining subproblem [l+1 .. r] with a fresh streak.

Merge boxes[l] with a future box of the same color
For every index i such that boxes[i] == boxes[l], we first remove all boxes between l and i so that the two boxes become adjacent.
This allows us to merge them, increasing the streak and potentially getting a higher score later.

The maximum of these two choices is stored in the DP table to avoid recomputation.

The final answer is obtained from dp[0][n-1][0].

**Complexity**

- Time complexity:  O(n^4)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    There are O(n^3) DP states, and each state may iterate over the interval.

- Space complexity: O(n^3)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    Due to the 3D DP table.

_Explanation source: [original post](https://leetcode.com/problems/remove-boxes/solutions/7481018/)_

```java
import java.util.*;

public class Solution0546_RemoveBoxes_Approach1 {
    public int removeBoxes(int[] boxes) {
        int n=boxes.length;
        int[][][] dp=new int[n][n][n];
        return remove(boxes,0,n-1,0,dp);
    }
    public int remove(int[] b, int left, int right, int streak, int[][][] dp){
        if(left>right)  return 0;
        if(dp[left][right][streak]!=0)  return dp[left][right][streak];

//1. Remove b[left] immediately along with k same-colored boxes Score = (k+1)^2 Then solve remaining [left+1 .. right] with fresh streak
        int max=remove(b,left+1,right,0,dp)+(streak+1)*(streak+1);

//2. Try to merge b[left] with a future same-colored box b[i] & Remove everything in between first so they become adjacent
        for(int i=left+1;i<=right;i++){
            if(b[left]==b[i]){
                int removeMiddle=remove(b,left+1,i-1,0,dp);//remove b/w left&i first
                int mergeLater   =remove(b,i,right,streak+1,dp); //now b[left] merges with b[i], streak increases
                max=Math.max(removeMiddle+mergeLater   ,max);
            }
        }
        return dp[left][right][streak]=max;
    }
}
```

### 💡 Approach 2: Interval Dp | Similar Problems — [`Solution0546_RemoveBoxes_Approach2.java`](./Solution0546_RemoveBoxes_Approach2.java)

#### 📝 Explanation

**Intuition**

The key observation is that removing a larger group of identical boxes yields a higher score because removing `k` boxes gives `k²` points.

For a box at the beginning of the current interval, we have two choices:

1. **Remove it now** along with any consecutive boxes of the same color.
2. **Keep it for later** so it can merge with another box of the same color appearing later in the array, potentially forming a larger group and earning more points.

To represent this deferred decision, define:

`solve(l, r, k)`

where:

* `l` and `r` define the current interval.
* `k` is the number of boxes equal to `boxes[l]` that have already been carried from the left and should be merged with `boxes[l]`.

This extra state (`k`) allows us to postpone removing a group if merging it later produces a better score.

**Approach**

1. Use memoized DFS on states `(l, r, k)`.
2. Compress consecutive boxes of the same color at the beginning of the interval since they will always be removed together.
3. Option 1:

   * Remove the current group immediately.
   * Score = `(k + 1)² + solve(nextInterval)`.
4. Option 2:

   * Search for another occurrence of the same color later in the interval.
   * Remove everything between them first so both groups become adjacent.
   * Merge them by increasing `k`, which may produce a larger score.
5. Store the best result for every state.

**Complexity**

* **Time complexity:** **O(n⁴)**

  * There are `O(n³)` DP states `(l, r, k)`, and each state may iterate through the remaining interval.

* **Space complexity:** **O(n³)**

  * Memoization table stores all DP states.

**Similar Interval DP / Deferred Decision Problems**

| Problem                                            | Link                                                                        |
| -------------------------------------------------- | --------------------------------------------------------------------------- |
| 546. Remove Boxes                                  | https://leetcode.com/problems/remove-boxes/                                 |
| 664. Strange Printer                               | https://leetcode.com/problems/strange-printer/                              |
| 1246. Palindrome Removal                           | https://leetcode.com/problems/palindrome-removal/                           |
| 312. Burst Balloons                                | https://leetcode.com/problems/burst-balloons/                               |
| 1000. Minimum Cost to Merge Stones                 | https://leetcode.com/problems/minimum-cost-to-merge-stones/                 |
| 1547. Minimum Cost to Cut a Stick                  | https://leetcode.com/problems/minimum-cost-to-cut-a-stick/                  |
| 1130. Minimum Cost Tree From Leaf Values           | https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/           |
| 1039. Minimum Score Triangulation of Polygon       | https://leetcode.com/problems/minimum-score-triangulation-of-polygon/       |
| 730. Count Different Palindromic Subsequences      | https://leetcode.com/problems/count-different-palindromic-subsequences/     |
| 1771. Maximize Palindrome Length From Subsequences | https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/ |
| 87. Scramble String                                | https://leetcode.com/problems/scramble-string/                              |
| 375. Guess Number Higher or Lower II               | https://leetcode.com/problems/guess-number-higher-or-lower-ii/              |
| 1140. Stone Game II                                | https://leetcode.com/problems/stone-game-ii/                                |
| 464. Can I Win                                     | https://leetcode.com/problems/can-i-win/                                    |
| 691. Stickers to Spell Word                        | https://leetcode.com/problems/stickers-to-spell-word/                       |
| 943. Find the Shortest Superstring                 | https://leetcode.com/problems/find-the-shortest-superstring/                |

_Explanation source: [original post](https://leetcode.com/problems/remove-boxes/solutions/8389438/)_

```java
import java.util.*;

public class Solution0546_RemoveBoxes_Approach2 {
    int[] boxes;
    int[][][] dp;

    public int removeBoxes(int[] boxes) {
        this.boxes = boxes;
        int n = boxes.length;
        dp = new int[n][n][n];
        return solve(0, n - 1, 0);
    }

    private int solve(int l, int r, int k) {
        if (l > r) return 0;

        if (dp[l][r][k] != 0)
            return dp[l][r][k];

        int nl = l;
        int nk = k;

        while (nl + 1 <= r && boxes[nl] == boxes[nl + 1]) {
            nl++;
            nk++;
        }

        int ans = (nk + 1) * (nk + 1) + solve(nl + 1, r, 0);

        for (int i = nl + 1; i <= r; i++) {
            if (boxes[nl] == boxes[i] && boxes[i - 1] != boxes[i]) {
                ans = Math.max(
                    ans,
                    solve(nl + 1, i - 1, 0) + solve(i, r, nk + 1)
                );
            }
        }

        return dp[l][r][k] = ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0546_RemoveBoxes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0546_remove_boxes/java/Solution0546_RemoveBoxes_Approach1Test.java)
- [`Solution0546_RemoveBoxes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0546_remove_boxes/java/Solution0546_RemoveBoxes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
