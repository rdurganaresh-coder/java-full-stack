<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3429 — Paint House IV

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3429** | 🟡 Medium | Array, Dynamic Programming | [`Solution3429_PaintHouseIv_Approach1.java`](./Solution3429_PaintHouseIv_Approach1.java) · [`Solution3429_PaintHouseIv_Approach2.java`](./Solution3429_PaintHouseIv_Approach2.java) · [`Solution3429_PaintHouseIv_Approach3.java`](./Solution3429_PaintHouseIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/paint-house-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **even** integer `n` representing the number of houses arranged in a straight line, and a 2D array `cost` of size `n x 3`, where `cost[i][j]` represents the cost of painting house `i` with color `j + 1`.

The houses will look **beautiful** if they satisfy the following conditions:

  * No **two** adjacent houses are painted the same color.
  * Houses **equidistant** from the ends of the row are **not** painted the same color. For example, if `n = 6`, houses at positions `(0, 5)`, `(1, 4)`, and `(2, 3)` are considered equidistant.



Return the **minimum** cost to paint the houses such that they look **beautiful**.

**Example 1:**

**Input:** n = 4, cost = [[3,5,7],[6,2,9],[4,8,1],[7,3,5]]

**Output:** 9

**Explanation:**

The optimal painting sequence is `[1, 2, 3, 2]` with corresponding costs `[3, 2, 1, 3]`. This satisfies the following conditions:

  * No adjacent houses have the same color.
  * Houses at positions 0 and 3 (equidistant from the ends) are not painted the same color `(1 != 2)`.
  * Houses at positions 1 and 2 (equidistant from the ends) are not painted the same color `(2 != 3)`.



The minimum cost to paint the houses so that they look beautiful is `3 + 2 + 1 + 3 = 9`.

**Example 2:**

**Input:** n = 6, cost = [[2,4,6],[5,3,8],[7,1,9],[4,6,2],[3,5,7],[8,2,4]]

**Output:** 18

**Explanation:**

The optimal painting sequence is `[1, 3, 2, 3, 1, 2]` with corresponding costs `[2, 8, 1, 2, 3, 2]`. This satisfies the following conditions:

  * No adjacent houses have the same color.
  * Houses at positions 0 and 5 (equidistant from the ends) are not painted the same color `(1 != 2)`.
  * Houses at positions 1 and 4 (equidistant from the ends) are not painted the same color `(3 != 1)`.
  * Houses at positions 2 and 3 (equidistant from the ends) are not painted the same color `(2 != 3)`.



The minimum cost to paint the houses so that they look beautiful is `2 + 8 + 1 + 2 + 3 + 2 = 18`.

**Constraints:**

  * `2 <= n <= 10^5`
  * `n` is even.
  * `cost.length == n`
  * `cost[i].length == 3`
  * `0 <= cost[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ⭐️Simple DP solution ✅  with explanation || Recursive DP || Beats 100% || C++ | Java | python — [`Solution3429_PaintHouseIv_Approach1.java`](./Solution3429_PaintHouseIv_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It is a DP problem and given the constraints of 1e5, we need a solution of time complexity of linear or logarithmic time of it or smaller then both.

**Approach**

<!-- Describe your approach to solving the problem. -->
As the colour of houses equidistant from the end points cannot be same we need to maintain the state of the house $$i$$ while coloring the house $$n-i-1$$.

So doing this will require much more memory space and time. So we just traverse from $$i=0 $$to $$i=(n/2-1)$$. And while coloring the house $$i$$, we will also color the house $$n-i-1$$(the one equidistant from end point corresponding to $$i$$th house).

So for coloring the 2 houses at a time we need 2 colors which represent the color of adjacent i.e $$i-1$$th house for $$i$$th house and $$n-i$$th house for $$(n-i-1)$$th house.

Also there are only 3 possible colors, so total possible pairs of coloring 2 houses will be $$3*3=9$$. But at max only $$6$$ valid pairs will be there.So we can memoize the colors also.

**So we need 3 states of DP**

1. The current house number.
2. The left color of the $$i$$th house (which is adjacent to it).
3. The right color of the $$n-i-1$$th house (which is adjacent to it).

While coloring we select valid pairs only to avoid same adjacent coloring and same coloring for equidistant from end houses.

**This is the dp part**

**Complexity**

- Time complexity:**$$O(9n)$$**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We traverse only once for each house so O(9*n)=(n).

 (*9 is because we will make at most 9 pairs of coloring. From this 9 pairs at most 6 pairs will only be possible).

- Space complexity:**$$O(16*n)$$**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**$$O(n*4*4)=O(16*n)$$**

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iv/solutions/6300947/)_

```java
import java.util.*;

public class Solution3429_PaintHouseIv_Approach1 {
    public long minCost(int n, int[][] cost) 
    {
        long[][][] dp = new long[n / 2 + 1][4][4];
        for (long[][] layer : dp) {
            for (long[] row : layer) {
                Arrays.fill(row, -1);
            }
        }
        return solve(cost, 3, 3, 0, dp);
    }
    private long solve(int[][] cost, int l, int r, int i, long[][][] dp) {
        int n = cost.length;
        if (i >= n / 2) {
            return 0;
        }
        if (dp[i][l][r] != -1) {
            return dp[i][l][r];
        }
        List<Integer> leftChoices = new ArrayList<>();
        List<Integer> rightChoices = new ArrayList<>();
        for (int j = 0; j < 3; j++) {
            if (l != j) {
                leftChoices.add(j);
            }
            if (r != j) {
                rightChoices.add(j);
            }
        }
        long ans = Long.MAX_VALUE;
        for (int h : leftChoices) {
            for (int j : rightChoices) {
                if (h == j) {
                    continue;
                }
                long cl = cost[i][h];
                long cr = cost[n - i - 1][j];
                ans = Math.min(ans, cl + cr + solve(cost, h, j, i + 1, dp));
            }
        }
        return dp[i][l][r] = ans;
    }
}
```

### 💡 Approach 2: ✅DP & Tabulation | JAVA & C++| Easy Explanation! — [`Solution3429_PaintHouseIv_Approach2.java`](./Solution3429_PaintHouseIv_Approach2.java)

#### 📝 Explanation

**Intuition**

I had difficulty understanding the meaning of this line so why not discuss this first

this means that there are three colors (1 , 2 , 3) that can be used to paint the house on index i and will cost cost[i][0] , cost[i][1] , cost[i][2] respectively

We need to fulfill two conditions :
- No two adjacent houses are painted the same color.
- Houses equidistant from the ends of the row are not painted the same color.

*For now lets forget the cost*

Now we try to fulfill these conditons
**think of solving this problem in pairs**
lets pair up the houses that are equidistant from the front and from the back that is
if n = 6 ,
(0 , 5) , (1 , 4) , (2 , 3)

and paint these both houses simultaneously to avoid painting them same

and we need to take care that the adjacent are not same
so we need to have an instance of previous color of both sides for both houses

**Approach**

<!-- Describe your approach to solving the problem. -->

There are three colors 1 , 2 , 3
so we are pairing the hosues right

then there will be (3*3 - 3) total possible pairs of painting two houses having three colors but you want them to be different
**(1 , 1) , (2 , 2) , (3 , 3) rejected if you didnt get it**
we will try all possible pairs

and keeping in mind that prev1 that is color of prevHouse from start
and prev2 that is color of prevHouse at back
is not same to color we are chososing now

Now we will just find out the minimum costing by using recursions concept

Down below there is the tabulation (Bottom Up Approach)

the same logic can be easily used for C++
that ill leave it to you
**Complexity**

- Time complexity:
$$O(n*3*3)$$

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iv/solutions/6301680/)_

```java
import java.util.*;

public class Solution3429_PaintHouseIv_Approach2 {
    long dp[][][] ;
    public long minCost(int n, int[][] cost) {
        dp = new long[n][4][4];
        for(long[][] mat : dp){
            for(long[] row : mat) Arrays.fill(row , -1);
        }
        return solve(0 , 3 , 3 , n , cost);
    }
    long solve(int i , int prev1 , int prev2 , int n , int[][] cost){
        if( i >= n/2) return 0 ; 
        if(dp[i][prev1][prev2] != -1) return dp[i][prev1][prev2];

        long result = Long.MAX_VALUE ;

        for(int j = 0 ; j < 3 ; j++){
            if(j != prev1) // this line save further computation 
            //Saving TLE
            for(int k = 0 ; k < 3 ; k++){
                if(j != k && j != prev1 && k != prev2){
                    result = Math.min(result , cost[i][j] + cost[n-1-i][k] 
                    + solve(i+1 , j , k , n , cost));
                }
            }
        }

        return dp[i][prev1][prev2] = result ;
    }



    public long minCostII(int n, int[][] cost) {
        int numPairs = n / 2;
        List<int[]> pairs = new ArrayList<>(numPairs);
        
        for (int p = 0; p < numPairs; p++) {
            pairs.add(cost[p]);
        }

        long INF = (long)1e18;
        long[][] dpPrev = new long[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // System.out.println("OK");
                dpPrev[i][j] = INF;
            }
        }

        int i = 0 ;
        int j = n - 1;
        for (int c1 = 0; c1 < 3; c1++) {
            for (int c2 = 0; c2 < 3; c2++) {
                if (c1 != c2) {
                    long value = (long) cost[i][c1] + (long) cost[j][c2];
                    dpPrev[c1][c2] = value;
                }
            }
        }

        for (int p = 1; p < numPairs; p++) {
            i = p;
            j = n - 1 - p;
            long[][] dpCurr = new long[3][3];

            for (int c1 = 0; c1 < 3; c1++) {
                for (int c2 = 0; c2 < 3; c2++) {
                    dpCurr[c1][c2] = INF;
                }
            }

            for (int prevC1 = 0; prevC1 < 3; prevC1++) {
                for (int prevC2 = 0; prevC2 < 3; prevC2++) {
                    if (dpPrev[prevC1][prevC2] == INF) continue;

                    for (int c1 = 0; c1 < 3; c1++) {
                        for (int c2 = 0; c2 < 3; c2++) {
                            if (c1 != c2 && c1 != prevC1 && c2 != prevC2) {
                                long val = dpPrev[prevC1][prevC2] + (long) cost[i][c1] + (long) cost[j][c2] ;
                                dpCurr[c1][c2] = Math.min(dpCurr[c1][c2], val);
                            }
                        }
                    }
                }
            }

            for (int c1 = 0; c1 < 3; c1++) {
                for (int c2 = 0; c2 < 3; ++c2) {
                    dpPrev[c1][c2] = dpCurr[c1][c2];
                }
            }
        }

        long result = INF;
        for (int c1 = 0; c1 < 3; c1++) {
            for (int c2 = 0; c2 < 3; ++c2) {
                result = Math.min(result, dpPrev[c1][c2]);
            }
        }
        
        return result;
    }
}
```

### 💡 Approach 3: Contest-433 || Ques -3 — [`Solution3429_PaintHouseIv_Approach3.java`](./Solution3429_PaintHouseIv_Approach3.java)

#### 📝 Explanation

**PreRequisite - : https://leetcode.com/problems/paint-house-iii/solutions/6351580/dp-solution-memorization/**

**Approach & Intuition**

This problem involves dynamic programming (DP) where the goal is to minimize the cost of coloring `n` elements while maintaining specific constraints on adjacent elements.

The approach used here is **"DP Starting from the Middle"**, meaning we process elements symmetrically from the center towards both ends.

**Key Observations**

1. **Symmetry**
   - The given `cost` matrix has costs for painting elements at different indices.
   - Instead of solving from left to right, we start from the **middle** and assign colors symmetrically to both sides.

2. **State Definition (`dp[ind][adjRight][adjLeft]`)**
   - `ind` → Current index we are processing (starting from the middle and going backward).
   - `adjRight` → Color assigned to the element at `ind + 1` (right neighbor).
   - `adjLeft` → Color assigned to the element at `n - ind` (symmetric left neighbor).
   - `dp[ind][adjRight][adjLeft]` stores the **minimum cost** to paint elements up to `ind`, ensuring no adjacent elements have the same color.

3. **Recurrence Relation**
   - We iterate over all possible colors for the current index (`i`).
   - We iterate over all possible colors for its symmetric counterpart (`j`).
   - We ensure:
     - `i` is not equal to `adjRight` (previous right element).
     - `j` is not equal to `i` and `adjLeft` (previous left element).
   - The cost for this configuration is:
     \[
     \text{cost}[ind][i-1] + \text{cost}[n - ind - 1][j-1] + \text{recursive call}
     \]
   - The answer is updated with the **minimum** cost found.

4. **Base Case**
   - If `ind < 0`, return `0` since there are no more elements to process.

**Time & Space Complexity**

**Time Complexity**

- **`ind` ranges from `n/2 - 1` to `0`** → `O(n)`.
- **Three choices for `i` (1 to 3)** → `O(3)`.
- **Three choices for `j` (1 to 3)** → `O(3)`.
- Total complexity:
  \[
  O(n \times 3 \times 3) = O(9n) \approx O(n)
  \]
  which is **efficient**.

**Space Complexity**

- The DP table `dp[n][4][4]` stores results for `n × 3 × 3 = 9n` states.
- Recursion stack uses `O(n)`.
- Total: **O(n)**.

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iv/solutions/6351880/)_

```java
import java.util.*;

