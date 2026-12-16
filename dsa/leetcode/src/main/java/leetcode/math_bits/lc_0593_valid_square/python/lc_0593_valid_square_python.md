[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #593 — Valid Square (Python)

## 📖 Problem Statement

Given the coordinates of four points in 2D space `p1`, `p2`, `p3` and `p4`, return `true` _if the four points construct a square_.

The coordinate of a point `p_i` is represented as `[x_i, y_i]`. The input is **not** given in any order.

A **valid square** has four equal sides with positive length and four equal angles (90-degree angles).

**Example 1:**
    
    
    **Input:** p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,1]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,12]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** p1 = [1,0], p2 = [-1,0], p3 = [0,1], p4 = [0,-1]
    **Output:** true
    

**Constraints:**

  * `p1.length == p2.length == p3.length == p4.length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0593_ValidSquare_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0593_valid_square/Solution0593_ValidSquare_Approach1_test.py) · [`Solution0593_ValidSquare_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0593_valid_square/Solution0593_ValidSquare_Approach2_test.py) · [`Solution0593_ValidSquare_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0593_valid_square/Solution0593_ValidSquare_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0593_ValidSquare_Approach1.py`](./Solution0593_ValidSquare_Approach1.py)

```python
class Solution0593_ValidSquare_Approach1:
    def validSquare(
        self, p1: List[int], p2: List[int], p3: List[int], p4: List[int]
    ) -> bool:
        def dist(p1, p2):
            return (p2[1] - p1[1]) ** 2 + (p2[0] - p1[0]) ** 2

        def check(p1, p2, p3, p4):
            return (
                dist(p1, p2) > 0
                and dist(p1, p2) == dist(p2, p3)
                and dist(p2, p3) == dist(p3, p4)
                and dist(p3, p4) == dist(p4, p1)
                and dist(p1, p3) == dist(p2, p4)
            )

        def checkAllPermutations(p, l):
            if l == 4:
                return check(p[0], p[1], p[2], p[3])
            else:
                res = False
                for i in range(l, 4):
                    p[l], p[i] = p[i], p[l]
                    res |= checkAllPermutations(p, l + 1)
                    p[l], p[i] = p[i], p[l]
                return res

        p = [p1, p2, p3, p4]
        dis = [dist(p[i], p[(i + 1) % 4]) for i in range(4)]
        dis += [dist(p[i], p[(i + 2) % 4]) for i in range(4)]
        return (
            len(set(dis)) == 2 and min(dis) != 0 and checkAllPermutations(p, 0)
        )
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0593_ValidSquare_Approach2.py`](./Solution0593_ValidSquare_Approach2.py)

```python
class Solution0593_ValidSquare_Approach2:
    def dist(self, p1, p2):
        return (p2[1] - p1[1]) * (p2[1] - p1[1]) + (p2[0] - p1[0]) * (
            p2[0] - p1[0]
        )

    def validSquare(self, p1, p2, p3, p4):
        p = [p1, p2, p3, p4]
        p.sort(key=lambda l: (l[0], l[1]))
        return (
            self.dist(p[0], p[1]) != 0
            and self.dist(p[0], p[1]) == self.dist(p[1], p[3])
            and self.dist(p[1], p[3]) == self.dist(p[3], p[2])
            and self.dist(p[3], p[2]) == self.dist(p[2], p[0])
            and self.dist(p[0], p[3]) == self.dist(p[1], p[2])
        )
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0593_ValidSquare_Approach3.py`](./Solution0593_ValidSquare_Approach3.py)

```python
class Solution0593_ValidSquare_Approach3:
    def dist(self, p1, p2):
        return (p2[1] - p1[1]) * (p2[1] - p1[1]) + (p2[0] - p1[0]) * (
            p2[0] - p1[0]
        )

    def check(self, p1, p2, p3, p4):
        return (
            self.dist(p1, p2) > 0
            and self.dist(p1, p3) > 0
            and self.dist(p1, p2) == self.dist(p2, p3)
            and self.dist(p2, p3) == self.dist(p3, p4)
            and self.dist(p3, p4) == self.dist(p4, p1)
            and self.dist(p1, p3) == self.dist(p2, p4)
        )

    def validSquare(self, p1, p2, p3, p4):
        return (
            self.check(p1, p2, p3, p4)
            or self.check(p1, p3, p2, p4)
            or self.check(p1, p2, p4, p3)
        )
```
