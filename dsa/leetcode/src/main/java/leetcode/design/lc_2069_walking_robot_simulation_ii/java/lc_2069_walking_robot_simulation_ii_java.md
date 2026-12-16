<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2069 — Walking Robot Simulation II

### *Design & Data Structures · Design, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2069** | 🟡 Medium | Design, Simulation | [`Solution2069_WalkingRobotSimulationIi_Approach1.java`](./Solution2069_WalkingRobotSimulationIi_Approach1.java) · [`Solution2069_WalkingRobotSimulationIi_Approach2.java`](./Solution2069_WalkingRobotSimulationIi_Approach2.java) · [`Solution2069_WalkingRobotSimulationIi_Approach3.java`](./Solution2069_WalkingRobotSimulationIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/walking-robot-simulation-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A `width x height` grid is on an XY-plane with the **bottom-left** cell at `(0, 0)` and the **top-right** cell at `(width - 1, height - 1)`. The grid is aligned with the four cardinal directions (`"North"`, `"East"`, `"South"`, and `"West"`). A robot is **initially** at cell `(0, 0)` facing direction `"East"`.

The robot can be instructed to move for a specific number of **steps**. For each step, it does the following.

  1. Attempts to move **forward one** cell in the direction it is facing.
  2. If the cell the robot is **moving to** is **out of bounds** , the robot instead **turns** 90 degrees **counterclockwise** and retries the step.



After the robot finishes moving the number of steps required, it stops and awaits the next instruction.

Implement the `Robot` class:

  * `Robot(int width, int height)` Initializes the `width x height` grid with the robot at `(0, 0)` facing `"East"`.
  * `void step(int num)` Instructs the robot to move forward `num` steps.
  * `int[] getPos()` Returns the current cell the robot is at, as an array of length 2, `[x, y]`.
  * `String getDir()` Returns the current direction of the robot, `"North"`, `"East"`, `"South"`, or `"West"`.



**Example 1:**

![example-1](./images/lc_2069_walking_robot_simulation_ii_img1.png)
    
    
    **Input**
    ["Robot", "step", "step", "getPos", "getDir", "step", "step", "step", "getPos", "getDir"]
    [[6, 3], [2], [2], [], [], [2], [1], [4], [], []]
    **Output**
    [null, null, null, [4, 0], "East", null, null, null, [1, 2], "West"]
    
    **Explanation**
    Robot robot = new Robot(6, 3); // Initialize the grid and the robot at (0, 0) facing East.
    robot.step(2);  // It moves two steps East to (2, 0), and faces East.
    robot.step(2);  // It moves two steps East to (4, 0), and faces East.
    robot.getPos(); // return [4, 0]
    robot.getDir(); // return "East"
    robot.step(2);  // It moves one step East to (5, 0), and faces East.
                    // Moving the next step East would be out of bounds, so it turns and faces North.
                    // Then, it moves one step North to (5, 1), and faces North.
    robot.step(1);  // It moves one step North to (5, 2), and faces **North** (not West).
    robot.step(4);  // Moving the next step North would be out of bounds, so it turns and faces West.
                    // Then, it moves four steps West to (1, 2), and faces West.
    robot.getPos(); // return [1, 2]
    robot.getDir(); // return "West"
    
    

**Constraints:**

  * `2 <= width, height <= 100`
  * `1 <= num <= 10^5`
  * At most `10^4` calls **in total** will be made to `step`, `getPos`, and `getDir`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2069_WalkingRobotSimulationIi_Approach1.java`](./Solution2069_WalkingRobotSimulationIi_Approach1.java)

```java
import java.util.*;

public class Solution2069_WalkingRobotSimulationIi_Approach1 {
    class Robot {
    
        private boolean moved = false;
        private int idx = 0;
        private List<int[]> pos = new ArrayList<>();
        private List<Integer> dir = new ArrayList<>();
        private Map<Integer, String> toDir = new HashMap<>();
    
