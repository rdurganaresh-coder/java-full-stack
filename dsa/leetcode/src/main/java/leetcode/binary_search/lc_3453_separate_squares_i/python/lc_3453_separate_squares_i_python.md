[← Back to Binary Search](../../README.md)

# 🧩 #3453 — Separate Squares I (Python)

## 📖 Problem Statement

You are given a 2D integer array `squares`. Each `squares[i] = [x_i, y_i, l_i]` represents the coordinates of the bottom-left point and the side length of a square parallel to the x-axis.

Find the **minimum** y-coordinate value of a horizontal line such that the total area of the squares above the line _equals_ the total area of the squares below the line.

Answers within `10^-5` of the actual answer will be accepted.

**Note** : Squares **may** overlap. Overlapping areas should be counted **multiple times**.

**Example 1:**

**Input:** squares = [[0,0,1],[2,2,1]]

**Output:** 1.00000

**Explanation:**

![](../java/images/lc_3453_separate_squares_i_img1.png)

Any horizontal line between `y = 1` and `y = 2` will have 1 square unit above it and 1 square unit below it. The lowest option is 1.

**Example 2:**

**Input:** squares = [[0,0,2],[1,1,1]]

**Output:** 1.16667

**Explanation:**

![](../java/images/lc_3453_separate_squares_i_img2.png)

The areas are:

  * Below the line: `7/6 * 2 (Red) + 1/6 (Blue) = 15/6 = 2.5`.
  * Above the line: `5/6 * 2 (Red) + 5/6 (Blue) = 15/6 = 2.5`.



Since the areas above and below the line are equal, the output is `7/6 = 1.16667`.

