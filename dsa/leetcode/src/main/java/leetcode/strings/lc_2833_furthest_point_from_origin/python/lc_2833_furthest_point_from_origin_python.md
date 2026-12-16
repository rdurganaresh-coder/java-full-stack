[← Back to Strings](../../README.md)

# 🧩 #2833 — Furthest Point From Origin (Python)

## 📖 Problem Statement

You are given a string `moves` of length `n` consisting only of characters `'L'`, `'R'`, and `'_'`. The string represents your movement on a number line starting from the origin `0`.

In the `i^th` move, you can choose one of the following directions:

  * move to the left if `moves[i] = 'L'` or `moves[i] = '_'`
  * move to the right if `moves[i] = 'R'` or `moves[i] = '_'`



Return _the**distance from the origin** of the **furthest** point you can get to after _`n` _moves_.

**Example 1:**
    
    
    **Input:** moves = "L_RL__R"
    **Output:** 3
    **Explanation:** The furthest point we can reach from the origin 0 is point -3 through the following sequence of moves "LLRLLLR".
    

**Example 2:**
    
    
    **Input:** moves = "_R__LL_"
    **Output:** 5
    **Explanation:** The furthest point we can reach from the origin 0 is point -5 through the following sequence of moves "LRLLLLL".
    

**Example 3:**
    
    
    **Input:** moves = "_______"
    **Output:** 7
    **Explanation:** The furthest point we can reach from the origin 0 is point 7 through the following sequence of moves "RRRRRRR".
    

**Constraints:**

  * `1 <= moves.length == n <= 50`
  * `moves` consists only of characters `'L'`, `'R'` and `'_'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2833_FurthestPointFromOrigin_Approach1_test.py`](../../../../../../test/python/strings/lc_2833_furthest_point_from_origin/Solution2833_FurthestPointFromOrigin_Approach1_test.py) · [`Solution2833_FurthestPointFromOrigin_Approach2_test.py`](../../../../../../test/python/strings/lc_2833_furthest_point_from_origin/Solution2833_FurthestPointFromOrigin_Approach2_test.py) · [`Solution2833_FurthestPointFromOrigin_Approach3_test.py`](../../../../../../test/python/strings/lc_2833_furthest_point_from_origin/Solution2833_FurthestPointFromOrigin_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2833_FurthestPointFromOrigin_Approach1.py`](./Solution2833_FurthestPointFromOrigin_Approach1.py)

```python
class Solution2833_FurthestPointFromOrigin_Approach1:
    def furthestDistanceFromOrigin(self, moves: str) -> int:
        return abs(moves.count("R") - moves.count("L")) + moves.count("_")
```

### 🐍 Python 2: Switch-case vs branchless vs 1-liner|beats 100% — [`Solution2833_FurthestPointFromOrigin_Approach2.py`](./Solution2833_FurthestPointFromOrigin_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are three distinct cases; they can be handled with a switch statement or implemented branchlessly.

Python codes are provided in 2 different ways: loop version & 1-liner
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `x=0, r=0`
2. Branchless loop  is done with:

3. `abs(x)+r` is the answer
4. 2nd C++ uses switch-case
5. Add loop version for Python
6. Py3 1-liner
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|Branchless C++ Py3 0ms**

**Switch-case|C++ 0ms**

**Py3 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/furthest-point-from-origin/solutions/8086507/)_

```python
class Solution2833_FurthestPointFromOrigin_Approach2:
    def furthestDistanceFromOrigin(self, moves: str) -> int:
        x, r=0, 0
        for c in moves:
            x+=(c=='R')-(c=='L')
            r+=c=='_'
        return abs(x)+r
```

### 🐍 Python 3: Python 3   ||   just count   ||   T/S: 99% / 85% — [`Solution2833_FurthestPointFromOrigin_Approach3.py`](./Solution2833_FurthestPointFromOrigin_Approach3.py)

#### 📝 Explanation

Here's the intuition:

The presentation of the moves as a *str* is a [*red herring*](https://en.wikipedia.org/wiki/Red_herring).

The answer is determined solely by how many left moves (`L`), right moves (`R`), and optional moves (`_`) are performed; the ordering of the moves is not a factor.

We just count the *L* characters, the *R* characters, and the *_* characters; the rest is algebra.

[https://leetcode.com/problems/furthest-point-from-origin/submissions/1986571558/](https://leetcode.com/problems/furthest-point-from-origin/submissions/1986571558/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(moves)`.

_Explanation source: [original post](https://leetcode.com/problems/furthest-point-from-origin/solutions/3965572/)_

```python
class Solution2833_FurthestPointFromOrigin_Approach3:
    def furthestDistanceFromOrigin(self, moves: str) -> int:

        answ, dash = 0, 0

        for ch in moves: 
            if   ch == 'L': answ+= 1
            elif ch == 'R': answ-= 1
            else          : dash+= 1

        return abs(answ) + dash
```
