[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2550 — Count Collisions of Monkeys on a Polygon (Python)

## 📖 Problem Statement

There is a regular convex polygon with `n` vertices. The vertices are labeled from `0` to `n - 1` in a clockwise direction, and each vertex has **exactly one monkey**. The following figure shows a convex polygon of `6` vertices.

![](../java/images/lc_2550_count_collisions_of_monkeys_on_a_polygon_img1.jpg)

Simultaneously, each monkey moves to a neighboring vertex. A **collision** happens if at least two monkeys reside on the same vertex after the movement or intersect on an edge.

Return the number of ways the monkeys can move so that at least **one collision** happens. Since the answer may be very large, return it modulo `10^9 + 7`.

**Example 1:**

**Input:** n = 3

**Output:** 6

**Explanation:**

There are 8 total possible movements.  
Two ways such that they collide at some point are:

  * Monkey 1 moves in a clockwise direction; monkey 2 moves in an anticlockwise direction; monkey 3 moves in a clockwise direction. Monkeys 1 and 2 collide.
  * Monkey 1 moves in an anticlockwise direction; monkey 2 moves in an anticlockwise direction; monkey 3 moves in a clockwise direction. Monkeys 1 and 3 collide.



**Example 2:**

**Input:** n = 4

**Output:** 14

**Constraints:**

  * `3 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2550_count_collisions_of_monkeys_on_a_polygon/Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1_test.py) · [`Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2550_count_collisions_of_monkeys_on_a_polygon/Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach2_test.py)

### 🐍 Python 1: Simple Solution — [`Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1.py`](./Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1.py)

```python
class Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1:
    def monkeyMove(self, n: int) -> int:
        # every monkey can move in 2 directions so 2^n
        # if all monkey move in same direction no collision hence (-2)
        # for clockwise and anticlockwise
        return (pow(2, n, 10**9 + 7) - 2) % (10**9 + 7)
```

### 🐍 Python 2: A Clever Mathematical Insight - Very Simple - Beats 100% — [`Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach2.py`](./Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem involves calculating the number of ways monkeys on a polygon can move such that at least one collision occurs. The key observation is:

- Each monkey has 2 choices: move clockwise (CW) or counter-clockwise (CCW).

- The only scenario where no collision occurs is when all monkeys move in the same direction (all CW or all CCW).

- Therefore, the number of collision-including movements is the total possible movements minus the two no-collision cases.

**Approach**

1. Total Possible Movements:
    - Each of the n monkeys has 2 choices ⇒ Total movements = 2 ^ n.

2. No-Collision Cases:
    - All monkeys move CW (1 way).
    - All monkeys move CCW (1 way).

3. Collision Cases:
    - Subtract the no-collision cases from total:
        >     Collisions = 2 ^ n − 2

4. Modulo Handling:
    - Since n can be very large (up to 10 ^ 9), compute 2 ^ n mod(10 ^ 9 + 7) efficiently using Python’s built-in pow with three arguments (pow(base, exp, mod)).

Adjust for negative results (if 2 ^ n − 2 < 0), wrap around using modulo arithmetic).

**Complexity**

- Time complexity: **O(logn)**
Due to efficient modular exponentiation (pow(2, n, mod)).

- Space complexity: **O(1)**
Only constant extra space is used.

**Explanation**

1. Mathematical Insight:
    - The problem reduces to counting invalid (no-collision) cases and subtracting them from total possibilities.

2. Efficient Computation:
    - Instead of brute-forcing all 2 ^ n cases, we use modular exponentiation to compute 2 ^ n mod (10 ^ 9 + 7) efficiently.

3. Edge Case Handling:
    - If 2 ^ n − 2 is negative (possible due to modulo), we adjust it by adding 10 ^ 9 + 7 to ensure correctness.

_Explanation source: [original post](https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/solutions/6901822/)_

```python
class Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach2:
    def monkeyMove(self, n: int) -> int:
        res = pow(2, n, 10**9 + 7) - 2
        return res if res >= 0 else res + 10**9 + 7
```
