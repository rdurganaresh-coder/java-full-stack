[← Back to Stacks & Queues](../../README.md)

# 🧩 #2211 — Count Collisions on a Road (Python)

## 📖 Problem Statement

There are `n` cars on an infinitely long road. The cars are numbered from `0` to `n - 1` from left to right and each car is present at a **unique** point.

You are given a **0-indexed** string `directions` of length `n`. `directions[i]` can be either `'L'`, `'R'`, or `'S'` denoting whether the `i^th` car is moving towards the **left** , towards the **right** , or **staying** at its current point respectively. Each moving car has the **same speed**.

The number of collisions can be calculated as follows:

  * When two cars moving in **opposite** directions collide with each other, the number of collisions increases by `2`.
  * When a moving car collides with a stationary car, the number of collisions increases by `1`.



After a collision, the cars involved can no longer move and will stay at the point where they collided. Other than that, cars cannot change their state or direction of motion.

Return _the**total number of collisions** that will happen on the road_.

**Example 1:**
    
    
    **Input:** directions = "RLRSLL"
    **Output:** 5
    **Explanation:**
    The collisions that will happen on the road are:
    - Cars 0 and 1 will collide with each other. Since they are moving in opposite directions, the number of collisions becomes 0 + 2 = 2.
    - Cars 2 and 3 will collide with each other. Since car 3 is stationary, the number of collisions becomes 2 + 1 = 3.
    - Cars 3 and 4 will collide with each other. Since car 3 is stationary, the number of collisions becomes 3 + 1 = 4.
    - Cars 4 and 5 will collide with each other. After car 4 collides with car 3, it will stay at the point of collision and get hit by car 5. The number of collisions becomes 4 + 1 = 5.
    Thus, the total number of collisions that will happen on the road is 5. 
    

**Example 2:**
    
    
    **Input:** directions = "LLRR"
    **Output:** 0
    **Explanation:**
    No cars will collide with each other. Thus, the total number of collisions that will happen on the road is 0.

**Constraints:**

  * `1 <= directions.length <= 10^5`
  * `directions[i]` is either `'L'`, `'R'`, or `'S'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2211_CountCollisionsOnARoad_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2211_count_collisions_on_a_road/Solution2211_CountCollisionsOnARoad_Approach1_test.py) · [`Solution2211_CountCollisionsOnARoad_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2211_count_collisions_on_a_road/Solution2211_CountCollisionsOnARoad_Approach2_test.py) · [`Solution2211_CountCollisionsOnARoad_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2211_count_collisions_on_a_road/Solution2211_CountCollisionsOnARoad_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2211_CountCollisionsOnARoad_Approach1.py`](./Solution2211_CountCollisionsOnARoad_Approach1.py)

```python
class Solution2211_CountCollisionsOnARoad_Approach1:
    def countCollisions(self, directions: str) -> int:
        res = 0
        flag = -1

        for c in directions:
            if c == "L":
                if flag >= 0:
                    res += flag + 1
                    flag = 0
            elif c == "S":
                if flag > 0:
                    res += flag
                flag = 0
            else:
                if flag >= 0:
                    flag += 1
                else:
                    flag = 1
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2211_CountCollisionsOnARoad_Approach2.py`](./Solution2211_CountCollisionsOnARoad_Approach2.py)

```python
class Solution2211_CountCollisionsOnARoad_Approach2:
    def countCollisions(self, directions: str) -> int:
        dirs = directions.lstrip("L").rstrip("R")
        return len(dirs) - dirs.count("S")
```

### 🐍 Python 3:  Prefix–Suffix Trimming | Python | with Illustration  — [`Solution2211_CountCollisionsOnARoad_Approach3.py`](./Solution2211_CountCollisionsOnARoad_Approach3.py)

#### 📝 Explanation

Imagine an infinitely long road stretching across a quiet night.
Cars stand in a line from left to right, each pointing **Left (L)**, **Right (R)** or simply **Still (S)**.

All moving cars share the same speed  equal, stubborn, unchanging.

You are asked one question:

**How many collisions will happen before the road becomes completely still?**

And yet… the problem looks more complicated than it actually is.

Let’s break it open softly.

**A Single Insight That Changes Everything**

Not every car will collide.
Not every car is destined for impact.
Some cars are simply *safe* and remains forever untouched.

Which ones?

**1. Cars on the **far left** moving left (`L L L…`)**

These cars walk out of the story.
No one chases them.
They peacefully drift into infinity.

No collision.

**2. Cars on the **far right** moving right (`… R R R`)**

These cars also walk out of the story  but toward the right.

No collision.

These two groups are completely safe.
Untouchable.
Uninteresting.

So we remove them from the picture.

**What remains becomes the battlefield.**

After trimming:

* Any `'R'` is moving **into** something.
* Any `'L'` is moving **into** something.
* Any `'S'` is simply waiting to be struck.

Inside this middle segment:
**every moving car is guaranteed to collide.**

That’s the entire magic.

**Why is this true?**

Because once the safe left-`L` cars and safe right-`R` cars are removed:

* No one can escape left anymore, there’s a blockade.
* No one can escape right anymore, there's another blockade.

The trimmed portion becomes a closed box.
Every moving car hits something inside this box.

So the number of collisions is simply:

>  **Number of moving cars (L + R) inside the collision zone.**

**The Solution in 3 Clean Steps**

**Step 1: Remove all safe L’s from the beginning**

**Step 2: Remove all safe R’s from the end**

**Step 3: Count the moving cars left**

That's all.

No simulation.
No tracking positions.
No stepping through time.

Just pure, beautiful logic.

**Final Code**

Runs in **O(n)**.
Memory? **Constant**.

![New Project 89 \[CA81CEB\].png](https://assets.leetcode.com/users/images/7ac5faab-b5ba-49de-b072-4fb1b4201f2f_1764816701.933005.png)

**Key Insights**

**1. Leading L’s never collide.**

Cars on the far left moving left escape forever.

**2. Trailing R’s never collide.**

Cars on the far right moving right escape forever.

**3. Only the middle segment can have collisions.**

After trimming the safe prefix and suffix, the remaining cars are in a closed zone where no one can escape.

**4. Every moving car in this zone WILL collide.**

Inside this middle segment:

* every `R` hits something
* every `L` hits something
* `S` stays still

So collisions = **count of 'L' + count of 'R'** in the trimmed segment.

**Takeaways**

**Trim the safe edges, then count how many cars are moving  because all of them crash.**

That’s the whole heart of the problem.

_Explanation source: [original post](https://leetcode.com/problems/count-collisions-on-a-road/solutions/7390215/)_

```python
class Solution2211_CountCollisionsOnARoad_Approach3:
    def countCollisions(self, directions: str) -> int:
        directions = directions.lstrip("L")
        directions = directions.rstrip("R")

        return directions.count("R") + directions.count("L")
```
