[← Back to Stacks & Queues](../../README.md)

# 🧩 #853 — Car Fleet (Python)

## 📖 Problem Statement

There are `n` cars at given miles away from the starting mile 0, traveling to reach the mile `target`.

You are given two integer arrays `position` and `speed`, both of length `n`, where `position[i]` is the starting mile of the `i^th` car and `speed[i]` is the speed of the `i^th` car in miles per hour.

A car cannot pass another car, but it can catch up and then travel next to it at the speed of the slower car.

A **car fleet** is a single car or a group of cars driving next to each other. The speed of the car fleet is the **minimum** speed of any car in the fleet.

If a car catches up to a car fleet at the mile `target`, it will still be considered as part of the car fleet.

Return the number of car fleets that will arrive at the destination.

**Example 1:**

**Input:** target = 12, position = [10,8,0,5,3], speed = [2,4,1,1,3]

**Output:** 3

**Explanation:**

  * The cars starting at 10 (speed 2) and 8 (speed 4) become a fleet, meeting each other at 12. The fleet forms at `target`.
  * The car starting at 0 (speed 1) does not catch up to any other car, so it is a fleet by itself.
  * The cars starting at 5 (speed 1) and 3 (speed 3) become a fleet, meeting each other at 6. The fleet moves at speed 1 until it reaches `target`.



**Example 2:**

**Input:** target = 10, position = [3], speed = [3]

**Output:** 1

**Explanation:**

There is only one car, hence there is only one fleet.

**Example 3:**

**Input:** target = 100, position = [0,2,4], speed = [4,2,1]

**Output:** 1

**Explanation:**

  * The cars starting at 0 (speed 4) and 2 (speed 2) become a fleet, meeting each other at 4. The car starting at 4 (speed 1) travels to 5.
  * Then, the fleet at 4 (speed 2) and the car at position 5 (speed 1) become one fleet, meeting each other at 6. The fleet moves at speed 1 until it reaches `target`.