**Constraints:**

  * `1 <= squares.length <= 5 * 10^4`
  * `squares[i] = [x_i, y_i, l_i]`
  * `squares[i].length == 3`
  * `0 <= x_i, y_i <= 10^9`
  * `1 <= l_i <= 10^9`
  * The total area of all the squares will not exceed `10^12`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3453_SeparateSquaresI_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3453_separate_squares_i/Solution3453_SeparateSquaresI_Approach1_test.py) · [`Solution3453_SeparateSquaresI_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3453_separate_squares_i/Solution3453_SeparateSquaresI_Approach2_test.py) · [`Solution3453_SeparateSquaresI_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3453_separate_squares_i/Solution3453_SeparateSquaresI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3453_SeparateSquaresI_Approach1.py`](./Solution3453_SeparateSquaresI_Approach1.py)

```python
class Solution3453_SeparateSquaresI_Approach1:
    def separateSquares(self, squares: List[List[int]]) -> float:
        max_y, total_area = 0, 0
        for x, y, l in squares:
            total_area += l**2
            max_y = max(max_y, y + l)

        def check(limit_y):
            area = 0
            for x, y, l in squares:
                if y < limit_y:
                    area += l * min(limit_y - y, l)
            return area >= total_area / 2

        lo, hi = 0, max_y
        eps = 1e-5
        while abs(hi - lo) > eps:
            mid = (hi + lo) / 2
            if check(mid):
                hi = mid
            else:
                lo = mid

        return hi
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3453_SeparateSquaresI_Approach2.py`](./Solution3453_SeparateSquaresI_Approach2.py)

```python
class Solution3453_SeparateSquaresI_Approach2:
    def separateSquares(self, squares: List[List[int]]) -> float:
        total_area = 0
        events = []

        for sq in squares:
            y, l = sq[1], sq[2]
            total_area += l * l
            events.append((y, l, 1))
            events.append((y + l, l, -1))

        # sort by y-coordinate
        events.sort(key=lambda x: x[0])

        covered_width = (
            0.0  # sum of all bottom edges under the current scanning line
        )
        curr_area = 0.0  # current cumulative area
        prev_height = 0.0  # height of the previous scanning line

        for y, l, delta in events:
            diff = y - prev_height
            # additional area between two scanning lines
            area = covered_width * diff
            # if this part of the area exceeds more than half of the total area
            if 2 * (curr_area + area) >= total_area:
                return prev_height + (total_area - 2 * curr_area) / (
                    2 * covered_width
                )
            # update width: add width at the start event, subtract width at the end event
            covered_width += delta * l
            curr_area += area
            prev_height = y

        return 0.0
```

### 🐍 Python 3: Precision Binary Search — [`Solution3453_SeparateSquaresI_Approach3.py`](./Solution3453_SeparateSquaresI_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to determine a horizontal `line` such that the net area difference: calculated as (area above the `line`) minus (area below the `line`) is zero. The key observation is that as the `line` moves upward, the net difference increases **monotonically**. So we can apply binary search.
>  However, because we are dealing with decimals, the binary search could iterate **indefinitely** due to precision issues. To handle this, we limit the number of iterations to guarantee **convergence**.
 - If you aren't familiar with binary search on real numbers, scroll down and go through the explanation first.

**Approach**

- Search space is `[0, 2*1e9]` [y = 0 and length = 0, y = 1e9 and length = 1e9].
- Implement a helper function that calculates the net area difference (area above minus area below) at any given line.
- Since the net difference function is monotonic, if the difference at a midpoint is positive (excess area above), the **balance point** must be higher, therefore, update lo to mid. Otherwise, update hi to mid.

**Complexity**

- Time complexity: $$O(60n) = O(n)$$

- Space complexity: $$O(1)$$

**Understanding Binary Search On Real Numbers**

1. Let's start with learning what does it mean by $$tolerance$$, i.e., Answers within 10⁻⁵ of the actual answer will be accepted.

    - Loose Tolerance (10): Estimating the height of a building.
        - Scenario: If the actual height is 100 meters, any answer between   90 and 110 meters is acceptable.
    - Moderate Tolerance (0.1): Measuring the temperature of a room.
        - Scenario: If the true temperature is 20.0°C, an answer between 19.9°C and 20.1°C is acceptable.
    - Ultra-Precise Tolerance (0.00001): Measuring the thickness of a human hair.
        - Scenario: If the actual thickness is 0.10000 mm, your answer must be between 0.09999 mm and 0.10001 mm.
    - Hence, The phrase "Answers within 10⁻⁵ of the actual answer will be accepted" means your answer must be within $$±0.00001$$ of the true answer.
    - So, if the problem specifies a tolerance of 10⁻⁵, your answer is considered correct if: `abs(Your Answer − Actual Answer) ≤ 0.00001`

2. Why Traditional Update Steps Don't Work?
    - When performing binary search on real numbers, we cannot use the traditional update steps like `lo = mid + 1` or `hi = mid - 1` that we often use for integer binary search. This is because:
        - In integer binary search, the search space is **discrete**. Once you update with +1 or -1, you know you’re not missing any integer. For real numbers, the values are **continuous**.
        - Now let's take an example for continous range. Consider the interval $$[0, 1]$$. Unlike integers, there are infinitely many numbers between 0 and 1.
        - **Example:** If you try updating like `lo = mid + 1`, then starting from `[0, 1]`, mid would be `0.5` and updating would give you` [1.5, 1]`, which is wrong.
Even if you try a tiny fixed increment, there's always an **infinite** set of numbers between any two real values.
    - Instead, we update:
        - If the condition suggests the target is higher, set `lo = mid`.
        - If lower, set `hi = mid`.
3. Why We Need a Termination Condition Based on Tolerance?
- When performing binary search on real numbers, it's essential to decide when to **stop** the algorithm. since we can never perfectly **converge** on a **continuous** value. Here are two methods to achieve the required precision.

 - **Method1:** Instead of searching for an exact match (which isn’t feasible with real numbers), we define a tolerance level (e.g., 10⁻⁵) The algorithm terminates when the search interval `hi − lo` is smaller than this tolerance.
    - Suppose after several iterations you narrow the interval to:
        **lo = 1.23456** and **hi = 1.23457**
then, the interval width i.e., **hi − lo = 0.00001 = 10⁻⁵**
    - The midpoint is:` (1.23456 + 1.23457)/2.0 = 1.234565 `
    - Hence, The maximum error is half the interval width:
            Error ≤ (10⁻⁵ / 2) = 5 × 10⁻⁶
    - This error is within the desired **tolerance**, ensuring the answer is accurate to 5 decimal places.

 - **Method2:** Instead of checking the interval width directly, you can perform a fixed number of iterations say 60. Each iteration halves the search interval, guaranteeing that after a sufficient number of iterations, the interval is extremely narrow.
    - Assume an initial interval of width $$W$$.
    - After each iteration, the width is halved. After 60 iterations, the width becomes: $$W / 2⁶⁰$$
    - **Example:**
      If $$W = 1$$ intreval [0, 1] then $$1/2⁶⁰$$ is somewhere around 10⁻²⁰ which is much smaller than 10⁻⁵.
So, even if $$W$$ is large $$2×10⁹$$ in our case, then $$2×10⁹/2⁶⁰$$ is still around 10⁻¹⁰ which is much smaller than the given tolerance.
    - Thus, after 60 iterations, the midpoint `(lo+hi)/2` is extremely precise, and the error is guaranteed to be within the required tolerance.
    - Use logarithms to find out the exact number of iterations required, it will come out to be around 50 in this problem. This step is not required tho, an estimate works just fine.

4. Now, just code your helper function and integrate it in the binary search loop... the helper fuction in my code is pretty much self explanatory.

---

**FAQ**

**Question 1:** In the binary search part, why don't we update `lo` when `diff == 0`, and only update `hi`?

**Answer:** Since the problem requires us to find the minimum possible height that balances the areas, even when `diff == 0`, the answer might **not** be exact due to floating-point precision issues. Therefore, we shift the upper bound `hi` downward to potentially obtain a lower value of `mid`, ensuring we approach the **minimum** height that satisfies the condition.

---

**Question 2:** In my code, I just returned `hi` at the end of the loop. Is that acceptable?

**Answer:** Yes, it is acceptable to return `hi` because by the time the binary search loop terminates, the interval `[lo,hi]` is extremely narrow — within the specified tolerance. At this point, `lo`, `hi`, and even the `midpoint` are nearly identical. Since the difference between them is negligible compared to the required precision, returning `hi` guarantees that the result is within the allowed error margin.

---

**Similar Problems**

- "Meeting on the Line 1730B"

_Explanation source: [original post](https://leetcode.com/problems/separate-squares-i/solutions/6426084/)_

```python
class Solution3453_SeparateSquaresI_Approach3:
    def separateSquares(self, squares: List[List[int]]) -> float:
        def helper(line: float, squares: List[List[int]]) -> float:
            aAbove = 0.0
            aBelow = 0.0
            for sq in squares:
                x, y, l = sq
                total = l * l
                if line <= y:
                    aAbove += total
                elif line >= y + l:
                    aBelow += total
                else:
                    # The line intersects the square.
                    aboveHeight = (y + l) - line
                    belowHeight = line - y
                    aAbove += l * aboveHeight
                    aBelow += l * belowHeight
            return aAbove - aBelow

        lo = 0
        hi = 2*1e9

        for _ in range(60):
            mid = (lo + hi) / 2.0
            diff = helper(mid, squares)


            if diff > 0:
                lo = mid
            else:
                hi = mid

        return hi
```
