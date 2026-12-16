[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1620 — Coordinate With Maximum Network Quality (Python)

## 📖 Problem Statement

You are given an array of network towers `towers`, where `towers[i] = [x_i, y_i, q_i]` denotes the `i^th` network tower with location `(x_i, y_i)` and quality factor `q_i`. All the coordinates are **integral coordinates** on the X-Y plane, and the distance between the two coordinates is the **Euclidean distance**.

You are also given an integer `radius` where a tower is **reachable** if the distance is **less than or equal to** `radius`. Outside that distance, the signal becomes garbled, and the tower is **not reachable**.

The signal quality of the `i^th` tower at a coordinate `(x, y)` is calculated with the formula `⌊q_i / (1 + d)⌋`, where `d` is the distance between the tower and the coordinate. The **network quality** at a coordinate is the sum of the signal qualities from all the **reachable** towers.

Return _the array_`[c_x, c_y]`_representing the**integral** coordinate _`(c_x, c_y)`_where the**network quality** is maximum. If there are multiple coordinates with the same **network quality** , return the lexicographically minimum **non-negative** coordinate._

**Note:**

  * A coordinate `(x1, y1)` is lexicographically smaller than `(x2, y2)` if either: 
    * `x1 < x2`, or
    * `x1 == x2` and `y1 < y2`.
  * `⌊val⌋` is the greatest integer less than or equal to `val` (the floor function).



**Example 1:**

![](../java/images/lc_1620_coordinate_with_maximum_network_quality_img1.png)
    
    
    **Input:** towers = [[1,2,5],[2,1,7],[3,1,9]], radius = 2
    **Output:** [2,1]
    **Explanation:** At coordinate (2, 1) the total quality is 13.
    - Quality of 7 from (2, 1) results in ⌊7 / (1 + sqrt(0)⌋ = ⌊7⌋ = 7
    - Quality of 5 from (1, 2) results in ⌊5 / (1 + sqrt(2)⌋ = ⌊2.07⌋ = 2
    - Quality of 9 from (3, 1) results in ⌊9 / (1 + sqrt(1)⌋ = ⌊4.5⌋ = 4
    No other coordinate has a higher network quality.

**Example 2:**
    
    
    **Input:** towers = [[23,11,21]], radius = 9
    **Output:** [23,11]
    **Explanation:** Since there is only one tower, the network quality is highest right at the tower's location.
    

**Example 3:**
    
    
    **Input:** towers = [[1,2,13],[2,1,7],[0,1,9]], radius = 2
    **Output:** [1,2]
    **Explanation:** Coordinate (1, 2) has the highest network quality.
    

**Constraints:**

  * `1 <= towers.length <= 50`
  * `towers[i].length == 3`
  * `0 <= x_i, y_i, q_i <= 50`
  * `1 <= radius <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach1_test.py`](../../../../../../test/python/arrays/lc_1620_coordinate_with_maximum_network_quality/Solution1620_CoordinateWithMaximumNetworkQuality_Approach1_test.py) · [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach2_test.py`](../../../../../../test/python/arrays/lc_1620_coordinate_with_maximum_network_quality/Solution1620_CoordinateWithMaximumNetworkQuality_Approach2_test.py) · [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach3_test.py`](../../../../../../test/python/arrays/lc_1620_coordinate_with_maximum_network_quality/Solution1620_CoordinateWithMaximumNetworkQuality_Approach3_test.py)

### 🐍 Python 1: Simple Python Solution - Beginner Friendly  — [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach1.py`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/coordinate-with-maximum-network-quality/solutions/8633523/)_

```python
import math 
from itertools import product 
class Solution1620_CoordinateWithMaximumNetworkQuality_Approach1:
    def bestCoordinate(self, towers: list[list[int]], radius: int) -> list[int]:
        best, highest = [0, 0], -1

        for i, j in product(range(51), range(51)): 
            score = 0 
            for x, y, q in towers: 
                dist = ((i - x) ** 2 + (j - y) ** 2) ** 0.5
                if dist > radius: continue 
                score += math.floor(q / (1 + dist))

            if score > highest:
                  highest, best = score, [i, j]


        return best
```

### 🐍 Python 2: Python Medium — [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach2.py`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach2.py)

```python
class Solution1620_CoordinateWithMaximumNetworkQuality_Approach2:
    def bestCoordinate(self, towers: List[List[int]], radius: int) -> List[int]:
        '''
        brute force works

        for each coord 0<=x<=50, 0<=y<=50

        for each tower

        '''
        coords = [[0] * 51 for _ in range(51)]

        for i in range(51):
            for j in range(51):
                for x, y, q in towers:
                    d = sqrt(abs(x-i)**2+abs(y-j)**2)
                    if d > radius:
                        continue
                    coords[i][j] += q // (1+d)


        mx = 0
        for row in coords:
            mx = max(mx, max(row))






        for i in range(51):
            for j in range(51):
                if coords[i][j]==mx:
                    return [i, j]
```

### 🐍 Python 3: Py3 Flood Fill Standard DFS/BFS Solution — [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach3.py`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach3.py)

#### 📝 Explanation

**Intuition and Approach**

'''
1620. Coordinate With Maximum Network Quality
URL := https://leetcode.com/problems/coordinate-with-maximum-network-quality/description/

Approach, Constraints, and Intuition :
50 towers at worst
Grid dimensinos at worst 50x50

For each integral coordinate, excecute BFS/DFS until we hit a radius at a given distance
Or flood fill instead, from each tower, and add value at each unvisted cell
'''

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/coordinate-with-maximum-network-quality/solutions/6498548/)_

```python
class Solution1620_CoordinateWithMaximumNetworkQuality_Approach3:

    def floodFill(self, tower:List[int], grid:List[List[int]], visited:List[List[bool]], radius:int):
        [tR,tC,quality] = tower
        queue = [[tR,tC]]
        dirs = [
            [-1,0],
            [1,0],
            [0,-1],
            [0,1]
        ]
        while(len(queue) > 0):
            [curR,curC] = queue[0]
            del queue[0]
            if(visited[curR][curC] == False):
                visited[curR][curC] = True
                dist = sqrt(pow((curR - tR),2) + pow((curC - tC),2))
                if(dist <= radius):
                    score = abs(quality / (1 + dist))
                    grid[curR][curC] += math.floor(score)
                for [dx,dy] in dirs:
                    childR = curR + dx
                    childC = curC + dy
                    if(self.isInBounds(childR,childC,grid)):
                        child = [childR,childC]
                        queue.append(child)

    def isInBounds(self, x:int,y:int,grid:List[List[int]]) -> bool:
        return ((0 <= x and x < len(grid)) and (0 <= y and y < len(grid[0])))

    # Close -> missing a few test cases oh gosh

    def bestCoordinate(self, towers: List[List[int]], radius: int) -> List[int]:
        # [1] Standard flood fill algorithm
        m = 51
        n = 51
        grid = [[0 for j in range(n)] for i in range(m)]
        for tower in towers:
            visited = [[False for j in range(n)] for i in range(m)]
            self.floodFill(tower,grid, visited, radius)
        # [2] Modularizable -> get the best coordinate
        bestCoord = [float('inf'),float('inf')]
        bestQuality = 0
        for r in range(m):
            for c in range(n):
                cellQuality = grid[r][c]
                if(cellQuality > bestQuality):
                    bestQuality = cellQuality
                    bestCoord[0] = r
                    bestCoord[1] = c
                elif(cellQuality == bestQuality):
                    bestQuality = cellQuality
                    if(r < bestCoord[0]):
                        bestCoord[0] = r
                        bestCoord[1] = c
                    elif(r == bestCoord[0] and c < bestCoord[1]):
                        bestCoord[0] = r
                        bestCoord[1] = c
        return bestCoord
```