**Constraints:**

  * `n == position.length == speed.length`
  * `1 <= n <= 10^5`
  * `0 < target <= 10^6`
  * `0 <= position[i] < target`
  * All the values of `position` are **unique**.
  * `0 < speed[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0853_CarFleet_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0853_car_fleet/Solution0853_CarFleet_Approach1_test.py) · [`Solution0853_CarFleet_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0853_car_fleet/Solution0853_CarFleet_Approach2_test.py) · [`Solution0853_CarFleet_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0853_car_fleet/Solution0853_CarFleet_Approach3_test.py)

### 🐍 Python 1: 【Video】Simple calculation — [`Solution0853_CarFleet_Approach1.py`](./Solution0853_CarFleet_Approach1.py)

#### 📝 Explanation

**Intuition**

Calculate time to arrive at target.

**Approach**

We can simply calculate time to reach the target.

---

⭐️ Points

Formula is...

If a car takes less time to reach the target than the car ahead of it, it will catch up and form a car fleet with the car in front. Conversely, if a car takes more time to reach the target than the car ahead, it won't catch up before the destination and will therefore form a new car fleet separate from the one ahead.

---

**How do you keep car fleets?**

To solve this problem, it's essential to keep track of each car fleet's arrival time and compare it with the fleet immediately ahead.

While data structures like hash maps could store information, a stack is particularly suitable here because it allows efficient access to the most recent fleet's arrival time for comparison.

By using a stack, we can calculate each car's time to reach the destination and, as we iterate through the cars, determine whether the current car will catch up to the fleet ahead or form a new fleet.

---

You can understand what I say with visualization.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n log n)$$
<!-- Add your time complexity here, e.g. $$O(n log n)$$ -->

- Space complexity: $$O(sort)$$ or $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(sort)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/car-fleet/solutions/6808527/)_

```python
class Solution0853_CarFleet_Approach1:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        cars = [[p,s] for p, s in zip(position, speed)]
        st = []

        for p, s in sorted(cars)[::-1]:
            time_taken = (target - p) / s
            if not st or time_taken > st[-1]:
                st.append(time_taken)

        return len(st)
```

### 🐍 Python 2: Easy Left-to-Right Monotonic Stack (Reverse of the Standard Solution) | O(n log n) — [`Solution0853_CarFleet_Approach2.py`](./Solution0853_CarFleet_Approach2.py)

#### 📝 Explanation

**Easy Left-to-Right Monotonic Stack (Reverse of the Standard Solution) | O(n log n)**

**Intuition**

Most solutions process cars from **closest to the target** to **farthest** (descending position). This solution does the opposite: it scans the cars from **farthest to closest** (ascending position) using a monotonic stack.

For each car, compute the time it would take to reach the target if it were driving alone:

The stack stores the **arrival times of the surviving fleets**.

When processing a new car, compare its arrival time with the fleet on the top of the stack.

- If the current arrival time is **greater than or equal to** the top arrival time, the fleet represented by the top of the stack cannot remain a separate surviving fleet. It gets absorbed, so we remove it.
- Continue removing fleets while this condition holds.
- Finally, push the current arrival time onto the stack.

After processing every car, each value remaining in the stack represents one distinct fleet.

---

**Approach**

1. Pair each car's position with its speed.
2. Sort the cars in **ascending order of position**.
3. Maintain a monotonic stack storing the arrival times of the surviving fleets.
4. For each car:
   - Compute its arrival time.
   - While the top arrival time is **less than or equal to** the current arrival time, pop it because it gets absorbed by the current fleet.
   - Push the current arrival time.
5. The size of the stack is the number of fleets.

**Handling Ties**

If two cars have exactly the same arrival time, they belong to the same fleet.

Using `<=` in the pop condition naturally merges them into one fleet.

---

**Dry Run**

**Input**

**Step 1: Pair and Sort**

Sort by position in ascending order.

Compute each arrival time.

| Position | Speed | Time Formula | Arrival Time |
|---------:|------:|:------------:|-------------:|
| 0 | 1 | (12−0)/1 | 12 |
| 3 | 3 | (12−3)/3 | 3 |
| 5 | 1 | (12−5)/1 | 7 |
| 8 | 4 | (12−8)/4 | 1 |
| 10 | 2 | (12−10)/2 | 1 |

---

**Step 2: Process Cars**

| i | Position | Speed | Time=(target-position)/speed | Time | Stack Before | Action | Stack After |
|:-:|:--------:|:-----:|:------------:|:----:|:------------:|:------|:-----------:|
|0|0|1|(12−0)/1|12|`[]`|Push `12`|`[12]`|
|1|3|3|(12−3)/3|3|`[12]`|`3 < 12`, push `3`|`[12, 3]`|
|2|5|1|(12−5)/1|7|`[12, 3]`|`7 >= 3`, pop `3`, push `7`|`[12, 7]`|
|3|8|4|(12−8)/4|1|`[12, 7]`|`1 < 7`, push `1`|`[12, 7, 1]`|
|4|10|2|(12−10)/2|1|`[12, 7, 1]`|`1 >= 1`, pop `1`, push `1`|`[12, 7, 1]`|

---

**Step 3: Detailed Trace**

**Dry Run**

Let's trace the algorithm on:

First, pair each car's position with its speed and sort by position in ascending order.

Now process each car from left to right.

**i = 0**

The stack is empty, so push `12`.

---

**i = 1**

`3 < 12`, so this car reaches the target earlier than the fleet on top of the stack. They cannot merge, so push `3`.

---

**i = 2**

`7 >= 3`, so the fleet with arrival time `3` merges into the current fleet.

Pop `3`.

Now `7 < 12`, so no more merges are possible.

Push `7`.

---

**i = 3**

`1 < 7`, so it forms a new fleet.

---

**i = 4**

`1 >= 1`, so both cars belong to the same fleet.

Pop the previous `1`.

Push the current `1`.

The final stack is:

Each element represents one surviving fleet.

**Answer = 3**

---

**Why Does This Work?**

The stack always stores the arrival times of the fleets that are still alive.

Whenever the current arrival time is greater than or equal to the arrival time on the top of the stack, the top stack entry can no longer represent a separate surviving fleet, so it is removed.

Each arrival time is pushed exactly once and popped at most once. Therefore, after processing every car, the stack contains exactly one arrival time for each surviving fleet.

---

**Complexity**

- **Time Complexity:** **O(n log n)**
  - Sorting takes **O(n log n)**.
  - Each arrival time is pushed and popped at most once, so the stack traversal is **O(n)**.

- **Space Complexity:** **O(n)**
  - For the sorted array and the monotonic stack.

---

**C++**

**Python**

**Java**

**JavaScript**

_Explanation source: [original post](https://leetcode.com/problems/car-fleet/solutions/8397094/)_

```python
class Solution0853_CarFleet_Approach2:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        cars = sorted(zip(position, speed))
        stack = []

        for pos, spd in cars:
            time = (target - pos) / spd

            while stack and stack[-1] <= time:
                stack.pop()

            stack.append(time)

        return len(stack)
```

### 🐍 Python 3: NeetCode Python — [`Solution0853_CarFleet_Approach3.py`](./Solution0853_CarFleet_Approach3.py)

```python
class Solution0853_CarFleet_Approach3:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        pair = [(p, s) for p, s in zip(position, speed)]
        pair.sort(reverse=True)
        stack = []
        for p, s in pair:  # Reverse Sorted Order
            stack.append((target - p) / s)
            if len(stack) >= 2 and stack[-1] <= stack[-2]:
                stack.pop()
        return len(stack)
```
