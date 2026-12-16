[← Back to Stacks & Queues](../../README.md)

# 🧩 #2751 — Robot Collisions (Python)

## 📖 Problem Statement

There are `n` **1-indexed** robots, each having a position on a line, health, and movement direction.

You are given **0-indexed** integer arrays `positions`, `healths`, and a string `directions` (`directions[i]` is either **'L'** for **left** or **'R'** for **right**). All integers in `positions` are **unique**.

All robots start moving on the line**simultaneously** at the **same speed** in their given directions. If two robots ever share the same position while moving, they will **collide**.

If two robots collide, the robot with **lower health** is **removed** from the line, and the health of the other robot **decreases** **by one**. The surviving robot continues in the **same** direction it was going. If both robots have the **same** health, they are both**** removed from the line.

Your task is to determine the **health** of the robots that survive the collisions, in the same **order** that the robots were given,**** i.e. final health of robot 1 (if survived), final health of robot 2 (if survived), and so on. If there are no survivors, return an empty array.

Return _an array containing the health of the remaining robots (in the order they were given in the input), after no further collisions can occur._

**Note:** The positions may be unsorted.

**Example 1:**

![](../java/images/lc_2751_robot_collisions_img1.png)
    
    
    **Input:** positions = [5,4,3,2,1], healths = [2,17,9,15,10], directions = "RRRRR"
    **Output:** [2,17,9,15,10]
    **Explanation:** No collision occurs in this example, since all robots are moving in the same direction. So, the health of the robots in order from the first robot is returned, [2, 17, 9, 15, 10].
    

**Example 2:**

![](../java/images/lc_2751_robot_collisions_img2.png)
    
    
    **Input:** positions = [3,5,2,6], healths = [10,10,15,12], directions = "RLRL"
    **Output:** [14]
    **Explanation:** There are 2 collisions in this example. Firstly, robot 1 and robot 2 will collide, and since both have the same health, they will be removed from the line. Next, robot 3 and robot 4 will collide and since robot 4's health is smaller, it gets removed, and robot 3's health becomes 15 - 1 = 14. Only robot 3 remains, so we return [14].
    

**Example 3:**

![](../java/images/lc_2751_robot_collisions_img3.png)
    
    
    **Input:** positions = [1,2,5,6], healths = [10,10,11,11], directions = "RLRL"
    **Output:** []
    **Explanation:** Robot 1 and robot 2 will collide and since both have the same health, they are both removed. Robot 3 and 4 will collide and since both have the same health, they are both removed. So, we return an empty array, [].

**Constraints:**

  * `1 <= positions.length == healths.length == directions.length == n <= 10^5`
  * `1 <= positions[i], healths[i] <= 10^9`
  * `directions[i] == 'L'` or `directions[i] == 'R'`
  * All values in `positions` are distinct

---

## 🐍 Python Solutions

**Python tests:** [`Solution2751_RobotCollisions_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2751_robot_collisions/Solution2751_RobotCollisions_Approach1_test.py) · [`Solution2751_RobotCollisions_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2751_robot_collisions/Solution2751_RobotCollisions_Approach2_test.py) · [`Solution2751_RobotCollisions_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2751_robot_collisions/Solution2751_RobotCollisions_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2751_RobotCollisions_Approach1.py`](./Solution2751_RobotCollisions_Approach1.py)

```python
class Solution2751_RobotCollisions_Approach1:
    def survivedRobotsHealths(
        self, positions: List[int], healths: List[int], directions: str
    ) -> List[int]:
        n = len(positions)
        indices = list(range(n))
        result = []
        stack = deque()

        # Sort indices based on their positions
        indices.sort(key=lambda x: positions[x])

        for current_index in indices:
            # Add right-moving robots to the stack
            if directions[current_index] == "R":
                stack.append(current_index)
            else:
                while stack and healths[current_index] > 0:
                    # Pop the top robot from the stack for collision check
                    top_index = stack.pop()

                    if healths[top_index] > healths[current_index]:
                        # Top robot survives, current robot is destroyed
                        healths[top_index] -= 1
                        healths[current_index] = 0
                        stack.append(top_index)
                    elif healths[top_index] < healths[current_index]:
                        # Current robot survives, top robot is destroyed
                        healths[current_index] -= 1
                        healths[top_index] = 0
                    else:
                        # Both robots are destroyed
                        healths[current_index] = 0
                        healths[top_index] = 0

        # Collect surviving robots
        for index in range(n):
            if healths[index] > 0:
                result.append(healths[index])

        return result
```

### 🐍 Python 2: 🔥 AOT BEATS 100% | VIDEO | SEE IT IN ACTION 🔥 — [`Solution2751_RobotCollisions_Approach2.py`](./Solution2751_RobotCollisions_Approach2.py)

#### 📝 Explanation

<!-- Site -->
**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions) 👇🔗**

>[Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions) 👇🔗

[](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)

- [potd/2751-robot-collisions](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions) 👈🔗

---

---

