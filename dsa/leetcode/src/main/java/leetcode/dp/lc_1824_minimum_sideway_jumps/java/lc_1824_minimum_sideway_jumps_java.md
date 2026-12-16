<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1824 — Minimum Sideway Jumps

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1824** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution1824_MinimumSidewayJumps_Approach1.java`](./Solution1824_MinimumSidewayJumps_Approach1.java) · [`Solution1824_MinimumSidewayJumps_Approach2.java`](./Solution1824_MinimumSidewayJumps_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-sideway-jumps/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **3 lane road** of length `n` that consists of `n + 1` **points** labeled from `0` to `n`. A frog **starts** at point `0` in the **second** lane**** and wants to jump to point `n`. However, there could be obstacles along the way.

You are given an array `obstacles` of length `n + 1` where each `obstacles[i]` (**ranging from 0 to 3**) describes an obstacle on the lane `obstacles[i]` at point `i`. If `obstacles[i] == 0`, there are no obstacles at point `i`. There will be **at most one** obstacle in the 3 lanes at each point.

  * For example, if `obstacles[2] == 1`, then there is an obstacle on lane 1 at point 2.



The frog can only travel from point `i` to point `i + 1` on the same lane if there is not an obstacle on the lane at point `i + 1`. To avoid obstacles, the frog can also perform a **side jump** to jump to **another** lane (even if they are not adjacent) at the **same** point if there is no obstacle on the new lane.

  * For example, the frog can jump from lane 3 at point 3 to lane 1 at point 3.



Return _the**minimum number of side jumps** the frog needs to reach **any lane** at point n starting from lane `2` at point 0._

**Note:** There will be no obstacles on points `0` and `n`.

**Example 1:**

![](./images/lc_1824_minimum_sideway_jumps_img1.png)
    
    
    **Input:** obstacles = [0,1,2,3,0]
    **Output:** 2 
    **Explanation:** The optimal solution is shown by the arrows above. There are 2 side jumps (red arrows).
    Note that the frog can jump over obstacles only when making side jumps (as shown at point 2).
    

**Example 2:**

![](./images/lc_1824_minimum_sideway_jumps_img2.png)
    
    
    **Input:** obstacles = [0,1,1,3,3,0]
    **Output:** 0
    **Explanation:** There are no obstacles on lane 2. No side jumps are required.
    

**Example 3:**

![](./images/lc_1824_minimum_sideway_jumps_img3.png)
    
    
    **Input:** obstacles = [0,2,1,0,3,0]
    **Output:** 2
    **Explanation:** The optimal solution is shown by the arrows above. There are 2 side jumps.
    

**Constraints:**

  * `obstacles.length == n + 1`
  * `1 <= n <= 5 * 10^5`
  * `0 <= obstacles[i] <= 3`
  * `obstacles[0] == obstacles[n] == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Java Solution !! — [`Solution1824_MinimumSidewayJumps_Approach1.java`](./Solution1824_MinimumSidewayJumps_Approach1.java)

```java
import java.util.*;

public class Solution1824_MinimumSidewayJumps_Approach1 {
    public int minSideJumps(int[] arr) {
        int dp [][] = new int[arr.length][3];
        for(int [] outer: dp){
            Arrays.fill(outer,Integer.MAX_VALUE);
        }
        return helper(0,arr,dp,1);
    }

    private static int helper(int idx,int [] arr,int [] [] dp,int lane){
        if(idx == arr.length-1)return 0;

        if(dp[idx][lane] != Integer.MAX_VALUE)return dp[idx][lane];

        int min = Integer.MAX_VALUE;
        if(lane+1 != arr[idx+1]){
            
            min = helper(idx+1,arr,dp,lane);
        }
        else{
            for(int i = 0;i<=2;i++){
                if(lane == i || i+1 == arr[idx] )continue;
                dp[idx][i] =  helper(idx,arr,dp,i); 
                min = Math.min(1+dp[idx][i],min);    
            }
        }
        return dp[idx][lane] = min;
    }
}
```

### 💡 Approach 2: ❌DP | ❌Recursion | ❌Memoization : 🧠 Simply Traversing Backwards [very intuitive] — [`Solution1824_MinimumSidewayJumps_Approach2.java`](./Solution1824_MinimumSidewayJumps_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem looks like a classic dynamic programming case where we track the minimal number of side jumps needed at each step across all lanes.
**However**, since the race is guaranteed to be finishable and obstacles are sparse, we can simplify by tracking lane availability backward.
- We traverse the obstacles array backward from the finish line to the start.
- At each point, we add the current obstacle's lane to a set of blocked lanes.
- When the set contains all 3 lanes, it signals that a side jump must have been made earlier:
    - We increment the move count,
    - Reset the set,
    - Add back the current obstacle to keep tracking.
- After resetting, we also check and add the previous obstacle (if it exists) to maintain continuity.
- Once finished, we check if lane 2 (the starting lane) is blocked and add one final move if needed.

This method lets us solve the problem without DP, recursion, or memoization.

**Approach**

<!-- Describe your approach to solving the problem. -->
We iterate backwards through the obstacles array, maintaining a Set that records the lanes that are blocked at each point. Every time the set grows to size 3 (meaning all lanes are blocked at that point), we count that as a moment where a side jump must have happened earlier to avoid getting stuck. After making this jump (incrementing moves), we clear the set and continue tracking from the current obstacle to avoid missing continuity. Finally, we check if the frog’s starting lane (lane 2) is still blocked at the start; if it is, we add one last move to switch into lane 2.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
We iterate through the obstacles array once, and all set operations (add, clear, contains) are 𝑂(1).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
We only maintain a set of at most 3 elements, regardless of input size, so space usage is constant.

_Explanation source: [original post](https://leetcode.com/problems/minimum-sideway-jumps/solutions/6718482/)_

```java
import java.util.*;

public class Solution1824_MinimumSidewayJumps_Approach2 {
    public int minSideJumps(int[] obstacles) {
        int moves = 0;
        Set<Integer> blocked = new HashSet<>();

        // Traverse from the end back to the start
        for (int i = obstacles.length - 1; i >= 0; i--) {
            if (obstacles[i] == 0) continue; // No obstacle at this point, skip it

            blocked.add(obstacles[i]); // Track the blocked lane at this point

            // If all 3 lanes are blocked, we must have made a side jump earlier
            if (blocked.size() == 3) {
                moves++; // Count the side jump
                blocked.clear(); // Reset the set for the next phase
                blocked.add(obstacles[i]); // Add current obstacle back since it's still here

                // Add the previous obstacle (if it exists) to maintain continuity
                if (i + 1 < obstacles.length && obstacles[i + 1] != 0) {
                    blocked.add(obstacles[i + 1]);
                }
            }
        }

        // At the end, if lane 2 (the frog’s starting lane) is blocked,
        // we need one final side jump to move into lane 2
        if (blocked.contains(2)) {
            moves++;
        }
        return moves;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1824_MinimumSidewayJumps_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1824_minimum_sideway_jumps/java/Solution1824_MinimumSidewayJumps_Approach1Test.java)
- [`Solution1824_MinimumSidewayJumps_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1824_minimum_sideway_jumps/java/Solution1824_MinimumSidewayJumps_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
