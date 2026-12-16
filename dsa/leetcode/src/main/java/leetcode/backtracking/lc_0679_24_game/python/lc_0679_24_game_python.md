[← Back to Backtracking](../../README.md)

# 🧩 #679 — 24 Game (Python)

## 📖 Problem Statement

You are given an integer array `cards` of length `4`. You have four cards, each containing a number in the range `[1, 9]`. You should arrange the numbers on these cards in a mathematical expression using the operators `['+', '-', '*', '/']` and the parentheses `'('` and `')'` to get the value 24.

You are restricted with the following rules:

  * The division operator `'/'` represents real division, not integer division. 
    * For example, `4 / (1 - 2 / 3) = 4 / (1 / 3) = 12`.
  * Every operation done is between two numbers. In particular, we cannot use `'-'` as a unary operator. 
    * For example, if `cards = [1, 1, 1, 1]`, the expression `"-1 - 1 - 1 - 1"` is **not allowed**.
  * You cannot concatenate numbers together 
    * For example, if `cards = [1, 2, 1, 2]`, the expression `"12 + 12"` is not valid.



Return `true` if you can get such expression that evaluates to `24`, and `false` otherwise.

**Example 1:**
    
    
    **Input:** cards = [4,1,8,7]
    **Output:** true
    **Explanation:** (8-4) * (7-1) = 24
    

**Example 2:**
    
    
    **Input:** cards = [1,2,1,2]
    **Output:** false
    

