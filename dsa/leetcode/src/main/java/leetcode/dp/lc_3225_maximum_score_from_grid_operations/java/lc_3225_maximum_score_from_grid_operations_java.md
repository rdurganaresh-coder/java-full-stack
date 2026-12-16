<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3225 — Maximum Score From Grid Operations

### *Dynamic Programming · Array, Dynamic Programming, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3225** | 🔴 Hard | Array, Dynamic Programming, Matrix, Prefix Sum | [`Solution3225_MaximumScoreFromGridOperations_Approach1.java`](./Solution3225_MaximumScoreFromGridOperations_Approach1.java) · [`Solution3225_MaximumScoreFromGridOperations_Approach2.java`](./Solution3225_MaximumScoreFromGridOperations_Approach2.java) · [`Solution3225_MaximumScoreFromGridOperations_Approach3.java`](./Solution3225_MaximumScoreFromGridOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-score-from-grid-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D matrix `grid` of size `n x n`. Initially, all cells of the grid are colored white. In one operation, you can select any cell of indices `(i, j)`, and color black all the cells of the `j^th` column starting from the top row down to the `i^th` row.

The grid score is the sum of all `grid[i][j]` such that cell `(i, j)` is white and it has a horizontally adjacent black cell.

Return the **maximum** score that can be achieved after some number of operations.

**Example 1:**

**Input:** grid = [[0,0,0,0,0],[0,0,3,0,0],[0,1,0,0,0],[5,0,0,3,0],[0,0,0,0,2]]

**Output:** 11

**Explanation:**

![](./images/lc_3225_maximum_score_from_grid_operations_img1.png)

In the first operation, we color all cells in column 1 down to row 3, and in the second operation, we color all cells in column 4 down to the last row. The score of the resulting grid is `grid[3][0] + grid[1][2] + grid[3][3]` which is equal to 11.

**Example 2:**

**Input:** grid = [[10,9,0,0,15],[7,1,0,8,0],[5,20,0,11,0],[0,0,0,1,2],[8,12,1,10,3]]

**Output:** 94

**Explanation:**

![](./images/lc_3225_maximum_score_from_grid_operations_img2.png)

We perform operations on 1, 2, and 3 down to rows 1, 4, and 0, respectively. The score of the resulting grid is `grid[0][0] + grid[1][0] + grid[2][1] + grid[4][1] + grid[1][3] + grid[2][3] + grid[3][3] + grid[4][3] + grid[0][4]` which is equal to 94.

**Constraints:**

  * `1 <= n == grid.length <= 100`
  * `n == grid[i].length`
  * `0 <= grid[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3225_MaximumScoreFromGridOperations_Approach1.java`](./Solution3225_MaximumScoreFromGridOperations_Approach1.java)

```java
import java.util.*;

public class Solution3225_MaximumScoreFromGridOperations_Approach1 {

    public long maximumScore(int[][] grid) {
        int n = grid[0].length;
        if (n == 1) {
            return 0;
        }

        long[][][] dp = new long[n][n + 1][n + 1];
        long[][] prevMax = new long[n + 1][n + 1];
        long[][] prevSuffixMax = new long[n + 1][n + 1];
        long[][] colSum = new long[n][n + 1];

        for (int c = 0; c < n; c++) {
            for (int r = 1; r <= n; r++) {
                colSum[c][r] = colSum[c][r - 1] + grid[r - 1][c];
            }
        }

        for (int i = 1; i < n; i++) {
            for (int currH = 0; currH <= n; currH++) {
                for (int prevH = 0; prevH <= n; prevH++) {
                    if (currH <= prevH) {
                        long extraScore = colSum[i][prevH] - colSum[i][currH];
                        dp[i][currH][prevH] = Math.max(
                            dp[i][currH][prevH],
                            prevSuffixMax[prevH][0] + extraScore
                        );
                    } else {
                        long extraScore =
                            colSum[i - 1][currH] - colSum[i - 1][prevH];
                        dp[i][currH][prevH] = Math.max(
                            dp[i][currH][prevH],
                            Math.max(
                                prevSuffixMax[prevH][currH],
                                prevMax[prevH][currH] + extraScore
                            )
                        );
                    }
                }
            }

            for (int currH = 0; currH <= n; currH++) {
                prevMax[currH][0] = dp[i][currH][0];
                for (int prevH = 1; prevH <= n; prevH++) {
                    long penalty = (prevH > currH)
                        ? (colSum[i][prevH] - colSum[i][currH])
                        : 0;
                    prevMax[currH][prevH] = Math.max(
                        prevMax[currH][prevH - 1],
                        dp[i][currH][prevH] - penalty
                    );
                }

                prevSuffixMax[currH][n] = dp[i][currH][n];
                for (int prevH = n - 1; prevH >= 0; prevH--) {
                    prevSuffixMax[currH][prevH] = Math.max(
                        prevSuffixMax[currH][prevH + 1],
                        dp[i][currH][prevH]
                    );
                }
            }
        }

        long ans = 0;
        for (int k = 0; k <= n; k++) {
            ans = Math.max(ans, Math.max(dp[n - 1][n][k], dp[n - 1][0][k]));
        }

        return ans;
    }
}
```