**⚔️ [Attack on Titan Analogy](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

>[Tap the title to understand quickly]() 👆

> Skip if not interested!

**Titan Clash Simulation 🪽**

<details>
<summary> 👈 Tap to open </summary>

<br>

Inside the walls, scouts are moving in two directions.

Whenever two scouts moving in opposite directions meet...

> They **fight** ⚔️

Rules:

Now imagine this:

- Scouts moving **right** are waiting for enemies ahead
- Scouts moving **left** arrive and fight them

Commander **Erwin** realizes something crucial:

> The **closest right-moving scout** will fight first.

So instead of checking all scouts...

We just track:

When a left scout arrives:

Exactly what the algorithm does.

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

>Tap the title to understand quickly 👆

We are given:

Each robot moves:

Collision rules:

Goal:

---

**[Key Insight]()**

Important observation:

So we:

Then simulate using stack:

When we see:

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

| Signal | Technique |
|---|---|
opposite directions | stack simulation
closest collision first | LIFO stack
chain collisions | while loop
position-based logic | sorting

Pattern → **Stack Simulation + Sorting**

---

**[Example + Idea](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

Input

---

**Step 1 — sort by position**

---

**Step 2 — process**

**Robot 2 → R (15)**

---

**Robot 0 → R (10)**

---

**Robot 1 → L (10)**

Fight with top (robot 0)

---

**Robot 3 → L (12)**

Fight with robot 2 (15)

---

**Final survivors**

Answer

---

**[Why Stack Works](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

Naive idea:

Better idea:

Stack ensures:

Each robot:

So total:

(+ sorting → O(n log n))

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

>Tap the title to understand quickly 👆

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

| Metric | Value |
|------|------|
| Time | **O(n log n)** |
| Space | **O(n)** |

Breakdown

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/2751-robot-collisions)**

Core idea

Key rule

Pattern name

---

|---|
|  |

_Explanation source: [original post](https://leetcode.com/problems/robot-collisions/solutions/7734588/)_

```python
class Solution2751_RobotCollisions_Approach2:
    def survivedRobotsHealths(self, positions, healths, directions):

        n = len(positions)
        order = sorted(range(n), key=lambda i: positions[i])

        h = healths[:]
        alive = [True]*n
        stack = []

        for idx in order:

            if directions[idx] == 'R':
                stack.append(idx)

            else:
                while stack:

                    top = stack[-1]

                    if h[top] < h[idx]:
                        alive[top] = False
                        stack.pop()
                        h[idx] -= 1

                    elif h[top] > h[idx]:
                        alive[idx] = False
                        h[top] -= 1
                        break

                    else:
                        alive[top] = False
                        alive[idx] = False
                        stack.pop()
                        break

        return [h[i] for i in range(n) if alive[i]]
```

### 🐍 Python 3: Begineer Friendly ✨ | Easy Explanation | With Dry Run  — [`Solution2751_RobotCollisions_Approach3.py`](./Solution2751_RobotCollisions_Approach3.py)

#### 📝 Explanation

**Intuition**

... Only `R` meeting `L` causes a collision - `LL`, `RR`, and `LR` (moving apart) never collide.
... Process robots in order of position so collisions happen naturally from left to right.
... A stack is perfect here: push `R` robots in, and when an `L` robot arrives, it fights the top of the stack.
... Original order must be preserved at the end, so track each robot's original index throughout.

---

**Approach**

**Step 1: Sort by position**
Create an index array `order` sorted by position. This lets us process robots in physical order without touching the original arrays.

**Step 2: Simulate collisions with a stack**
The stack stores original indices of surviving `R` robots. For each robot in position order:

If `L` robot survives all fights, push its index too.

**Step 3: Restore original order**
Remaining indices in stack are survivors. Sort them by original index and collect their healths.

---

**Dry Run**

**index 2 (R):** push

**index 0 (R):** push

**index 1 (L):** fight begins, health=10

**index 3 (L):** fight begins, health=12

**Survivors:** stack = [2], sort by index --> [2]
result = [healths[2]] = [14]

**Answer = [14] ✓**

---

**Complexity**

- Time complexity: $$O(n \log n)$$ ... sorting dominates; each robot is pushed and popped at most once so the collision loop is $$O(n)$$ total.

- Space complexity: $$O(n)$$ ... stack and order array each hold at most `n` entries.

---

_Explanation source: [original post](https://leetcode.com/problems/robot-collisions/solutions/7734648/)_

```python
# Added using AI
class Solution2751_RobotCollisions_Approach3:
    def survivedRobotsHealths(self, positions, healths, directions):
        n = len(positions)
        order = sorted(range(n), key=lambda i: positions[i])
        dead = [False] * n
        st = []

        for i in order:
            if directions[i] == 'R':
                st.append(i)
            else:
                while st and directions[st[-1]] == 'R':
                    top = st[-1]
                    if healths[top] > healths[i]:
                        healths[top] -= 1
                        dead[i] = True
                        break
                    elif healths[top] < healths[i]:
                        healths[i] -= 1
                        dead[top] = True
                        st.pop()
                    else:
                        dead[i] = dead[top] = True
                        st.pop()
                        break
                if not dead[i]:
                    st.append(i)

        return [healths[i] for i in range(n) if not dead[i]]
```
