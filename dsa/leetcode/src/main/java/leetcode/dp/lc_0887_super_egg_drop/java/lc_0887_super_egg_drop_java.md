<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #887 — Super Egg Drop

### *Dynamic Programming · Math, Binary Search, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#887** | 🔴 Hard | Math, Binary Search, Dynamic Programming | [`Solution0887_SuperEggDrop_Approach1.java`](./Solution0887_SuperEggDrop_Approach1.java) · [`Solution0887_SuperEggDrop_Approach2.java`](./Solution0887_SuperEggDrop_Approach2.java) | [Open Problem](https://leetcode.com/problems/super-egg-drop/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `k` identical eggs and you have access to a building with `n` floors labeled from `1` to `n`.

You know that there exists a floor `f` where `0 <= f <= n` such that any egg dropped at a floor **higher** than `f` will **break** , and any egg dropped **at or below** floor `f` will **not break**.

Each move, you may take an unbroken egg and drop it from any floor `x` (where `1 <= x <= n`). If the egg breaks, you can no longer use it. However, if the egg does not break, you may **reuse** it in future moves.

Return _the**minimum number of moves** that you need to determine **with certainty** what the value of _`f` is.

**Example 1:**
    
    
    **Input:** k = 1, n = 2
    **Output:** 2
    **Explanation:**
    Drop the egg from floor 1. If it breaks, we know that f = 0.
    Otherwise, drop the egg from floor 2. If it breaks, we know that f = 1.
    If it does not break, then we know f = 2.
    Hence, we need at minimum 2 moves to determine with certainty what the value of f is.
    

**Example 2:**
    
    
    **Input:** k = 2, n = 6
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** k = 3, n = 14
    **Output:** 4
    

**Constraints:**

  * `1 <= k <= 100`
  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: [Hard -> Easy🔥] | DP with Binary Search Optimization Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0887_SuperEggDrop_Approach1.java`](./Solution0887_SuperEggDrop_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The **Super Egg Drop** problem is a classic optimization puzzle. We want to find the minimum number of attempts needed to determine the highest floor from which an egg can be dropped without breaking, given $k$ eggs and $n$ floors.

If you drop an egg from floor `mid`:

1. **It breaks:** You now have $k-1$ eggs and must check the $mid-1$ floors below.
2. **It doesn't break:** You still have $k$ eggs and must check the remaining $n-mid$ floors above.

We want to minimize the worst-case scenario. However, a standard linear search for the best `mid` results in $O(k \cdot n^2)$, which is too slow. Since the "broken" case increases with the floor number and the "not broken" case decreases, we can use **Binary Search** to find the intersection point where the worst of the two cases is minimized.

---

**🚀 Approach**

1. **State Definition:** `solve(eggs, floors)` returns the minimum attempts needed for a given number of eggs and floors.
2. **Base Cases:**
* If `floors` is 0 or 1, we need `floors` attempts.
* If we only have 1 egg, we must start from the 1st floor and go up, needing `floors` attempts.

3. **Memoization:** Store results in a 2D array `dp[k+1][n+1]` to avoid re-solving the same subproblems.
4. **Binary Search Optimization:**
* Instead of iterating `mid` from 1 to `floors`, we use binary search to find the optimal `mid`.
* `breakCase` (downward) is monotonically increasing with `mid`.
* `notBreakCase` (upward) is monotonically decreasing with `mid`.
* We move `low` or `high` to find the point where these two values are as close as possible.

5. **Minimax Calculation:** At each step, we take `1 + max(breakCase, notBreakCase)` and update our global minimum `ans`.

---

**📈 Complexity**

* **Time complexity:** $O(k \cdot n \log n)$ — There are $k \cdot n$ states, and each state uses Binary Search ($O(\log n)$) to find the optimal floor.
* **Space complexity:** $O(k \cdot n)$ — To store the memoization table.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/super-egg-drop/solutions/7608808/)_

```java
import java.util.*;

public class Solution0887_SuperEggDrop_Approach1 {
    int[][] dp;

    public int superEggDrop(int k, int n) {
        dp = new int[k + 1][n + 1];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(k, n);
    }

