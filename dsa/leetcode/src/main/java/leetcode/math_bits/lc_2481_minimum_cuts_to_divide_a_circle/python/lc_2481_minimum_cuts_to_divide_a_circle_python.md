[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2481 — Minimum Cuts to Divide a Circle (Python)

## 📖 Problem Statement

A **valid cut** in a circle can be:

  * A cut that is represented by a straight line that touches two points on the edge of the circle and passes through its center, or
  * A cut that is represented by a straight line that touches one point on the edge of the circle and its center.



Some valid and invalid cuts are shown in the figures below.

![](../java/images/lc_2481_minimum_cuts_to_divide_a_circle_img1.png)

Given the integer `n`, return _the**minimum** number of cuts needed to divide a circle into _`n` _equal slices_.

**Example 1:**

![](../java/images/lc_2481_minimum_cuts_to_divide_a_circle_img2.png)
    
    
    **Input:** n = 4
    **Output:** 2
    **Explanation:** 
    The above figure shows how cutting the circle twice through the middle divides it into 4 equal slices.
    

**Example 2:**

![](../java/images/lc_2481_minimum_cuts_to_divide_a_circle_img3.png)
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:**
    At least 3 cuts are needed to divide the circle into 3 equal slices. 
    It can be shown that less than 3 cuts cannot result in 3 slices of equal size and shape.
    Also note that the first cut will not divide the circle into distinct parts.
    

**Constraints:**

  * `1 <= n <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2481_MinimumCutsToDivideACircle_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2481_minimum_cuts_to_divide_a_circle/Solution2481_MinimumCutsToDivideACircle_Approach1_test.py) · [`Solution2481_MinimumCutsToDivideACircle_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2481_minimum_cuts_to_divide_a_circle/Solution2481_MinimumCutsToDivideACircle_Approach2_test.py) · [`Solution2481_MinimumCutsToDivideACircle_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2481_minimum_cuts_to_divide_a_circle/Solution2481_MinimumCutsToDivideACircle_Approach3_test.py)

### 🐍 Python 1: 2481. Minimum Cuts to Divide a Circle, Time complexity: O(1), Space complexity: O(1) — [`Solution2481_MinimumCutsToDivideACircle_Approach1.py`](./Solution2481_MinimumCutsToDivideACircle_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/solutions/6172389/)_

```python
class Solution2481_MinimumCutsToDivideACircle_Approach1:
    def numberOfCuts(self, n) -> int:
        if (n %2 == 1 and n > 1):
            return n
        else:
            return n // 2
```

### 🐍 Python 2: Minimum Cuts to Divide a Circle (O(1) Solution) (One-liner) — [`Solution2481_MinimumCutsToDivideACircle_Approach2.py`](./Solution2481_MinimumCutsToDivideACircle_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want to divide a circle into n equal slices using straight cuts.

Key observations:
	•	If n = 1, no cuts needed.
	•	If n is even → we can pass all cuts through the center → each cut gives 2 slices.
	•	If n is odd → center trick doesn’t work → each cut gives only 1 new slice.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Handle edge case: n == 1 → 0
- If n is even: Each cut creates 2 pieces → need n/2 cuts
- If n is odd: Each cut creates 1 piece → need n cuts

So final logic:

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/solutions/7764679/)_

```python
class Solution2481_MinimumCutsToDivideACircle_Approach2:
    def numberOfCuts(self, n: int) -> int:
        return n//2 if not n%2 else (0 if n==1 else n)
```

### 🐍 Python 3: Python | O(1) Time & Space | 3 One-Line Solutions — [`Solution2481_MinimumCutsToDivideACircle_Approach3.py`](./Solution2481_MinimumCutsToDivideACircle_Approach3.py)

#### 📝 Explanation

**Python | O(1) Time & Space | 3 One-Line Solutions**

This problem asks for the minimum number of cuts to divide a circle into `n` equal slices. The logic can be summarized as:
* If `n = 1`, you need **0** cuts.
* If `n > 1` and is **even**, you need **`n / 2`** cuts (e.g., 4 slices need 2 cuts).
* If `n > 1` and is **odd**, you need **`n`** cuts (e.g., 3 slices need 3 cuts).

All three solutions below implement this logic in a single line.

**Complexity**

- Time Complexity: $$O(1)$$
- Space Complexity: $$O(1)$$

---

**Approach 1: Ternary Operator**

This is the most straightforward approach. It uses a ternary operator to handle the conditions. The `or n == 1` clause is a clean way to group the `n=1` case (which should result in `0`) with the even number case, since `1 // 2` is `0`.

**Approach 2: Arithmetic Formula**

This solution consolidates the logic into a purely mathematical expression.

The denominator `(2 - n % 2)` cleverly evaluates to **2** if `n` is even (`n % 2` is 0) and **1** if n is odd (`n % 2` is 1). This correctly handles the `n // 2` and `n` cases for `n > 1`.

The `* (n > 1)` part handles the base case. If `n` is 1, `(n > 1)` is `False` (which evaluates to `0`), making the entire expression zero. For any `n > 1`, it evaluates to `True` (`1`), leaving the result unchanged.

**Approach 3: Bit Manipulation**

This is the most condensed solution, embedding all the logic into a bitwise right-shift operation. The result is determined by the shift amount.

`shift_amount = 1 - n % 2 + (n == 1)`

- For `n > 1`: The term `(n == 1)` is `0`.
    - If `n` is **even**, the shift amount is `1 - 0 + 0 = 1`. `n >> 1` is equivalent to `n // 2`.
    - If `n` is **odd**, the shift amount is `1 - 1 + 0 = 0`. `n >> 0` is `n`.
- For the base case `n = 1`:
    - The `(n == 1)` term becomes `1`.
    - The shift amount is `1 - 1 + 1 = 1`.
    - The operation becomes `1 >> 1`, which correctly results in `0`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/solutions/7014424/)_

```python
class Solution2481_MinimumCutsToDivideACircle_Approach3:
    def numberOfCuts(self, n: int) -> int:
        return n // 2 if n % 2 == 0 or n == 1 else n
```
