<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2463 — Minimum Total Distance Traveled

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2463** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution2463_MinimumTotalDistanceTraveled_Approach1.java`](./Solution2463_MinimumTotalDistanceTraveled_Approach1.java) · [`Solution2463_MinimumTotalDistanceTraveled_Approach2.java`](./Solution2463_MinimumTotalDistanceTraveled_Approach2.java) · [`Solution2463_MinimumTotalDistanceTraveled_Approach3.java`](./Solution2463_MinimumTotalDistanceTraveled_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-total-distance-traveled/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are some robots and factories on the X-axis. You are given an integer array `robot` where `robot[i]` is the position of the `i^th` robot. You are also given a 2D integer array `factory` where `factory[j] = [position_j, limit_j]` indicates that `position_j` is the position of the `j^th` factory and that the `j^th` factory can repair at most `limit_j` robots.

The positions of each robot are **unique**. The positions of each factory are also **unique**. Note that a robot can be **in the same position** as a factory initially.

All the robots are initially broken; they keep moving in one direction. The direction could be the negative or the positive direction of the X-axis. When a robot reaches a factory that did not reach its limit, the factory repairs the robot, and it stops moving.

**At any moment** , you can set the initial direction of moving for **some** robot. Your target is to minimize the total distance traveled by all the robots.

Return _the minimum total distance traveled by all the robots_. The test cases are generated such that all the robots can be repaired.

**Note that**

  * All robots move at the same speed.
  * If two robots move in the same direction, they will never collide.
  * If two robots move in opposite directions and they meet at some point, they do not collide. They cross each other.
  * If a robot passes by a factory that reached its limits, it crosses it as if it does not exist.
  * If the robot moved from a position `x` to a position `y`, the distance it moved is `|y - x|`.



**Example 1:**

![](./images/lc_2463_minimum_total_distance_traveled_img1.jpg)
    
    
    **Input:** robot = [0,4,6], factory = [[2,2],[6,2]]
    **Output:** 4
    **Explanation:** As shown in the figure:
    - The first robot at position 0 moves in the positive direction. It will be repaired at the first factory.
    - The second robot at position 4 moves in the negative direction. It will be repaired at the first factory.
    - The third robot at position 6 will be repaired at the second factory. It does not need to move.
    The limit of the first factory is 2, and it fixed 2 robots.
    The limit of the second factory is 2, and it fixed 1 robot.
    The total distance is |2 - 0| + |2 - 4| + |6 - 6| = 4. It can be shown that we cannot achieve a better total distance than 4.
    

**Example 2:**

![](./images/lc_2463_minimum_total_distance_traveled_img2.jpg)
    
    
    **Input:** robot = [1,-1], factory = [[-2,1],[2,1]]
    **Output:** 2
    **Explanation:** As shown in the figure:
    - The first robot at position 1 moves in the positive direction. It will be repaired at the second factory.
    - The second robot at position -1 moves in the negative direction. It will be repaired at the first factory.
    The limit of the first factory is 1, and it fixed 1 robot.
    The limit of the second factory is 1, and it fixed 1 robot.
    The total distance is |2 - 1| + |(-2) - (-1)| = 2. It can be shown that we cannot achieve a better total distance than 2.
    

**Constraints:**

  * `1 <= robot.length, factory.length <= 100`
  * `factory[j].length == 2`
  * `-10^9 <= robot[i], position_j <= 10^9`
  * `0 <= limit_j <= robot.length`
  * The input will be generated such that it is always possible to repair every robot.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2463_MinimumTotalDistanceTraveled_Approach1.java`](./Solution2463_MinimumTotalDistanceTraveled_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Code (all beats 100%)**

**Without Comments**

**Complexity**

- Time complexity: O(MN)

- Space complexity: O(MN)

**Explanation**

---

**Intuition**

- Each robot needs to be repaired at a factory
- Factories have repair limits
- Robots can move in either direction
- Goal is to minimize total distance traveled

**Approach**

- The solution uses dynamic programming with the following approach:
- Sort both robots and factories by position to make optimal assignments easier
- Create a DP table where:
    - dp[i][j] represents minimum distance needed for robots[i:] using factories[j:]
    - i represents robot index
    - j represents factory index

**Step by Step**

1. Initial Setup

2. DP Table Creation

3. Main DP Loop Structure

4. Distance Calculation

5.  Queue Management

6. State Update

**Key**

1. Sorting ensures we can process positions in order
2. DP table stores minimum distances for subproblems
3. Double loop processes all robot-factory combinations
4. Prefix sum tracks cumulative distances
5. Deque optimization maintains valid factory assignments
6. Final state gives minimum total distance

**Optimalization**

- Processing factories from right to left
- Considering each robot\'s potential assignments
- Using the deque to maintain factory capacity constraints
- Tracking minimum distances in the DP table

The final answer dp[0][0] represents the minimum total distance for all robots to reach their optimal factories.

**Still dont understand Dynamic Programming**

**Video with IMO best explained**: google "15. Dynamic Programming, Part 1: SRTBOT, Fib, DAGs, Bowling" , "Dynamic Programming - Learn to Solve Algorithmic Problems & Coding Challenges"
(leetscode flag video in solution :)

**List DP for begginers**: https://leetcode.com/problem-list/atwflvk7/

---
**Most common Interview Dynamic Programming Problems**

From the most to the least common  (from GitHub/reddit):

[[1143. Longest Common Subsequence]](https://leetcode.com/problems/longest-common-subsequence) [[300. Longest Increasing Subsequence]](https://leetcode.com/problems/longest-increasing-subsequence)  [[73. Set Matrix Zeroes]](https://leetcode.com/problems/edit-distance) [[5. Longest Palindromic Substring]](https://leetcode.com/problems/longest-palindromic-substring) [[2035. Partition Array Into Two Arrays to Minimize Sum Difference]](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/description/)[[32. Longest Valid Parentheses]](https://leetcode.com/problems/longest-valid-parentheses/description/?envType=study-plan-v2&envId=top-100-liked)

**Easy (common in junior lvl):** [[70. Climbing Stairs]](https://leetcode.com/problems/climbing-stairs/description/) [[118. Pascal\'s Triangle
]](https://leetcode.com/problems/pascals-triangle/description/)

**Interview Priorities**

| Patterns                | Difficulty | Interview Frequently           |
|----------------------|---------------------|----------------------|
| **Two Pointers**         | **Easy**                | **High**                 |
| **Sliding Window**       | **Easy**                | **High**                 |
| **Breadth-First Search** | **Easy**                | **High**                 |
| **Depth-First Search**   | **Medium**              | **High**                 |
| **Backtracking**         | **High**                | **High**                 |
| Heap                 | Medium              | Medium               |
| Binary Search        | Easy                | Medium               |
| Dynamic Programming  | High                | Medium               |
| Divide and Conquer   | Medium              | Low                  |
| Trie                 | Medium              | Low                  |
| Union Find           | Medium              | Low                  |
| Greedy               | High                | Low                  |

_Explanation source: [original post](https://leetcode.com/problems/minimum-total-distance-traveled/solutions/5988185/)_

```java
import java.util.*;

public class Solution2463_MinimumTotalDistanceTraveled_Approach1 {

    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
        // Sort robots and factories by position
        Collections.sort(robot);
        Arrays.sort(factory, Comparator.comparingInt(a -> a[0]));

        // Flatten factory positions according to their capacities
        List<Integer> factoryPositions = new ArrayList<>();
        for (int[] f : factory) {
            for (int i = 0; i < f[1]; i++) {
                factoryPositions.add(f[0]);
            }
        }

        // Recursively calculate minimum total distance with memoization
        return calculateMinDistance(0, 0, robot, factoryPositions);
    }

    private long calculateMinDistance(
        int robotIdx,
        int factoryIdx,
        List<Integer> robot,
        List<Integer> factoryPositions
    ) {
        // All robots assigned
        if (robotIdx == robot.size()) return 0;
        // No factories left to assign
        if (factoryIdx == factoryPositions.size()) return (long) 1e12;

        // Option 1: Assign current robot to current factory
        long assign =
            Math.abs(robot.get(robotIdx) - factoryPositions.get(factoryIdx)) +
            calculateMinDistance(
                robotIdx + 1,
                factoryIdx + 1,
                robot,
                factoryPositions
            );

        // Option 2: Skip current factory for the current robot
        long skip = calculateMinDistance(
            robotIdx,
            factoryIdx + 1,
            robot,
            factoryPositions
        );

        // Take the minimum and store in memo
        return Math.min(assign, skip);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2463_MinimumTotalDistanceTraveled_Approach2.java`](./Solution2463_MinimumTotalDistanceTraveled_Approach2.java)

```java
import java.util.*;

public class Solution2463_MinimumTotalDistanceTraveled_Approach2 {

    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
        // Sort robots and factories by position
        Collections.sort(robot);
        Arrays.sort(factory, Comparator.comparingInt(a -> a[0]));

        // Flatten factory positions according to their capacities
        List<Integer> factoryPositions = new ArrayList<>();
        for (int[] f : factory) {
            for (int i = 0; i < f[1]; i++) {
                factoryPositions.add(f[0]);
            }
        }

        int robotCount = robot.size();
        int factoryCount = factoryPositions.size();
        long[][] memo = new long[robotCount][factoryCount];
        for (long[] row : memo) Arrays.fill(row, -1);

        // Recursively calculate minimum total distance with memoization
        return calculateMinDistance(0, 0, robot, factoryPositions, memo);
    }

    private long calculateMinDistance(
        int robotIdx,
        int factoryIdx,
        List<Integer> robot,
        List<Integer> factoryPositions,
        long[][] memo
    ) {
        // All robots assigned
        if (robotIdx == robot.size()) return 0;
        // No factories left to assign
        if (factoryIdx == factoryPositions.size()) return (long) 1e12;
        // Check memo
        if (memo[robotIdx][factoryIdx] != -1) return memo[robotIdx][factoryIdx];

        // Option 1: Assign current robot to current factory
        long assign =
            Math.abs(robot.get(robotIdx) - factoryPositions.get(factoryIdx)) +
            calculateMinDistance(
                robotIdx + 1,
                factoryIdx + 1,
                robot,
                factoryPositions,
                memo
            );

        // Option 2: Skip current factory for the current robot
        long skip = calculateMinDistance(
            robotIdx,
            factoryIdx + 1,
            robot,
            factoryPositions,
            memo
        );

        // Take the minimum and store in memo
        memo[robotIdx][factoryIdx] = Math.min(assign, skip);
        return memo[robotIdx][factoryIdx];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2463_MinimumTotalDistanceTraveled_Approach3.java`](./Solution2463_MinimumTotalDistanceTraveled_Approach3.java)

```java
import java.util.*;

public class Solution2463_MinimumTotalDistanceTraveled_Approach3 {

    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
        // Sort robots and factories by position
        Collections.sort(robot);
        Arrays.sort(factory, Comparator.comparingInt(a -> a[0]));

        // Flatten factory positions according to their capacities
        List<Integer> factoryPositions = new ArrayList<>();
        for (int[] f : factory) {
            for (int i = 0; i < f[1]; i++) {
                factoryPositions.add(f[0]);
            }
        }

        int robotCount = robot.size();
        int factoryCount = factoryPositions.size();

        // Initialize dp array
        long[][] dp = new long[robotCount + 1][factoryCount + 1];

        // Initialize base cases
        for (int i = 0; i < robotCount; i++) {
            dp[i][factoryCount] = (long) 1e12; // No factories left
        }

        // Fill DP table bottom-up
        for (int i = robotCount - 1; i >= 0; i--) {
            for (int j = factoryCount - 1; j >= 0; j--) {
                // Option 1: Assign current robot to current factory
                long assign =
                    Math.abs(robot.get(i) - factoryPositions.get(j)) +
                    dp[i + 1][j + 1];

                // Option 2: Skip current factory for the current robot
                long skip = dp[i][j + 1];

                // Take the minimum option
                dp[i][j] = Math.min(assign, skip);
            }
        }

        // Minimum distance starting from first robot and factory
        return dp[0][0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2463_MinimumTotalDistanceTraveled_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2463_minimum_total_distance_traveled/java/Solution2463_MinimumTotalDistanceTraveled_Approach1Test.java)
- [`Solution2463_MinimumTotalDistanceTraveled_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2463_minimum_total_distance_traveled/java/Solution2463_MinimumTotalDistanceTraveled_Approach2Test.java)
- [`Solution2463_MinimumTotalDistanceTraveled_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2463_minimum_total_distance_traveled/java/Solution2463_MinimumTotalDistanceTraveled_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