        public Robot(int width, int height) {
            toDir.put(0, "East");
            toDir.put(1, "North");
            toDir.put(2, "West");
            toDir.put(3, "South");
    
            for (int i = 0; i < width; ++i) {
                pos.add(new int[] { i, 0 });
                dir.add(0);
            }
            for (int i = 1; i < height; ++i) {
                pos.add(new int[] { width - 1, i });
                dir.add(1);
            }
            for (int i = width - 2; i >= 0; --i) {
                pos.add(new int[] { i, height - 1 });
                dir.add(2);
            }
            for (int i = height - 2; i > 0; --i) {
                pos.add(new int[] { 0, i });
                dir.add(3);
            }
            dir.set(0, 3);
        }
    
        public void step(int num) {
            moved = true;
            idx = (idx + num) % pos.size();
        }
    
        public int[] getPos() {
            return pos.get(idx);
        }
    
        public String getDir() {
            if (!moved) {
                return "East";
            }
            return toDir.get(dir.get(idx));
        }
    }
}
```

### 💡 Approach 2: Efficient & Begineer Friendly ✨| With Dry Run  — [`Solution2069_WalkingRobotSimulationIi_Approach2.java`](./Solution2069_WalkingRobotSimulationIi_Approach2.java)

#### 📝 Explanation

**Intuition**

* **Perimeter Cycle:** The robot only travels the outer grid boundary. One full lap length is `2 * (width - 1) + 2 * (height - 1)`.
* **Modulo Optimization:** Because `num` can be up to $10^5$, moving step-by-step causes a TLE. We skip redundant laps by reducing steps with `num %= perimeter`.
    * **⚠️ The `num == 0` Trap:** A remainder of `0` means the robot lands exactly where it started. However, a robot that *never moved* faces **East**, but a robot that *completed a lap* faces **South**. If `num == 0` (and `orig > 0`), we must force `num = perimeter` to make it walk exactly one lap so the final direction correctly updates.
* **Segment Jumping:** Instead of moving cell-by-cell, we calculate how far the robot can go before hitting a corner, subtract that entire distance from `num`, update coordinates, and turn.
* **Efficiency:** Because we jump whole line segments, the loop runs at most 4 times (once per grid side) per `step()` call.
---

**Approach**

**Step 1: Reduce num**
→  Compute `perim = 2*(width-1) + 2*(height-1)`.
→  Take `num %= perim`.
→  If result is `0`, reset to `perim` — robot must complete exactly one full loop.

**Step 2: Jump in current direction**
→  For `East`: max steps = `width-1-x`. Jump to `min(x+num, width-1)`.
→  For `North`: max steps = `height-1-y`. Jump to `min(y+num, height-1)`.
→  For `West`: max steps = `x`. Jump to `max(x-num, 0)`.
→  For `South`: max steps = `y`. Jump to `max(y-num, 0)`.

**Step 3: Compute remainder**
→  `rem = num - steps_actually_taken`.
→  If `rem == 0`, robot stops here, done.
→  If `rem > 0`, robot hit a corner — turn and continue.

**Step 4: Turn at corners**
→  East hits top-right -> turn North.
→  North hits top-left -> turn West.
→  West hits bottom-left -> turn South.
→  South hits bottom-right -> turn East.

---

**Dry Run**

**step(9):**

**Iteration 1 (dir=East, x=0, y=0):**

**Iteration 2 (dir=North, x=3, y=0):**

**Iteration 3 (dir=West, x=3, y=2):**

**Iteration 4 (dir=South, x=0, y=2):**

---

**Complexity**

- Time complexity: $$O(1)$$ per `step()` call →  after modulo, while loop runs at most 4 times (one per side).

- Space complexity: $$O(1)$$ →  only fixed variables stored, no extra data structures.

---

_Explanation source: [original post](https://leetcode.com/problems/walking-robot-simulation-ii/solutions/7803272/)_

```java
import java.util.*;

public class Solution2069_WalkingRobotSimulationIi_Approach2 {
    // Added using AI
    class Robot {
        int x, y, width, height;
        String dir;
    
        public Robot(int width, int height) {
            this.x = 0; this.y = 0;
            this.dir = "East" ;
            this.width = width; this.height = height;
        }
    