    int solve(int eggs, int floors) {
        if (floors <= 1 || eggs == 1)
            return floors;

        if (dp[eggs][floors] != -1)
            return dp[eggs][floors];

        int low = 1, high = floors;
        int ans = Integer.MAX_VALUE;

        // Binary search to find the optimal floor to drop the egg
        while (low <= high) {
            int mid = (low + high) / 2;

            int breakCase = solve(eggs - 1, mid - 1);
            int notBreakCase = solve(eggs, floors - mid);

            // Attempts in worst case for current mid
            int temp = 1 + Math.max(breakCase, notBreakCase);
            ans = Math.min(ans, temp);

            if (breakCase > notBreakCase)
                high = mid - 1; // Attempt was too high, focus on lower floors
            else
                low = mid + 1;  // Attempt was too low, focus on higher floors
        }

        return dp[eggs][floors] = ans;
    }
}
```

### 💡 Approach 2: 🥚Super Egg Drop: Easy from TLE to Optimized — [`Solution0887_SuperEggDrop_Approach2.java`](./Solution0887_SuperEggDrop_Approach2.java)

#### 📝 Explanation

**🥚 Super Egg Drop**

**I have attached normal dp solution as well which is giving TLE(For initial reference) then optimize that to Binary Search**

You can find that in Code tab along with Java Code

**Intuition**

The classic **egg drop problem** asks: given `k` eggs and `n` floors, what is the minimum number of moves required to determine the critical floor (the highest floor from which an egg can be dropped without breaking)?

Key insights:
- If we drop an egg from a floor:
  - **Egg breaks** → we must search below with one fewer egg.
  - **Egg doesn’t break** → we must search above with the same number of eggs.
- We want to minimize the worst-case number of moves.
- A naive recursive solution is too slow. We optimize using **binary search** and **memoization (DP)**.

---

**Approach**

1. **Base cases**:
   - `n == 0` → 0 moves.
   - `n == 1` → 1 move.
   - `k == 1` → must do linear search → `n` moves.

2. **Memoization**:
   - Use a 2D DP array `dp[k][n]` to store results and avoid recomputation.

3. **Binary search optimization**:
   - Instead of trying every floor (which is `O(n)`), use binary search to minimize the worst-case:
     - Drop from `mid` floor.
     - Compute:
       - `broke = eggDrop(k-1, mid-1)` → egg breaks.
       - `noBroke = eggDrop(k, n-mid)` → egg survives.
     - Worst case = `max(broke, noBroke) + 1`.
   - Adjust search range based on which side is larger:
     - If `broke > noBroke`, move search down.
     - Else, move search up.

4. **Result**:
   - Store the minimum moves in `dp[k][n]`.

---

**Complexity**

- **Time Complexity**:
  - Each state `(k, n)` is computed once.
  - Binary search reduces the recurrence to `O(log n)` per state.
  - Overall: `O(k * n * log n)`.

- **Space Complexity**:
  - DP table of size `(k+1) x (n+1)`.
  - Overall: `O(k * n)`.

---

**Example Walkthrough**

For `k = 2, n = 6`:
- Drop from floor 3:
  - If egg breaks → check floors 1–2 with 1 egg.
  - If egg survives → check floors 4–6 with 2 eggs.
- Worst case = 3 moves.
- This matches the annotated trace in the code:

**🥚 Egg Drop Decision Tree (k = 2, n = 6)**

---

**Summary**

- **Intuition**: Minimize worst-case moves by balancing between egg break and no-break scenarios.
- **Approach**: Use recursion + memoization + binary search to optimize.
- **Complexity**: `O(k * n * log n)` time, `O(k * n)` space.
- **Result**: Efficient solution to the Super Egg Drop problem.

---

_Explanation source: [original post](https://leetcode.com/problems/super-egg-drop/solutions/7486519/)_

```java
import java.util.*;

public class Solution0887_SuperEggDrop_Approach2 {
    int[][] dp;
    public int superEggDrop(int k, int n) {
        dp = new int[k+1][n+1];
        for(int[] dpin : dp) Arrays.fill(dpin,-1);

        return eggDrop(k,n);
    }

    public int eggDrop(int k, int n){
        // For 1floor 1 move is needed, for no/zero floor 0-moves
        if(n==0 || n==1) return n;

        // if there is only egg we can't take risk to break it so have to do linear search
        if(k==1) return n;

        if(dp[k][n]!=-1) return dp[k][n];

        int ans = n,i=1,nn = n;
        // ans is minimum moves needed for n floors with k eggs
        // using binary search in range (1,n) but can't use n as modifying can change value

        while(i<=nn){
            int mid = i + (nn-i)/2;

            int broke = eggDrop(k-1,mid-1);
            // here we have original n not temp nn 
            int noBroke = eggDrop(k,n-mid);

            if(broke>noBroke) nn = mid-1;
            else i = mid+1;

            ans = Math.min(ans,Math.max(broke,noBroke) + 1);
        }
        return dp[k][n] = ans;
    }
}
// 0 1 2 3 4 5 6 
// 3 - break                 | no-break
// 1 - break | nobreak       | 5- break    | nobreak
// 0 answer  | 2-tick        | 4 answer    | 6-answer
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0887_SuperEggDrop_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0887_super_egg_drop/java/Solution0887_SuperEggDrop_Approach1Test.java)
- [`Solution0887_SuperEggDrop_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0887_super_egg_drop/java/Solution0887_SuperEggDrop_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
