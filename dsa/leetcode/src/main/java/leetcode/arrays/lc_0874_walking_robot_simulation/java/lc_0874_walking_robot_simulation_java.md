<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #874 — Walking Robot Simulation

### *Arrays, Hashing & Greedy · Array, Hash Table, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#874** | 🟡 Medium | Array, Hash Table, Simulation | [`Solution0874_WalkingRobotSimulation_Approach1.java`](./Solution0874_WalkingRobotSimulation_Approach1.java) · [`Solution0874_WalkingRobotSimulation_Approach2.java`](./Solution0874_WalkingRobotSimulation_Approach2.java) · [`Solution0874_WalkingRobotSimulation_Approach3.java`](./Solution0874_WalkingRobotSimulation_Approach3.java) | [Open Problem](https://leetcode.com/problems/walking-robot-simulation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A robot on an infinite XY-plane starts at point `(0, 0)` facing north. The robot receives an array of integers `commands`, which represents a sequence of moves that it needs to execute. There are only three possible types of instructions the robot can receive:

  * `-2`: Turn left `90` degrees.
  * `-1`: Turn right `90` degrees.
  * `1 <= k <= 9`: Move forward `k` units, one unit at a time.



Some of the grid squares are `obstacles`. The `i^th` obstacle is at grid point `obstacles[i] = (x_i, y_i)`. If the robot runs into an obstacle, it will stay in its current location (on the block adjacent to the obstacle) and move onto the next command.

Return the **maximum squared Euclidean distance** that the robot reaches at any point in its path (i.e. if the distance is `5`, return `25`).

**Note:**

  * There can be an obstacle at `(0, 0)`. If this happens, the robot will ignore the obstacle until it has moved off the origin. However, it will be unable to return to `(0, 0)` due to the obstacle.
  * North means +Y direction.
  * East means +X direction.
  * South means -Y direction.
  * West means -X direction.



**Example 1:**

**Input:** commands = [4,-1,3], obstacles = []

**Output:** 25

**Explanation:**

The robot starts at `(0, 0)`:

  1. Move north 4 units to `(0, 4)`.
  2. Turn right.
  3. Move east 3 units to `(3, 4)`.



The furthest point the robot ever gets from the origin is `(3, 4)`, which squared is `3^2 + 4^2 = 25` units away.

**Example 2:**

**Input:** commands = [4,-1,4,-2,4], obstacles = [[2,4]]

**Output:** 65

**Explanation:**

The robot starts at `(0, 0)`:

  1. Move north 4 units to `(0, 4)`.
  2. Turn right.
  3. Move east 1 unit and get blocked by the obstacle at `(2, 4)`, robot is at `(1, 4)`.
  4. Turn left.
  5. Move north 4 units to `(1, 8)`.



The furthest point the robot ever gets from the origin is `(1, 8)`, which squared is `1^2 + 8^2 = 65` units away.

**Example 3:**

**Input:** commands = [6,-1,-1,6], obstacles = [[0,0]]

**Output:** 36

**Explanation:**

The robot starts at `(0, 0)`:

  1. Move north 6 units to `(0, 6)`.
  2. Turn right.
  3. Turn right.
  4. Move south 5 units and get blocked by the obstacle at `(0,0)`, robot is at `(0, 1)`.



The furthest point the robot ever gets from the origin is `(0, 6)`, which squared is `6^2 = 36` units away.

**Constraints:**

  * `1 <= commands.length <= 10^4`
  * `commands[i]` is either `-2`, `-1`, or an integer in the range `[1, 9]`.
  * `0 <= obstacles.length <= 10^4`
  * `-3 * 10^4 <= x_i, y_i <= 3 * 10^4`
  * The answer is guaranteed to be less than `2^31`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0874_WalkingRobotSimulation_Approach1.java`](./Solution0874_WalkingRobotSimulation_Approach1.java)

```java
import java.util.*;

public class Solution0874_WalkingRobotSimulation_Approach1 {

    private static final long HASH_MULTIPLIER = 60013; // Slightly larger than 2 * max coordinate value

    public int robotSim(int[] commands, int[][] obstacles) {
        // Store obstacles in an HashSet for efficient lookup
        Set<Long> obstacleSet = new HashSet<>();
        for (int[] obstacle : obstacles) {
            obstacleSet.add(hashCoordinates(obstacle[0], obstacle[1]));
        }

        // Define direction vectors: North, East, South, West
        int[][] directions = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        int[] currentPosition = { 0, 0 };
        int maxDistanceSquared = 0;
        int currentDirection = 0; // 0: North, 1: East, 2: South, 3: West

        for (int command : commands) {
            if (command == -1) {
                // Turn right
                currentDirection = (currentDirection + 1) % 4;
                continue;
            }
            if (command == -2) {
                // Turn left
                currentDirection = (currentDirection + 3) % 4;
                continue;
            }

            // Move forward
            int[] direction = directions[currentDirection];
            for (int step = 0; step < command; step++) {
                int nextX = currentPosition[0] + direction[0];
                int nextY = currentPosition[1] + direction[1];
                if (obstacleSet.contains(hashCoordinates(nextX, nextY))) {
                    break;
                }
                currentPosition[0] = nextX;
                currentPosition[1] = nextY;
            }

            maxDistanceSquared = Math.max(
                maxDistanceSquared,
                currentPosition[0] * currentPosition[0] +
                currentPosition[1] * currentPosition[1]
            );
        }

        return maxDistanceSquared;
    }