public class Solution3429_PaintHouseIv_Approach3 {
    public long minCost(int n, int[][] cost) {
        
        long[][][] dp = new long[n+1][4][4];
        for(int i=0;i<=n;i++){
            for(int j=0;j<4;j++) Arrays.fill(dp[i][j],-1L);
        }
        return helper(n , cost , n/2 -1 , 0 , 0 ,dp );

        
        
    }
    long helper( int n , int[][] cost , int ind , int adjRight , int adjLeft , long[][][] dp){
        
        if(ind<0) return 0;
        
        if(dp[ind][adjRight][adjLeft]!=-1) return dp[ind][adjRight][adjLeft];
        long answer = (long)100000000000L;
        for(int i=1;i<=3;i++){
            if(i!=adjRight){
                for(int j=1;j<=3;j++){
                    if(j!=i && j!=adjLeft){
                        answer = Math.min(answer , (long)cost[ind][i-1]+(long)cost[n-ind-1][j-1] + (long)helper(n , cost , ind-1 , i ,j , dp));
                    }
                }
            }
        }
        return dp[ind][adjRight][adjLeft] = answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3429_PaintHouseIv_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3429_paint_house_iv/java/Solution3429_PaintHouseIv_Approach1Test.java)
- [`Solution3429_PaintHouseIv_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3429_paint_house_iv/java/Solution3429_PaintHouseIv_Approach2Test.java)
- [`Solution3429_PaintHouseIv_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3429_paint_house_iv/java/Solution3429_PaintHouseIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