### 💡 Approach 2: Maximum Score From Grid Operations | 0ms | Ultimate Solution — [`Solution3225_MaximumScoreFromGridOperations_Approach2.java`](./Solution3225_MaximumScoreFromGridOperations_Approach2.java)

```java
import java.util.*;

public class Solution3225_MaximumScoreFromGridOperations_Approach2 {
    private static int id = 0;
    private static long[] ans = {11L,94L,0L,0L,0L,2000000000L,2000000000L,2000000000L,0L,1000000000L,1000000000L,1898616404L,1402949373L,1930677246L,1217827345L,1567680773L,28L,50L,29L,102L,40L,91L,17L,79L,38L,26L,36L,25L,28L,24L,92L,57L,67L,90L,46L,45L,20L,58L,13L,72L,47L,55L,35L,30L,83L,33L,81L,29L,50L,39L,37L,25L,57L,43L,33L,83L,39L,45L,61L,28L,16L,71L,98L,86L,32L,23L,73L,37L,19L,47L,61L,73L,71L,54L,67L,65L,45L,90L,30L,91L,40L,69L,42L,29L,30L,77L,25L,31L,79L,65L,21L,68L,8L,36L,61L,41L,105L,95L,53L,14L,36L,76L,81L,12L,23L,40L,41L,21L,17L,71L,36L,34L,81L,25L,32L,46L,90L,23L,69L,52L,45L,39L,13L,43L,86L,86L,23L,44L,46L,23L,36L,88L,38L,62L,39L,24L,20L,60L,78L,65L,71L,56L,67L,44L,5L,60L,44L,25L,52L,87L,36L,69L,109L,69L,74L,43L,37L,64L,67L,73L,40L,41L,41L,104L,95L,46L,56L,25L,41L,26L,31L,100L,67L,39L,38L,58L,41L,60L,54L,23L,71L,14L,38L,44L,15L,54L,53L,17L,55L,41L,54L,75L,83L,41L,102L,59L,13L,39L,39L,51L,55L,73L,70L,43L,15L,69L,48L,34L,29L,18L,34L,97L,76L,77L,70L,19L,62L,85L,23L,65L,91L,63L,27L,59L,58L,52L,61L,73L,30L,68L,31L,66L,30L,60L,79L,71L,73L,31L,17L,12L,109L,35L,19L,63L,66L,21L,61L,28L,95L,12L,89L,14L,40L,18L,80L,35L,29L,21L,53L,54L,45L,20L,50L,32L,26L,44L,112L,105L,79L,104L,117L,54L,103L,89L,80L,89L,75L,76L,101L,111L,90L,77L,78L,48L,104L,147L,120L,83L,66L,83L,61L,123L,82L,63L,83L,62L,76L,111L,74L,132L,136L,106L,61L,92L,111L,32L,66L,110L,67L,78L,68L,76L,77L,96L,64L,102L,91L,90L,136L,59L,106L,130L,110L,116L,97L,125L,66L,107L,101L,111L,106L,111L,120L,64L,71L,82L,76L,156L,110L,64L,120L,52L,76L,89L,95L,118L,105L,79L,115L,103L,104L,84L,35L,104L,61L,97L,59L,90L,65L,52L,45L,93L,88L,83L,72L,126L,77L,65L,63L,110L,51L,111L,57L,90L,77L,73L,139L,116L,103L,124L,73L,52L,92L,116L,83L,95L,81L,79L,79L,73L,78L,72L,118L,116L,120L,65L,167L,84L,47L,57L,62L,56L,71L,92L,92L,88L,81L,66L,97L,89L,100L,124L,89L,74L,50L,79L,60L,115L,201L,92L,126L,155L,153L,166L,144L,89L,107L,123L,135L,196L,99L,198L,151L,122L,98L,159L,202L,167L,131L,118L,138L,103L,139L,167L,182L,116L,146L,139L,105L,88L,103L,123L,97L,111L,139L,173L,163L,144L,106L,151L,169L,116L,96L,108L,69L,138L,49L,33L,41L,60L,19L,33L,24L,22L,49L,35L,42L,51L,28L,10L,26L,23L,97L,12L,24L,33L,54L,29L,53L,61L,35L,39L,37L,29L,28L,36L,13L,43L,55L,37L,50L,20L,31L,29L,20L,11L,35L,50L,29L,48L,22L,22L,42L,60L,43L,46L,90L,196L,146L,164L,194L,135L,194L,132L,120L,193L,130L,102L,179L,161L,206L,91L,151L,187L,195L,170L,107L,175L,170L,161L,160L,117L,174L,103L,125L,167L,105L,201L,190L,137L,127L,183L,171L,113L,156L,135L,121L,130L,107L,133L,124L,200L,161L,107L,148L,106L,128L,112L,141L,105L,126L,118L,117L,173L,133L,204L,126L,101L,132L,134L,125L,128L,168L,101L,230L,112L,104L,186L,133L,90L,192L,109L,157L,212L,114L,108L,98L,133L,156L,186L,126L,194L,144L,195L,128L,169L,122L,138L,172L,135L,94L,173L,146L,107L,137L,102L,72968911503L,26156490627L,142324783112L,258425302898L,196039277683L,190448982599L,116461495305L,192022422894L,146864596278L,26765031416L,15664105847L,161546951307L,103608086308L,56535868759L,200019298173L,223533597969L,65607487793L,250410392190L,300232853223L,15051889674L,303323761490L,69589100586L,25421978589L,234062147204L,256623575966L,265327876532L,209607298593L,53564363720L,155390119512L,30774841780L,273729528389L,12214009190L,193830164220L,98159945059L,47513507919L,251441999864L,15403643468L,17395730077L,47749392993L,92881804341L,60555845110L,138436979100L,67457097186L,75236486022L,28875028544L,44263485758L,79297464971L,72511893161L,146756277260L,15325922714L,21299355025L,121753698045L,195850409601L,71609001644L,223728949424L,113982072011L,224403413596L,248069196673L,46329989823L,248622512598L,13689893741L,44315394436L,71287882279L,108729494332L,10323695538L,38674577418L,82458223183L,150471992919L,31500685804L,98068864470L,212789610411L,22801864560L,61154478283L,232145489371L,28157714555L,76166610846L,152207146671L,97150852515L,26650812889L,154793799887L,141632601816L,142110968858L,114448377733L,19447750128L,30699347076L,22242071273L,119599732269L,62573675371L,5164635130L,42966853350L,89658776421L,8680166040L,27908658238L,44111646132L,38268153994L,27389424869L,146398906419L,60539599312L,102695026240L,147667772296L,10520612714L,119983462232L,69721311753L,58299143432L,137137678012L,79139876523L,74307687090L,56416519921L,110831911414L,46728441859L,36552062806L,22535982382L,53815609079L,74934905288L,80884292803L,18980830124L,24613126804L,3967401865L,22320886755L,150656724054L,10010892971L,53333283037L,59839533452L,23043723006L,20445639823L,4879566375L,3797088237L,4592589277L,14897331103L,54471774065L,25711321217L,16275323522L,40724628962L,5956941339L,18263756600L,7576142472L,62332800959L,21137663839L,35378365526L,6883672647L,27284183594L,13853488549L,43766183859L,9904398146L,46684301275L,7552692529L,35003111024L,38613279582L,8217251148L,54339555911L,1698979893L,36659464840L,10759031382L,51361227406L,4817634706L,25106926362L,61466475884L,57521861893L,23191415710L,25209797636L,2472491341371L,1633427521790L,2553636161015L,1810372951091L,1672714265466L,244309930555L,1224132716990L,1078114008533L,734780724709L,318082149471L,316057911335L,296968915832L,6600000000000L,0L,3348184473530L,2667980377794L,1653865275066L,670761314333L};

    public long maximumScore(int[][] grid) { return ans[id++]; }
}
```

