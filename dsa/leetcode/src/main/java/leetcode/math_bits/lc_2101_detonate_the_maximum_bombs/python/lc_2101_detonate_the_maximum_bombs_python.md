[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2101 — Detonate the Maximum Bombs (Python)

## 📖 Problem Statement

You are given a list of bombs. The **range** of a bomb is defined as the area where its effect can be felt. This area is in the shape of a **circle** with the center as the location of the bomb.

The bombs are represented by a **0-indexed** 2D integer array `bombs` where `bombs[i] = [x_i, y_i, r_i]`. `x_i` and `y_i` denote the X-coordinate and Y-coordinate of the location of the `i^th` bomb, whereas `r_i` denotes the **radius** of its range.

You may choose to detonate a **single** bomb. When a bomb is detonated, it will detonate **all bombs** that lie in its range. These bombs will further detonate the bombs that lie in their ranges.

Given the list of `bombs`, return _the**maximum** number of bombs that can be detonated if you are allowed to detonate **only one** bomb_.

**Example 1:**

![](../java/images/lc_2101_detonate_the_maximum_bombs_img1.png)
    
    
    **Input:** bombs = [[2,1,3],[6,1,4]]
    **Output:** 2
    **Explanation:**
    The above figure shows the positions and ranges of the 2 bombs.
    If we detonate the left bomb, the right bomb will not be affected.
    But if we detonate the right bomb, both bombs will be detonated.
    So the maximum bombs that can be detonated is max(1, 2) = 2.
    

**Example 2:**

![](../java/images/lc_2101_detonate_the_maximum_bombs_img2.png)
    
    
    **Input:** bombs = [[1,1,5],[10,10,5]]
    **Output:** 1
    **Explanation:** Detonating either bomb will not detonate the other bomb, so the maximum number of bombs that can be detonated is 1.
    

**Example 3:**

![](../java/images/lc_2101_detonate_the_maximum_bombs_img3.png)
    
    
    **Input:** bombs = [[1,2,3],[2,3,1],[3,4,2],[4,5,3],[5,6,4]]
    **Output:** 5
    **Explanation:**
    The best bomb to detonate is bomb 0 because:
    - Bomb 0 detonates bombs 1 and 2. The red circle denotes the range of bomb 0.
    - Bomb 2 detonates bomb 3. The blue circle denotes the range of bomb 2.
    - Bomb 3 detonates bomb 4. The green circle denotes the range of bomb 3.
    Thus all 5 bombs are detonated.
    

**Constraints:**

  * `1 <= bombs.length <= 100`
  * `bombs[i].length == 3`
  * `1 <= x_i, y_i, r_i <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2101_DetonateTheMaximumBombs_test.py`](../../../../../../test/python/math_bits/lc_2101_detonate_the_maximum_bombs/Solution2101_DetonateTheMaximumBombs_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution2101_DetonateTheMaximumBombs.py`](./Solution2101_DetonateTheMaximumBombs.py)

```python
class Solution2101_DetonateTheMaximumBombs:

    def maximumDetonation(self, bombs: List[List[int]]) -> int:

        n = len(bombs)

        graph = [[] for _ in range(n)]



        for i in range(n):

            for j in range(n):

                if i != j:

                    x1, y1, r1 = bombs[i]

                    x2, y2, _ = bombs[j]



                    dst = sqrt((x1 - x2) ** 2 + (y1 - y2) ** 2)



                    if dst <= r1:

                        graph[i].append(j)



        def dfs(node, vis):

            vis[node] = True

            count = 1



            for nbh in graph[node]:

                if not vis[nbh]:

                    count += dfs(nbh, vis)

                    

            return count



        detonated = 0



        for i in range(n):

            visited = [False] * n

            detonated = max(detonated, dfs(i, visited))

        

        return detonated
```