        public void step(int num) {
            int perim = 2 * (width - 1) + 2 * (height - 1);
            num %= perim;
            if (num == 0) num = perim;
    
            while (num > 0) {
                int nx = x, ny = y;
                if (dir.equals("East")) {
                    int maxX = Math.min(x + num, width - 1);
                    int rem  = num - (maxX - x) ;
                    num = rem;
                    if (rem == 0) x = maxX;
                    else          { x = maxX; dir = "North"; }
                } else if (dir.equals("West")) {
                    int minX = Math.max(x - num, 0);
                    int rem  = num - (x - minX) ;
                    num = rem;
                    if (rem == 0) x = minX;
                    else          { x = minX; dir = "South"; }
                } else if (dir.equals("North")) {
                    int maxY = Math.min(y + num, height - 1);
                    int rem  = num - (maxY - y) ;
                    num = rem;
                    if (rem == 0) y = maxY;
                    else          { y = maxY; dir = "West"; }
                } else if (dir.equals("South")) {
                    int minY = Math.max(y - num, 0);
                    int rem  = num - (y - minY) ;
                    num = rem;
                    if (rem == 0) y = minY;
                    else          { y = minY; dir = "East"; }
                }
            }
        }
    
        public int[] getPos() { return new int[]{x, y}; }
        public String getDir() { return dir; }
    }
}
```

### 💡 Approach 3: Easy and simple O(1) solution | Using simulation and Optimizations | Video solution available — [`Solution2069_WalkingRobotSimulationIi_Approach3.java`](./Solution2069_WalkingRobotSimulationIi_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. find the perimeter or the number of steps to complete one loop
2. if the number of steps, nums >= perimeter than avoid simulating the loops
num = num % per
3. then direction is changed at edges only and instead of simulating each step simulate edge wise
4. find the steps you can take in the respective direction without going out of the boundary
5. take those steps, if still steps left change the direction and take the rest steps

_Explanation source: [original post](https://leetcode.com/problems/walking-robot-simulation-ii/solutions/7801029/)_

```java
import java.util.*;

public class Solution2069_WalkingRobotSimulationIi_Approach3 {
    class Robot {
    
        int w, h;
        int x, y;
        int dir; // 0=East, 1=North, 2=West, 3=South
        int per;
    
        public Robot(int width, int height) {
            this.w = width;
            this.h = height;
            this.x = 0;
            this.y = 0;
            this.dir = 0; // initially East
            this.per = 2 * (w + h) - 4;
        }
        
        public void step(int num) {
            if (per == 0) return;
    
            num %= per;
    
            // special case: full cycle
            if (num == 0) {
                if (x == 0 && y == 0) {
                    dir = 3; // South
                }
                return;
            }
    
            while (num > 0) {
                if (dir == 0) { // East
                    int move = Math.min(num, w - 1 - x);
                    x += move;
                    num -= move;
                    if (num > 0) dir = 1;
                } 
                else if (dir == 1) { // North
                    int move = Math.min(num, h - 1 - y);
                    y += move;
                    num -= move;
                    if (num > 0) dir = 2;
                } 
                else if (dir == 2) { // West
                    int move = Math.min(num, x);
                    x -= move;
                    num -= move;
                    if (num > 0) dir = 3;
                } 
                else { // South
                    int move = Math.min(num, y);
                    y -= move;
                    num -= move;
                    if (num > 0) dir = 0;
                }
            }
        }
        
        public int[] getPos() {
            return new int[]{x, y};
        }
        
        public String getDir() {
            if (dir == 0) return "East";
            if (dir == 1) return "North";
            if (dir == 2) return "West";
            return "South";
        }
    }
    
    /**
     * Your Robot object will be instantiated and called as such:
     * Robot obj = new Robot(width, height);
     * obj.step(num);
     * int[] param_2 = obj.getPos();
     * String param_3 = obj.getDir();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2069_WalkingRobotSimulationIi_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_2069_walking_robot_simulation_ii/java/Solution2069_WalkingRobotSimulationIi_Approach1Test.java)
- [`Solution2069_WalkingRobotSimulationIi_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_2069_walking_robot_simulation_ii/java/Solution2069_WalkingRobotSimulationIi_Approach2Test.java)
- [`Solution2069_WalkingRobotSimulationIi_Approach3Test.java`](../../../../../../test/java/leetcode/design/lc_2069_walking_robot_simulation_ii/java/Solution2069_WalkingRobotSimulationIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