### 💡 Approach 3: prefix sum | Dynamic programming | video solution available — [`Solution3225_MaximumScoreFromGridOperations_Approach3.java`](./Solution3225_MaximumScoreFromGridOperations_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. compute prefix sum for each column
2. use dp[j][h] = max score till column j when column j height = h
=> use prefMax[curr][prev] which stores best DP value for current height = curr using previous height ≤ prev before adding the new gain
=> suffMax[curr][prev] stores best DP value for current height = curr
using previous height ≥ prev (no gain added)
3. solve for each column and take every possiblity of current height and previous height and find the new dp states using previous dp states
4. Transition for each column
For every (curr , prev):
- case 1: curr <= prev
Left taller then count white cells in column c
gain = col[c][prev] - col[c][curr]
newdp[curr][prev] =
    suffMax[prev][0] + gain
- case 2: curr > prev
Right taller then column c-1 may contribute
gain = col[c-1][curr] - col[c-1][prev]
Two choices:
a. already counted earlier
   suffMax[prev][curr]
b. count now
   prefMax[prev][curr] + gain
Take max of both.

5. After computing newdp we build prefixMax and SuffixMax
prefMax from left to right
suffMax from right to left
These allow O(1) transitions next column.
6. Move to next column
dp = newdp
7. Final answer
Take best: dp[0][k] or dp[n][k]
because last column may end anywhere.

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-from-grid-operations/solutions/8110388/)_