**Constraints:**

  * `cards.length == 4`
  * `1 <= cards[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0679_Problem24Game_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0679_24_game/Solution0679_Problem24Game_Approach1_test.py) · [`Solution0679_Problem24Game_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0679_24_game/Solution0679_Problem24Game_Approach2_test.py) · [`Solution0679_Problem24Game_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0679_24_game/Solution0679_Problem24Game_Approach3_test.py)

### 🐍 Python 1: 24 Game | O (1) | Java | C++ | C | C# | Python3 | JavaScript | Go — [`Solution0679_Problem24Game_Approach1.py`](./Solution0679_Problem24Game_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- At every step, pick two numbers a and b.
- Replace them with all possible results of a op b.
- Keep repeating until only one number remains.
- If that number ≈ 24, return true.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Convert input cards into a List<Double> (to handle division properly).

2. Use DFS + backtracking:
-  If only one number remains:
Check if it’s approximately 24 (within small epsilon, 1e-6).
- Otherwise:
Pick any two numbers a, b.
Remove them, compute all possible results (a+b, a-b, b-a, a*b, a/b, b/a).
- Recurse with the new list.
- Backtrack.
3. If any recursive branch yields 24, return true.
**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/24-game/solutions/7093770/)_

```python
class Solution0679_Problem24Game_Approach1:
    def judgePoint24(self, cards: List[int]) -> bool:
        EPS = 1e-6

        def dfs(nums: List[float]) -> bool:
            if len(nums) == 1:
                return abs(nums[0] - 24.0) < EPS

            for i in range(len(nums)):
                for j in range(len(nums)):
                    if i == j:
                        continue
                    next_nums = [nums[k] for k in range(len(nums)) if k != i and k != j]
                    a, b = nums[i], nums[j]
                    candidates = [a + b, a - b, b - a, a * b]
                    if abs(b) > EPS:
                        candidates.append(a / b)
                    if abs(a) > EPS:
                        candidates.append(b / a)

                    for val in candidates:
                        if dfs(next_nums + [val]):
                            return True
            return False

        return dfs([float(x) for x in cards])
```

### 🐍 Python 2: ✅ Four Simple Lines of Code — [`Solution0679_Problem24Game_Approach2.py`](./Solution0679_Problem24Game_Approach2.py)

#### 📝 Explanation

**Code #1 - Bruteforce in Four Lines**

[Ref](https://leetcode.com/problems/24-game/solutions/107675/short-python/)

**Code #2 - Very Straightforward Bruteforce**

_Explanation source: [original post](https://leetcode.com/problems/24-game/solutions/7095346/)_

```python
class Solution0679_Problem24Game_Approach2:
    def judgePoint24(self, a: List[int]) -> bool:
        if len(a)==1: return isclose(a[0],24)
        return any(self.judgePoint24([q]+rest)
            for v,u,*rest in permutations(a)
                for q in {v+u,v-u,v*u,u and v/u})
```

### 🐍 Python 3: Beats 100% ⭐⚡| DFS + Math Tricks | Zero Redundancy 🏆 — [`Solution0679_Problem24Game_Approach3.py`](./Solution0679_Problem24Game_Approach3.py)

#### 📝 Explanation

**24 Game: Pair‑Reduction DFS That Actually Finishes Fast**

We solve LeetCode 679 (24 Game). After a quick look at the naive brute force (full permutations × operator trees), we switch to the practical, optimized **pair‑picking DFS on doubles**. It reduces branching by combining two numbers at a time and exploring only the essential operation results. This is the standard high‑performance approach that passes comfortably.

---

**Contents**

* [Understanding the problem](#understanding-the-problem)
* [Intuition](#intuition)
* [Approach 1: Naive exhaustive search](#approach-1-naive-exhaustive-search)
* [Approach 2: Pair‑picking DFS (recommended)](#approach-2-pair-picking-dfs)
* [Codes: \[C#\] \[Python\] \[C++\] \[C\] \[Java\] \[Go\] \[Rust\]](#code)
* [Final comparison](#final-comparison)
* [Wrap‑up](#wrap-up)

---

**Understanding the problem**

**Input**: four integers `cards` in `[1, 9]`.

**Goal**: Can we build a valid arithmetic expression using all 4 numbers exactly once, operators in `{+, -, *, /}` (real division), and parentheses so that the value equals **24**?

**Rules**

* Every operation is binary (always between two numbers). No unary minus.
* Use real division, not integer division.
* No concatenation of digits (e.g., 1 and 2 cannot become 12).
* Return `true` if some expression evaluates to 24 (within a tolerance for floating point), else `false`.

Assumptions we’ll use:

* Floating comparison tolerance `EPS = 1e-4`.

---

**Intuition**

Brute forcing all number orderings, operator choices, and parenthesizations explodes quickly. A better mental model is **reduce the multiset**: pick two numbers, combine them with one of the allowed operations, push the result back, and repeat until one number remains. If at the end we are within epsilon of 24, we succeed. This naturally enumerates relevant parenthesizations.

---

**Approach 1: Naive exhaustive search**

**Idea**

* Permute the 4 numbers (4! orders), choose operators for each internal node, and try all binary tree shapes (five Catalan-3 shapes for 4 leaves). Evaluate each expression.

**Trade‑offs**

* Conceptually simple but very redundant: commutative operations cause duplicate work, and many symmetric states repeat.

**Complexity**

* Still small for N=4, but the branching factor is much bigger than necessary. Expect thousands to tens of thousands of evaluations.

**Gotchas & Edge Cases**

* Floating error handling.
* Division by zero.
* Redundant symmetric evaluations (e.g., `a+b` vs `b+a`).

---

**Approach 2: Pair picking DFS**

**Core idea**

* Maintain a list of current numbers (as doubles). If length is 1, check closeness to 24.
* Otherwise, choose an **unordered pair** `(i < j)` and generate only the **essential** results:

  * `a + b`, `a * b`, `a - b`, `b - a`, `a / b` (if `b ≠ 0`), `b / a` (if `a ≠ 0`).
* Recurse with the new list where the pair is replaced by each result.

**Why it’s fast**

* Avoids symmetric duplication by iterating **i < j** and adding commutative ops once.
* The search space is tiny for 4 numbers; this prunes the majority of naive branches.

**Complexity**

* Very small in practice (few thousand states in worst cases). Formally exponential, but constant‑sized for N=4. Space is `O(N)` recursion depth.

**Gotchas & Edge Cases**

* Use `EPS` to compare doubles (e.g., `|x - 24| < 1e-4`).
* Check division by zero using the same `EPS` threshold.
* Keep allocations light (e.g., reuse small arrays/vectors or write into the last slot). Not required, but nice.

**Diagram**
The following diagram shows tiny state‑space fragment: starting from `[4, 1, 8, 7]`, we show one reduction path where we first combine `(8,4)`.

**How to read this diagram**

- Each box shows the current multiset of numbers left after some reductions.

- Arrows mean “apply one operation on a chosen pair” → result replaces the pair.

- Branching represents the different operation results (+, -, *, /).

- Leaves are terminal states with just one number (e.g., [18]).

- If a leaf ≈ 24, that branch proves the game is solvable.
---

**Final comparison**

| Approach         | Time (N=4)                                        | Space | Pros                                                | Cons                                            |
| ---------------- | ------------------------------------------------- | ----- | --------------------------------------------------- | ----------------------------------------------- |
| Naive exhaustive | Large constant, explores many redundant states    | O(N)  | Simple to reason about                              | Lots of symmetry/duplication; slower            |
| Pair‑picking DFS | Tiny in practice; explores only essential results | O(N)  | Fast, clean, minimal duplication; easy to implement | Still exponential in theory; needs EPS handling |

---

**Wrap‑up**

Use **pair‑picking DFS** for this problem. It keeps the search compact by reducing two numbers at a time and avoiding commutative duplicates. With a small epsilon and division guards, it’s both concise and reliably fast across all inputs.

---
---

---
---

_Explanation source: [original post](https://leetcode.com/problems/24-game/solutions/7094429/)_

```python
from math import isclose
class Solution0679_Problem24Game_Approach3:
    def judgePoint24(self, cards: List[int]) -> bool:
      TARGET = 24.0
      EPS = 1e-4
      nums = [float(x) for x in cards]
      def dfs(a: list[float]) -> bool:
          n = len(a)
          if n == 1:
              return abs(a[0] - TARGET) < EPS
          for i in range(n):
              for j in range(i + 1, n):
                  x, y = a[i], a[j]
                  rest = [a[k] for k in range(n) if k != i and k != j]
                  for v in (x + y, x * y, x - y, y - x):
                      if dfs(rest + [v]):
                          return True
                  if abs(y) > EPS and dfs(rest + [x / y]):
                      return True
                  if abs(x) > EPS and dfs(rest + [y / x]):
                      return True
          return False
      return dfs(nums)
```
