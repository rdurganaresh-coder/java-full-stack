[← Back to Dynamic Programming](../../README.md)

# 🧩 #1824 — Minimum Sideway Jumps (Python)

## 📖 Problem Statement

There is a **3 lane road** of length `n` that consists of `n + 1` **points** labeled from `0` to `n`. A frog **starts** at point `0` in the **second** lane**** and wants to jump to point `n`. However, there could be obstacles along the way.

You are given an array `obstacles` of length `n + 1` where each `obstacles[i]` (**ranging from 0 to 3**) describes an obstacle on the lane `obstacles[i]` at point `i`. If `obstacles[i] == 0`, there are no obstacles at point `i`. There will be **at most one** obstacle in the 3 lanes at each point.

  * For example, if `obstacles[2] == 1`, then there is an obstacle on lane 1 at point 2.



The frog can only travel from point `i` to point `i + 1` on the same lane if there is not an obstacle on the lane at point `i + 1`. To avoid obstacles, the frog can also perform a **side jump** to jump to **another** lane (even if they are not adjacent) at the **same** point if there is no obstacle on the new lane.

  * For example, the frog can jump from lane 3 at point 3 to lane 1 at point 3.



Return _the**minimum number of side jumps** the frog needs to reach **any lane** at point n starting from lane `2` at point 0._

**Note:** There will be no obstacles on points `0` and `n`.

**Example 1:**

![](../java/images/lc_1824_minimum_sideway_jumps_img1.png)
    
    
    **Input:** obstacles = [0,1,2,3,0]
    **Output:** 2 
    **Explanation:** The optimal solution is shown by the arrows above. There are 2 side jumps (red arrows).
    Note that the frog can jump over obstacles only when making side jumps (as shown at point 2).
    

**Example 2:**

![](../java/images/lc_1824_minimum_sideway_jumps_img2.png)
    
    
    **Input:** obstacles = [0,1,1,3,3,0]
    **Output:** 0
    **Explanation:** There are no obstacles on lane 2. No side jumps are required.
    

**Example 3:**

![](../java/images/lc_1824_minimum_sideway_jumps_img3.png)
    
    
    **Input:** obstacles = [0,2,1,0,3,0]
    **Output:** 2
    **Explanation:** The optimal solution is shown by the arrows above. There are 2 side jumps.
    

**Constraints:**

  * `obstacles.length == n + 1`
  * `1 <= n <= 5 * 10^5`
  * `0 <= obstacles[i] <= 3`
  * `obstacles[0] == obstacles[n] == 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1824_MinimumSidewayJumps_Approach1_test.py`](../../../../../../test/python/dp/lc_1824_minimum_sideway_jumps/Solution1824_MinimumSidewayJumps_Approach1_test.py) · [`Solution1824_MinimumSidewayJumps_Approach2_test.py`](../../../../../../test/python/dp/lc_1824_minimum_sideway_jumps/Solution1824_MinimumSidewayJumps_Approach2_test.py)

### 🐍 Python 1: Simple Greedy Solution | TC= O(n) | SC = O(1) — [`Solution1824_MinimumSidewayJumps_Approach1.py`](./Solution1824_MinimumSidewayJumps_Approach1.py)

#### 📝 Explanation

**Intuition**

Greedy Approach. Imagine this problem in real life, if you encounter obstacle check other 2 lane and choose the lane with farthest obstacle.
**Approach**

1. Initialization:

    - Start with the frog on lane 2.
    - Initialize res to 0, which keeps track of the number of side jumps.
    - Initialize r to 0, representing the current position in the obstacles array.
2. Traversal of the Obstacles Array:

    - Loop through the obstacles array while r is less than the length of the array.
    - For each position r, check if the next position (r+1) has an obstacle in the current lane (frog).
3. Handling Obstacles:

    - If the next position has an obstacle in the current lane, increment the side jump counter res.
    - Determine the two possible lanes to which the frog can jump (since there are always three lanes and the frog can avoid the current lane with the obstacle).
    - Variables f1 and f2 represent the two possible lanes the frog can jump to.
4. Determine the Best Lane to Jump:

   - Use two pointers, l1 and l2, starting from the current position r, to simulate moving forward in the two possible lanes (f1 and f2).
   - Increment these pointers until either lane encounters an obstacle or reaches the end of the array.
   - Mark o1 and o2 as flags to indicate if an obstacle is found in f1 and f2 lanes, respectively.
   - Continue moving l1 and l2 forward until both flags are set, indicating obstacles in both possible lanes, or until the end of the array.
5. Update Frog Position and Continue:

   - Decide which lane to jump to based on how far each pointer (l1 or l2) could move without encountering an obstacle.
   - Update r to the position just before the obstacle in the chosen lane.
6. Continue Traversal:

   - If there is no obstacle in the next position for the current lane, simply move forward to the next position.
7. Return Result:

   - After traversing the entire obstacles array, return the total number of side jumps (res).
**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-sideway-jumps/solutions/5259986/)_

```python
class Solution1824_MinimumSidewayJumps_Approach1:
    def minSideJumps(self, obstacles: List[int]) -> int:
        frog = 2  # Start in the middle lane
        res = 0  # Initialize the side jump counter
        r = 0  # Start at the first position

        while r < len(obstacles):
            l1, l2 = r, r  # Initialize pointers for two possible lanes

            # Check if the next position has an obstacle in the current lane
            if r + 1 < len(obstacles) and obstacles[r + 1] == frog:
                res += 1  # Increment side jump counter

                # Determine the two possible lanes to jump to
                if frog == 1:
                    f1, f2 = 2, 3
                elif frog == 2:
                    f1, f2 = 1, 3
                else:
                    f1, f2 = 1, 2

                o1 = o2 = False  # Flags for obstacles in the two lanes

                # Move pointers until an obstacle is found in both possible lanes
                while l1 < len(obstacles) and l2 < len(obstacles) and not (o1 and o2):
                    if obstacles[l1] == f1:
                        o1 = True  # Obstacle found in the first possible lane
                    if obstacles[l2] == f2:
                        o2 = True  # Obstacle found in the second possible lane

                    l1 += 1 if not o1 else 0  # Move pointer if no obstacle
                    l2 += 1 if not o2 else 0  # Move pointer if no obstacle

                # Choose the lane that allows moving the farthest
                frog = f1 if l1 > l2 else f2
                r = max(l1 - 1, l2 - 1)  # Update current position to just before obstacle
            else:
                r += 1  # Move to the next position if no obstacle

        return res
```

### 🐍 Python 2: ❌DP | ❌Recursion | ❌Memoization : 🧠 Simply Traversing Backwards [very intuitive] — [`Solution1824_MinimumSidewayJumps_Approach2.py`](./Solution1824_MinimumSidewayJumps_Approach2.py)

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

```python
class Solution1824_MinimumSidewayJumps_Approach2:
    def minSideJumps(self, obstacles):
        moves = 0
        blocked = set()

        for i in range(len(obstacles) - 1, -1, -1):
            if obstacles[i] == 0:
                continue

            blocked.add(obstacles[i])

            if len(blocked) == 3:
                moves += 1
                blocked.clear()
                blocked.add(obstacles[i])

                # Add the previous obstacle (if it exists) to maintain continuity
                if i + 1 < len(obstacles) and obstacles[i + 1] != 0:
                    blocked.add(obstacles[i + 1])

        if 2 in blocked:
            moves += 1

        return moves
```