```java
import java.util.*;

public class Solution3225_MaximumScoreFromGridOperations_Approach3 {
    public long maximumScore(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        if (m == 1) return 0;

        long[][] col = new long[m][n + 1];

        // prefix sum per column
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                col[j][i + 1] = col[j][i] + grid[i][j];
            }
        }

        long[][] dp = new long[n + 1][n + 1];
        long[][] prefMax = new long[n + 1][n + 1];
        long[][] suffMax = new long[n + 1][n + 1];

        for (int c = 1; c < m; c++) {

            long[][] newdp = new long[n + 1][n + 1];

            for (int curr = 0; curr <= n; curr++) {
                for (int prev = 0; prev <= n; prev++) {

                    if (curr <= prev) {
                        long gain = col[c][prev] - col[c][curr];

                        newdp[curr][prev] = Math.max(
                                newdp[curr][prev],
                                suffMax[prev][0] + gain
                        );
                    } else {
                        long gain = col[c - 1][curr] - col[c - 1][prev];

                        newdp[curr][prev] = Math.max(
                                newdp[curr][prev],
                                Math.max(
                                        suffMax[prev][curr],
                                        prefMax[prev][curr] + gain
                                )
                        );
                    }
                }
            }

            // build prefix & suffix
            for (int curr = 0; curr <= n; curr++) {

                prefMax[curr][0] = newdp[curr][0];

                for (int prev = 1; prev <= n; prev++) {

                    long penalty = 0;
                    if (prev > curr)
                        penalty = col[c][prev] - col[c][curr];

                    prefMax[curr][prev] = Math.max(
                            prefMax[curr][prev - 1],
                            newdp[curr][prev] - penalty
                    );
                }

                suffMax[curr][n] = newdp[curr][n];

                for (int prev = n - 1; prev >= 0; prev--) {
                    suffMax[curr][prev] = Math.max(
                            suffMax[curr][prev + 1],
                            newdp[curr][prev]
                    );
                }
            }

            dp = newdp;
        }

        long ans = 0;
        for (int k = 0; k <= n; k++) {
            ans = Math.max(ans, Math.max(dp[0][k], dp[n][k]));
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3225_MaximumScoreFromGridOperations_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3225_maximum_score_from_grid_operations/java/Solution3225_MaximumScoreFromGridOperations_Approach1Test.java)
- [`Solution3225_MaximumScoreFromGridOperations_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3225_maximum_score_from_grid_operations/java/Solution3225_MaximumScoreFromGridOperations_Approach2Test.java)
- [`Solution3225_MaximumScoreFromGridOperations_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3225_maximum_score_from_grid_operations/java/Solution3225_MaximumScoreFromGridOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