    // Hash function to convert (x, y) coordinates to a unique integer value
    private long hashCoordinates(long x, long y) {
        return x + HASH_MULTIPLIER * y;
    }
}
```

### 💡 Approach 2: Using Hash and Index || Simple Simulation || Beginner Friendly — [`Solution0874_WalkingRobotSimulation_Approach2.java`](./Solution0874_WalkingRobotSimulation_Approach2.java)

#### 📝 Explanation

**Idea**

- Start from `(0, 0)` facing **North**
- Process each command one by one
- Track direction using an index:
  - `0 = North`, `1 = East`, `2 = South`, `3 = West`
- Use a **set** to store obstacles for fast lookup
- Move **one step at a time** to correctly handle obstacles

At every step, we calculate the squared distance from origin and keep track of the maximum.

---

**Approach**

1. **Store Obstacles**
   - Insert all obstacle coordinates into a `set<pair<int,int>>` for O(log n) lookup.

2. **Directions**
   - Use a direction array:

   - Turning:
     - Right → `(dir + 1) % 4`
     - Left  → `(dir + 3) % 4`

3. **Process Commands**
   - If command is:
     - `-1` → turn right
     - `-2` → turn left
     - `k > 0` → move forward `k` steps

4. **Step-by-Step**
   - Move one unit at a time
   - Before moving, check if next position is an obstacle
   - If blocked → stop current command

5. **Track Maximum Distance**
   - After every successful move:

   - Update maximum distance

---

**Simulation**

Example:

commands = [4, -1, 3]
obstacles = []

Steps:
- Start at (0,0), facing North
- Move 4 → (0,4)
- Turn right → facing East
- Move 3 → (3,4)

Max distance:
3^2 + 4^2 = 9 + 16 = 25

_Explanation source: [original post](https://leetcode.com/problems/walking-robot-simulation/solutions/7789981/)_

```java
import java.util.*;

public class Solution0874_WalkingRobotSimulation_Approach2 {
    public int robotSim(int[] commands, int[][] obstacles) {
        // Store obstacles
        Set<String> blocked = new HashSet<>();
        for (int[] o : obstacles) {
            blocked.add(o[0] + "," + o[1]);
        }

        // Directions: North, East, South, West
        int[][] directions = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0}
        };

        int x = 0, y = 0;
        int dir = 0; // initially facing North
        int maxDist = 0;

        for (int cmd : commands) {
            if (cmd == -1) {
                dir = (dir + 1) % 4; // turn right
            } 
            else if (cmd == -2) {
                dir = (dir + 3) % 4; // turn left
            } 
            else {
                while (cmd-- > 0) {
                    int nx = x + directions[dir][0];
                    int ny = y + directions[dir][1];

                    // check obstacle
                    if (blocked.contains(nx + "," + ny)) break;

                    x = nx;
                    y = ny;

                    maxDist = Math.max(maxDist, x * x + y * y);
                }
            }
        }

        return maxDist;
    }
}
```

### 💡 Approach 3: easy solution and well explained | Simulation | video solution availalbe — [`Solution0874_WalkingRobotSimulation_Approach3.java`](./Solution0874_WalkingRobotSimulation_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. store the obstacles in a set for faster checking
2. encode the directions 0 for north, 1 for east, 2 for south and 3 for west
3. simulate all the steps one by one
4. find the next coordinates, if obstacle then stop else move
5. compute dist = x^2+y^2 at every point and compare with ans
6. return ans

_Explanation source: [original post](https://leetcode.com/problems/walking-robot-simulation/solutions/7789909/)_

```java
import java.util.*;

public class Solution0874_WalkingRobotSimulation_Approach3 {
    public int robotSim(int[] commands, int[][] obstacles) {
        // store obstacles
        Set<Long> st = new HashSet<>();

        for (int[] o : obstacles) {
            long key = (((long)o[0]) << 32) | (o[1] & 0xffffffffL);
            st.add(key);
        }

        int[][] dir = {
            {0,1}, {1,0}, {0,-1}, {-1,0}
        };

        int d = 0; // North
        int x = 0, y = 0;
        int ans = 0;

        for (int cmd : commands) {
            if (cmd == -1) {
                d = (d + 1) % 4;
            } 
            else if (cmd == -2) {
                d = (d + 3) % 4;
            } 
            else {
                for (int i = 0; i < cmd; i++) {
                    int nx = x + dir[d][0];
                    int ny = y + dir[d][1];

                    long key = (((long)nx) << 32) | (ny & 0xffffffffL);

                    if (st.contains(key)) break;

                    x = nx;
                    y = ny;

                    ans = Math.max(ans, x*x + y*y);
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0874_WalkingRobotSimulation_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0874_walking_robot_simulation/java/Solution0874_WalkingRobotSimulation_Approach1Test.java)
- [`Solution0874_WalkingRobotSimulation_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0874_walking_robot_simulation/java/Solution0874_WalkingRobotSimulation_Approach2Test.java)
- [`Solution0874_WalkingRobotSimulation_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0874_walking_robot_simulation/java/Solution0874_WalkingRobotSimulation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
