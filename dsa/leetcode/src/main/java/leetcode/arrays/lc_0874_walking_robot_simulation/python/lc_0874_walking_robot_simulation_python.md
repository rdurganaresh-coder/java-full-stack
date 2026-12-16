[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #874 — Walking Robot Simulation (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0874_WalkingRobotSimulation_Approach1_test.py`](../../../../../../test/python/arrays/lc_0874_walking_robot_simulation/Solution0874_WalkingRobotSimulation_Approach1_test.py) · [`Solution0874_WalkingRobotSimulation_Approach2_test.py`](../../../../../../test/python/arrays/lc_0874_walking_robot_simulation/Solution0874_WalkingRobotSimulation_Approach2_test.py) · [`Solution0874_WalkingRobotSimulation_Approach3_test.py`](../../../../../../test/python/arrays/lc_0874_walking_robot_simulation/Solution0874_WalkingRobotSimulation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0874_WalkingRobotSimulation_Approach1.py`](./Solution0874_WalkingRobotSimulation_Approach1.py)

```python
class Solution0874_WalkingRobotSimulation_Approach1:
    def __init__(self):
        self.HASH_MULTIPLIER = (
            60013  # Slightly larger than 2 * max coordinate value
        )

    def robotSim(self, commands: List[int], obstacles: List[List[int]]) -> int:
        # Store obstacles in an set for efficient lookup
        obstacle_set = {self._hash_coordinates(x, y) for x, y in obstacles}

        # Define direction vectors: North, East, South, West
        directions = [(0, 1), (1, 0), (0, -1), (-1, 0)]

        x, y = 0, 0
        max_distance_squared = 0
        current_direction = 0  # 0: North, 1: East, 2: South, 3: West

        for command in commands:
            if command == -1:  # Turn right
                current_direction = (current_direction + 1) % 4
                continue

            if command == -2:  # Turn left
                current_direction = (current_direction + 3) % 4
                continue

            # Move forward
            dx, dy = directions[current_direction]
            for _ in range(command):
                next_x, next_y = x + dx, y + dy
                if self._hash_coordinates(next_x, next_y) in obstacle_set:
                    break
                x, y = next_x, next_y

            max_distance_squared = max(max_distance_squared, x * x + y * y)

        return max_distance_squared

    # Hash function to convert (x, y) coordinates to a unique integer value
    def _hash_coordinates(self, x: int, y: int) -> int:
        return x + self.HASH_MULTIPLIER * y
```

### 🐍 Python 2: Using Hash and Index || Simple Simulation || Beginner Friendly — [`Solution0874_WalkingRobotSimulation_Approach2.py`](./Solution0874_WalkingRobotSimulation_Approach2.py)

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

```python
class Solution0874_WalkingRobotSimulation_Approach2:
    def robotSim(self, commands, obstacles):
        # Store obstacles
        blocked = set()
        for o in obstacles:
            blocked.add((o[0], o[1]))

        # Directions: North, East, South, West
        directions = [
            (0, 1), (1, 0), (0, -1), (-1, 0)
        ]

        x, y = 0, 0
        dir = 0  # initially facing North
        maxDist = 0

        for cmd in commands:
            if cmd == -1:
                dir = (dir + 1) % 4  # turn right
            elif cmd == -2:
                dir = (dir + 3) % 4  # turn left
            else:
                while cmd > 0:
                    nx = x + directions[dir][0]
                    ny = y + directions[dir][1]

                    # check obstacle
                    if (nx, ny) in blocked:
                        break

                    x = nx
                    y = ny

                    maxDist = max(maxDist, x * x + y * y)
                    cmd -= 1

        return maxDist
```

### 🐍 Python 3: Hashset using PMR|3ms Beats 99.47% — [`Solution0874_WalkingRobotSimulation_Approach3.py`](./Solution0874_WalkingRobotSimulation_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before, old solutions can be confer [ref](https://leetcode.com/problems/walking-robot-simulation/solutions/5734170/tables-of-set-binary-search-vs-unordered-m36o/)

Modify the solution using `unordered_set`, but consider the PMR (Polymorphic Memory Resource), use pool as `std::pmr::unsynchronized_pool_resource` which can really speed up massively.

Simulate robot movement step-by-step while using a hash set for O(1) obstacle collision detection.

Add a Python code
**Approach**

<!-- Describe your approach to solving the problem. -->
1. The solution is targeting for small moves, since `move<=9`. `pmr::unordered_set` is suitable for this task.  Using `unsigned`  for some variables can solve the problem for INT overflowing.
2. Using `(x<<16)+y` as the key for the hashset `obSet` which is a way to use `unordered_set<unsigned>`
3. Switch-case is more readable than nested if-else if statement.
On the other hand, switch-case is usually converted to a table by the compiler, which is very fast. The misprediction for conditional branches will cause a penalty.
4. the bitwise and `&3` has the same effect as `%4`.
5. Python has the better hashmap than C++. So provide one Python code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(|obstacles|+|commands|)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|obstacles|)$
**Code|C++ 3ms**

**Python |19ms Beats 99.85%**

_Explanation source: [original post](https://leetcode.com/problems/walking-robot-simulation/solutions/7789910/)_

```python
class Solution0874_WalkingRobotSimulation_Approach3:
    def robotSim(self, commands: List[int], obstacles: List[List[int]]) -> int:
        obSet=set()
        for (x, y) in obstacles:
            obSet.add((x, y))
        dir=[(0, 1), (-1, 0), (0, -1), (1, 0)]
        x, y,dx, dy, face, maxD2=0, 0, 0,1, 0, 0
        for  c in commands:
            if c==-2:
                face=(face+1)&3
                dx=dir[face][0]
                dy=dir[face][1]
            elif c==-1:
                face=(face+3)&3
                dx=dir[face][0]
                dy=dir[face][1]
            else:
                for i in range(c):
                    x+=dx
                    y+=dy
                    if (x, y) in obSet:
                        x-=dx
                        y-=dy
                        break
                maxD2=max(maxD2, x*x+y*y)
        return maxD2
```
