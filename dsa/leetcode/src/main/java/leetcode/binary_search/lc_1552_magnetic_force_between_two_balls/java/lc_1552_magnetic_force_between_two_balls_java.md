<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1552 — Magnetic Force Between Two Balls

### *Binary Search · Array, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1552** | 🟡 Medium | Array, Binary Search, Sorting | [`Solution1552_MagneticForceBetweenTwoBalls.java`](./Solution1552_MagneticForceBetweenTwoBalls.java) | [Open Problem](https://leetcode.com/problems/magnetic-force-between-two-balls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In the universe Earth C-137, Rick discovered a special form of magnetic force between two balls if they are put in his new invented basket. Rick has `n` empty baskets, the `i^th` basket is at `position[i]`, Morty has `m` balls and needs to distribute the balls into the baskets such that the **minimum magnetic force** between any two balls is **maximum**.

Rick stated that magnetic force between two different balls at positions `x` and `y` is `|x - y|`.

Given the integer array `position` and the integer `m`. Return _the required force_.

**Example 1:**

![](./images/lc_1552_magnetic_force_between_two_balls_img1.jpg)
    
    
    **Input:** position = [1,2,3,4,7], m = 3
    **Output:** 3
    **Explanation:** Distributing the 3 balls into baskets 1, 4 and 7 will make the magnetic force between ball pairs [3, 3, 6]. The minimum magnetic force is 3. We cannot achieve a larger minimum magnetic force than 3.
    

**Example 2:**
    
    
    **Input:** position = [5,4,3,2,1,1000000000], m = 2
    **Output:** 999999999
    **Explanation:** We can use baskets 1 and 1000000000.
    

**Constraints:**

  * `n == position.length`
  * `2 <= n <= 10^5`
  * `1 <= position[i] <= 10^9`
  * All integers in `position` are **distinct**.
  * `2 <= m <= position.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1552_MagneticForceBetweenTwoBalls.java`](./Solution1552_MagneticForceBetweenTwoBalls.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**If you want a video for this question please write in the comments**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is to distribute `m` balls into `n` baskets such that the minimum magnetic force between any two balls is maximized. The magnetic force between two balls at positions `x` and `y` is defined as `|x - y|`.

This can be approached as a maximization problem where we want to find the largest possible minimum distance between any two balls. Binary search is a suitable technique for this type of optimization problem because it allows us to efficiently explore the range of possible minimum distances.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Sorting**:
   - First, we sort the array of basket positions. This helps us to efficiently check the possible placement of balls in increasing order of positions.

2. **Binary Search**:
   - We perform binary search on the possible values of the minimum distance (`dist`) between two balls.
   - The lower bound (`lo`) of our search range is `1` (the smallest possible distance).
   - The upper bound (`hi`) is `(position[n-1] - position[0]) / (m-1)`, which is the maximum possible minimum distance when placing `m` balls in `n` baskets.

3. **Placement Check**:
   - For each mid value in our binary search, we check if it is possible to place `m` balls such that the minimum distance between any two balls is at least `mid`.
   - We start by placing the first ball in the first basket and then attempt to place each subsequent ball in the next available basket that is at least `mid` distance away from the last placed ball.
   - If we successfully place all `m` balls, it means `mid` is a feasible distance, and we try for a larger distance. If not, we try a smaller distance.

**Complexity**

- **Time Complexity**:
  - Sorting the `position` array takes \\(O(n \\log n)\\).
  - Binary search involves \\(O(\\log((position[n-1] - position[0]) / (m-1)))\\) iterations.
  - Each iteration of binary search involves a linear scan through the baskets to check the feasibility, which takes \\(O(n)\\).
  - Combining these, the overall time complexity is \\(O(n \\log n + n \\log ((position[n-1] - position[0]) / (m-1)))\\).

- **Space Complexity**:
  - The space complexity is \\(O(1)\\) as we are only using a few extra variables for binary search and placement check.

**Step by Step Explanation**

**Explanation Using Tables**

To explain the logic using tables, you can break down the steps as follows:

1. **Initial Setup and Sorting**:
   - Sort the `position` array.
   - Initialize `lo` and `hi` for binary search range.

2. **Binary Search**:
   - Perform binary search to find the maximum possible minimum distance.
   - For each `mid` value, check if it is possible to place `m` balls with at least `mid` distance apart.

3. **Placement Check**:
   - Traverse the `position` array to place balls.
   - Use a counter to count the number of balls placed and update the position of the last placed ball.
   - If the required number of balls are placed, return `true`, otherwise return `false`.

| Step                | Description                                                                                                  |
|---------------------|--------------------------------------------------------------------------------------------------------------|
| Sort `position`     | Ensure the positions are in ascending order for easier placement checking.                                   |
| Initialize `lo`, `hi` | Set `lo` to 1 and `hi` to the maximum possible minimum distance `(position[n-1] - position[0]) / (m - 1)`.  |
| Binary Search       | Iterate until `lo` is less than or equal to `hi`. Calculate `mid` and check placement feasibility.            |
| Check Placement     | Start from the first position, place balls if the distance from the last placed ball is at least `mid`.       |
| Update Search Range | If placement is feasible, set `ans` to `mid` and move `lo` to `mid + 1`. Otherwise, move `hi` to `mid - 1`.  |
| Return Result       | The variable `ans` holds the maximum possible minimum distance after the search completes.                    |

_Explanation source: [original post](https://leetcode.com/problems/magnetic-force-between-two-balls/solutions/5339212/)_

```java
import java.util.*;

public class Solution1552_MagneticForceBetweenTwoBalls {

    // Check if we can place 'm' balls at 'position'
    // with each ball having at least 'x' gap.
    private boolean canPlaceBalls(int x, int[] position, int m) {
        // Place the first ball at the first position.
        int prevBallPos = position[0];
        int ballsPlaced = 1;

        // Iterate on each 'position' and place a ball there if we can place it.
        for (int i = 1; i < position.length && ballsPlaced < m; ++i) {
            int currPos = position[i];
            // Check if we can place the ball at the current position.
            if (currPos - prevBallPos >= x) {
                ballsPlaced += 1;
                prevBallPos = currPos;
            }
        }
        // If all 'm' balls are placed, return 'true'.
        return ballsPlaced == m;
    }

    public int maxDistance(int[] position, int m) {
        int answer = 0;
        int n = position.length;
        Arrays.sort(position);

        // Initial search space.
        int low = 1;
        int high = (int) Math.ceil(position[n - 1] / (m - 1.0));
        while (low <= high) {
            int mid = low + (high - low) / 2;
            // If we can place all balls having a gap at least 'mid',
            if (canPlaceBalls(mid, position, m)) {
                // then 'mid' can be our answer,
                answer = mid;
                // and discard the left half search space.
                low = mid + 1;
            } else {
                // Discard the right half search space.
                high = mid - 1;
            }
        }
        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1552_MagneticForceBetweenTwoBallsTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1552_magnetic_force_between_two_balls/java/Solution1552_MagneticForceBetweenTwoBallsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
