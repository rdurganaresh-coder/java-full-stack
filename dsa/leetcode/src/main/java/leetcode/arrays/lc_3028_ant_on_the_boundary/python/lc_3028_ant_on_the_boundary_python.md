[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3028 — Ant on the Boundary (Python)

## 📖 Problem Statement

An ant is on a boundary. It sometimes goes **left** and sometimes **right**.

You are given an array of **non-zero** integers `nums`. The ant starts reading `nums` from the first element of it to its end. At each step, it moves according to the value of the current element:

  * If `nums[i] < 0`, it moves **left** by `-nums[i]` units.
  * If `nums[i] > 0`, it moves **right** by `nums[i]` units.



Return _the number of times the ant**returns** to the boundary._

**Notes:**

  * There is an infinite space on both sides of the boundary.
  * We check whether the ant is on the boundary only after it has moved `|nums[i]|` units. In other words, if the ant crosses the boundary during its movement, it does not count.



**Example 1:**
    
    
    **Input:** nums = [2,3,-5]
    **Output:** 1
    **Explanation:** After the first step, the ant is 2 steps to the right of the boundary.
    After the second step, the ant is 5 steps to the right of the boundary.
    After the third step, the ant is on the boundary.
    So the answer is 1.
    

**Example 2:**
    
    
    **Input:** nums = [3,2,-3,-4]
    **Output:** 0
    **Explanation:** After the first step, the ant is 3 steps to the right of the boundary.
    After the second step, the ant is 5 steps to the right of the boundary.
    After the third step, the ant is 2 steps to the right of the boundary.
    After the fourth step, the ant is 2 steps to the left of the boundary.
    The ant never returned to the boundary, so the answer is 0.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-10 <= nums[i] <= 10`
  * `nums[i] != 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3028_AntOnTheBoundary_test.py`](../../../../../../test/python/arrays/lc_3028_ant_on_the_boundary/Solution3028_AntOnTheBoundary_test.py)

### 🐍 Python 1: 😼 Running Sum: Beginner Friendly with Diagram — [`Solution3028_AntOnTheBoundary.py`](./Solution3028_AntOnTheBoundary.py)

#### 📝 Explanation

**Contents**

- [#1 Brute Force](#1-brute-force)
    - [Idea 1](#idea-1)
- [#2 Running Position (Prefix Sum)](#2-running-position-prefix-sum)
- [Follow-up questions](#follow-up-questions)

The ant lives on a number line with the boundary at `0`. Moving right adds to its position, moving left subtracts from it. Here is the ant walking through an example:

So `nums[i]` can be added directly to the position, no matter if it is negative or positive. The ant is on the boundary whenever its position is `0`.

**1 Brute Force**

After step `i`, the ant has moved by `nums[0] + nums[1] + ... + nums[i]`. So for every step, we sum all values up to `i` and check whether the result is `0`.

- **Time Complexity:** $O(n^2)$
- **Space Complexity:** $O(1)$

**Idea 1**

Look at two consecutive steps:

$$
pos_i = nums[0] + \dots + nums[i-1] + nums[i] = pos_{i-1} + nums[i]
$$

Or less formal: For step 2 we need $pos_1 = nums[0]+nums[1]$, for step 3 we need $pos_2 = nums[0] + nums[1] + nums[2]$, which is $pos_2 = pos_1 + nums[2]$.

Everything except `nums[i]` was already calculated in the previous step. Instead of resetting `pos` to `0` every time, we keep it between steps and only add the current value. This running total is called a **prefix sum**, a technique that shows up in many other problems.

This also removes the need for the index `i`, so a for-each loop is enough.

**2 Running Position (Prefix Sum)**

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

**Follow-up questions**

What if crossing the boundary during a move also counted?
<details><summary>Solution</summary>The ant crossed the boundary if its position before and after the move have opposite signs. That is the case exactly when their product is negative. Remember the old position before adding:

A move starting on the boundary ($prev = 0$) leaves it and is not a crossing, so the strict $< 0$ is correct.
</details>

<br><br>

What if there was a boundary at every multiple of `k`?
<details><summary>Solution</summary>The ant stands on a boundary whenever its position is divisible by `k`:

Some languages return a negative remainder for negative positions (e.g. $-7 \bmod 3 = -1$ in Java). This does not matter here, since a remainder of $0$ is always $0$.
</details>

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/ant-on-the-boundary/solutions/8623341/)_

```python
class Solution3028_AntOnTheBoundary:
    def returnToBoundaryCount(self, nums):
        # Intuition: position after step i is the sum of nums[0..i]
        n = len(nums)
        r = 0
        for i in range(n):
            # Recompute position from scratch
            pos = 0
            for j in range(i + 1):
                pos += nums[j]
            if pos == 0:
                r += 1
        return r
```
