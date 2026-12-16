[← Back to Design & Data Structures](../../README.md)

# 🧩 #2069 — Walking Robot Simulation II (Python)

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

![example-1](../java/images/lc_2069_walking_robot_simulation_ii_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution2069_WalkingRobotSimulationIi_Approach1_test.py`](../../../../../../test/python/design/lc_2069_walking_robot_simulation_ii/Solution2069_WalkingRobotSimulationIi_Approach1_test.py) · [`Solution2069_WalkingRobotSimulationIi_Approach2_test.py`](../../../../../../test/python/design/lc_2069_walking_robot_simulation_ii/Solution2069_WalkingRobotSimulationIi_Approach2_test.py) · [`Solution2069_WalkingRobotSimulationIi_Approach3_test.py`](../../../../../../test/python/design/lc_2069_walking_robot_simulation_ii/Solution2069_WalkingRobotSimulationIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2069_WalkingRobotSimulationIi_Approach1.py`](./Solution2069_WalkingRobotSimulationIi_Approach1.py)

```python
class Robot:

    TO_DIR = {
        0: "East",
        1: "North",
        2: "West",
        3: "South",
    }

    def __init__(self, width: int, height: int):
        self.moved = False
        self.idx = 0
        self.pos = list()
        self.dirs = list()

        pos_, dirs_ = self.pos, self.dirs

        for i in range(width):
            pos_.append((i, 0))
            dirs_.append(0)
        for i in range(1, height):
            pos_.append((width - 1, i))
            dirs_.append(1)
        for i in range(width - 2, -1, -1):
            pos_.append((i, height - 1))
            dirs_.append(2)
        for i in range(height - 2, 0, -1):
            pos_.append((0, i))
            dirs_.append(3)

        dirs_[0] = 3

    def step(self, num: int) -> None:
        self.moved = True
        self.idx = (self.idx + num) % len(self.pos)

    def getPos(self) -> List[int]:
        return list(self.pos[self.idx])

    def getDir(self) -> str:
        if not self.moved:
            return "East"
        return Robot.TO_DIR[self.dirs[self.idx]]
```

### 🐍 Python 2: Efficient & Begineer Friendly ✨| With Dry Run  — [`Solution2069_WalkingRobotSimulationIi_Approach2.py`](./Solution2069_WalkingRobotSimulationIi_Approach2.py)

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

```python
# Added using AI
class Robot:
    def __init__(self, width: int, height: int):
        self.x = 0
        self.y = 0
        self.dir = "East"
        self.width = width
        self.height = height

    def step(self, num: int) -> None:
        perim = 2 * (self.width - 1) + 2 * (self.height - 1)
        num %= perim
        if num == 0:
            num = perim

        while num > 0:
            if self.dir == "East":
                maxX = min(self.x + num, self.width - 1)
                rem  = num - (maxX - self.x)
                num  = rem
                if rem == 0: self.x = maxX
                else:        self.x = maxX; self.dir = "North"
            elif self.dir == "West":
                minX = max(self.x - num, 0)
                rem  = num - (self.x - minX)
                num  = rem
                if rem == 0: self.x = minX
                else:        self.x = minX; self.dir = "South"
            elif self.dir == "North":
                maxY = min(self.y + num, self.height - 1)
                rem  = num - (maxY - self.y)
                num  = rem
                if rem == 0: self.y = maxY
                else:        self.y = maxY; self.dir = "West"
            elif self.dir == "South":
                minY = max(self.y - num, 0)
                rem  = num - (self.y - minY)
                num  = rem
                if rem == 0: self.y = minY
                else:        self.y = minY; self.dir = "East"

    def getPos(self): return [self.x, self.y]
    def getDir(self): return self.dir
```

### 🐍 Python 3: Easy and simple O(1) solution | Using simulation and Optimizations | Video solution available — [`Solution2069_WalkingRobotSimulationIi_Approach3.py`](./Solution2069_WalkingRobotSimulationIi_Approach3.py)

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

```python
class Robot:

    def __init__(self, width: int, height: int):
        self.w = width
        self.h = height
        self.x = 0
        self.y = 0
        self.dir = 0  # 0=East, 1=North, 2=West, 3=South
        self.per = 2 * (self.w + self.h) - 4

    def step(self, num: int) -> None:
        if self.per == 0:
            return

        num %= self.per

        # special case: full cycle
        if num == 0:
            if self.x == 0 and self.y == 0:
                self.dir = 3  # South
            return

        while num > 0:
            if self.dir == 0:  # East
                move = min(num, self.w - 1 - self.x)
                self.x += move
                num -= move
                if num > 0:
                    self.dir = 1

            elif self.dir == 1:  # North
                move = min(num, self.h - 1 - self.y)
                self.y += move
                num -= move
                if num > 0:
                    self.dir = 2

            elif self.dir == 2:  # West
                move = min(num, self.x)
                self.x -= move
                num -= move
                if num > 0:
                    self.dir = 3

            else:  # South
                move = min(num, self.y)
                self.y -= move
                num -= move
                if num > 0:
                    self.dir = 0

    def getPos(self) -> List[int]:
        return [self.x, self.y]

    def getDir(self) -> str:
        if self.dir == 0:
            return "East"
        elif self.dir == 1:
            return "North"
        elif self.dir == 2:
            return "West"
        else:
            return "South"      


# Your Robot object will be instantiated and called as such:
# obj = Robot(width, height)
# obj.step(num)
# param_2 = obj.getPos()
# param_3 = obj.getDir()
```
