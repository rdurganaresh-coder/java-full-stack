<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1223 — Dice Roll Simulation

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1223** | 🔴 Hard | Array, Dynamic Programming | [`Solution1223_DiceRollSimulation_Approach1.java`](./Solution1223_DiceRollSimulation_Approach1.java) · [`Solution1223_DiceRollSimulation_Approach2.java`](./Solution1223_DiceRollSimulation_Approach2.java) · [`Solution1223_DiceRollSimulation_Approach3.java`](./Solution1223_DiceRollSimulation_Approach3.java) | [Open Problem](https://leetcode.com/problems/dice-roll-simulation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A die simulator generates a random number from `1` to `6` for each roll. You introduced a constraint to the generator such that it cannot roll the number `i` more than `rollMax[i]` (**1-indexed**) consecutive times.

Given an array of integers `rollMax` and an integer `n`, return _the number of distinct sequences that can be obtained with exact_`n` _rolls_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

Two sequences are considered different if at least one element differs from each other.

**Example 1:**
    
    
    **Input:** n = 2, rollMax = [1,1,2,2,2,3]
    **Output:** 34
    **Explanation:** There will be 2 rolls of die, if there are no constraints on the die, there are 6 * 6 = 36 possible combinations. In this case, looking at rollMax array, the numbers 1 and 2 appear at most once consecutively, therefore sequences (1,1) and (2,2) cannot occur, so the final answer is 36-2 = 34.
    

**Example 2:**
    
    
    **Input:** n = 2, rollMax = [1,1,1,1,1,1]
    **Output:** 30
    

**Example 3:**
    
    
    **Input:** n = 3, rollMax = [1,1,1,2,2,3]
    **Output:** 181
    

**Constraints:**

  * `1 <= n <= 5000`
  * `rollMax.length == 6`
  * `1 <= rollMax[i] <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Recursion -> Memo -> Tabulation -> Space Optimal — [`Solution1223_DiceRollSimulation_Approach1.java`](./Solution1223_DiceRollSimulation_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:

        O(N * 6 * 15) = O(N)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:

        O( 7 * 16) = O(k) constant
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/dice-roll-simulation/solutions/6692783/)_

```java
import java.util.*;

//Space Optimal
public class Solution1223_DiceRollSimulation_Approach1 {
    int mod = (int)(1e9 + 7);
    int solve(int n,int[] max){
        int[][] next  =new int[7][16];
        int[][] curr  =new int[7][16];
        for(int last = 0;last <=6;last++)
            Arrays.fill(next[last],1);
        for(int ind = n-1;ind>=0;ind--){
            for(int last = 6;last>=0;last--){
                for(int f = 0;f<=15;f++){
                    int ans = 0;
                    for(int i = 1;i<=6;i++){
                        if(last == i && max[last-1]>f)
                            ans = (ans + next[i][f+1])%mod;
                        else if(last != i) 
                            ans = (ans + next[i][1])%mod;
                    }
                    curr[last][f] = ans;
                }
            }
            int[][] temp = next;
            next = curr;
            curr = temp;
        }
        return next[0][0];
    }
    public int dieSimulator(int n, int[] rollMax) {
        return solve(n,rollMax);
    }
}
```

### 💡 Approach 2: Java Solution using memoization — [`Solution1223_DiceRollSimulation_Approach2.java`](./Solution1223_DiceRollSimulation_Approach2.java)

#### 📝 Explanation

**Intuition**

We have n dice rolls and we need to get the number of distinct sequences we can have from the dice rolls, with the constraint that a number i can appear only rollMax[i] consecutive times. We can do a normal recursion where we reduce the number of rolls in each turn and for each turn try to select one of the 6 faces, but here we need to check if the newly selected face matches the previous one and if the same face has one more consecutive roll available then continue otherwise choose another face.

_Explanation source: [original post](https://leetcode.com/problems/dice-roll-simulation/solutions/6165662/)_

```java
import java.util.*;

public class Solution1223_DiceRollSimulation_Approach2 {
    int mod;
    long[][][] dp;
    public long getTotalWays(int rem, int[] rollMax, int prev, int streak) {
        if(rem == 0) {
            return 1;
        }

        if(dp[rem][prev][streak] != -1){
            return dp[rem][prev][streak];
        }

        long total = 0;
        for(int i = 1; i <= 6; i++) {
            if(prev == i) {
                if(rollMax[i-1] >= (streak+1)) {
                    total += (getTotalWays(rem-1, rollMax, prev, streak+1) % mod);
                    total = total % mod;
                }
            }
            else{
                total += (getTotalWays(rem-1, rollMax, i, 1) % mod);
                total = total % mod;
            }
        }
        dp[rem][prev][streak] = total;
        return dp[rem][prev][streak];
    }
    public int dieSimulator(int n, int[] rollMax) {
        mod = 1_000_000_007;
        dp = new long[n+1][7][16];
        for(int i = 0; i <= n; i++){
            for(int j = 0; j < 7; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return (int)getTotalWays(n, rollMax, 0, 0)%mod;
    }
}
```

### 💡 Approach 3: Simple and Beginner Friendly DP Solution  — [`Solution1223_DiceRollSimulation_Approach3.java`](./Solution1223_DiceRollSimulation_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/dice-roll-simulation/solutions/6912330/)_

```java
import java.util.*;

public class Solution1223_DiceRollSimulation_Approach3 {
    long dp[][];
    long mod=1000000007;
    public int dieSimulator(int n, int[] arr) {
        dp=new long[n+1][7];
        for(long is[]:dp)Arrays.fill(is,-1);
        return (int)solve(n,arr,-1);
    }
    public  long solve(int n,int arr[],int prev){
        if(n==0){
            return 1;
        }
        if(n<0)return 0;
        if(dp[n][prev+1]!=-1)return dp[n][prev+1];
        long ans=0;
        for(int i=0;i<arr.length;i++){
            if(i!=prev){
                for(int j=1;j<=arr[i];j++){
          //  if(n-j<0)break;
           ans=(ans+ solve(n-j,arr,i))%mod;
            }
        }
        }
        
        return dp[n][prev+1]= ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1223_DiceRollSimulation_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1223_dice_roll_simulation/java/Solution1223_DiceRollSimulation_Approach1Test.java)
- [`Solution1223_DiceRollSimulation_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1223_dice_roll_simulation/java/Solution1223_DiceRollSimulation_Approach2Test.java)
- [`Solution1223_DiceRollSimulation_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1223_dice_roll_simulation/java/Solution1223_DiceRollSimulation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
