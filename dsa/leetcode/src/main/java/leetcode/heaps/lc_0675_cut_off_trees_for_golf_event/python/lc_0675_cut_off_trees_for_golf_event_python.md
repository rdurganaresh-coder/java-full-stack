[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #675 — Cut Off Trees for Golf Event (Python)

## 📖 Problem Statement

You are asked to cut off all the trees in a forest for a golf event. The forest is represented as an `m x n` matrix. In this matrix:

  * `0` means the cell cannot be walked through.
  * `1` represents an empty cell that can be walked through.
  * A number greater than `1` represents a tree in a cell that can be walked through, and this number is the tree's height.



In one step, you can walk in any of the four directions: north, east, south, and west. If you are standing in a cell with a tree, you can choose whether to cut it off.

You must cut off the trees in order from shortest to tallest. When you cut off a tree, the value at its cell becomes `1` (an empty cell).

Starting from the point `(0, 0)`, return _the minimum steps you need to walk to cut off all the trees_. If you cannot cut off all the trees, return `-1`.

**Note:** The input is generated such that no two trees have the same height, and there is at least one tree needs to be cut off.

**Example 1:**

![](../java/images/lc_0675_cut_off_trees_for_golf_event_img1.jpg)
    
    
    **Input:** forest = [[1,2,3],[0,0,4],[7,6,5]]
    **Output:** 6
    **Explanation:** Following the path above allows you to cut off the trees from shortest to tallest in 6 steps.
    

**Example 2:**

![](../java/images/lc_0675_cut_off_trees_for_golf_event_img2.jpg)
    
    
    **Input:** forest = [[1,2,3],[0,0,0],[7,6,5]]
    **Output:** -1
    **Explanation:** The trees in the bottom row cannot be accessed as the middle row is blocked.
    

**Example 3:**
    
    
    **Input:** forest = [[2,3,4],[0,0,5],[8,7,6]]
    **Output:** 6
    **Explanation:** You can follow the same path as Example 1 to cut off all the trees.
    Note that you can cut off the first tree at (0, 0) before making any steps.
    

**Constraints:**

  * `m == forest.length`
  * `n == forest[i].length`
  * `1 <= m, n <= 50`
  * `0 <= forest[i][j] <= 10^9`
  * Heights of all trees are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0675_CutOffTreesForGolfEvent_Approach1_test.py`](../../../../../../test/python/heaps/lc_0675_cut_off_trees_for_golf_event/Solution0675_CutOffTreesForGolfEvent_Approach1_test.py) · [`Solution0675_CutOffTreesForGolfEvent_Approach2_test.py`](../../../../../../test/python/heaps/lc_0675_cut_off_trees_for_golf_event/Solution0675_CutOffTreesForGolfEvent_Approach2_test.py) · [`Solution0675_CutOffTreesForGolfEvent_Approach3_test.py`](../../../../../../test/python/heaps/lc_0675_cut_off_trees_for_golf_event/Solution0675_CutOffTreesForGolfEvent_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0675_CutOffTreesForGolfEvent_Approach1.py`](./Solution0675_CutOffTreesForGolfEvent_Approach1.py)

```python
class Solution0675_CutOffTreesForGolfEvent_Approach1(object):
    def cutOffTree(self, forest):
        trees = sorted((v, r, c) for r, row in enumerate(forest)
                       for c, v in enumerate(row) if v > 1)
        sr = sc = ans = 0
        for _, tr, tc in trees:
            d = dist(forest, sr, sc, tr, tc)
            if d < 0: return -1
            ans += d
            sr, sc = tr, tc
        return ans
```

### 🐍 Python 2: BFS & PriorityQueue - w/ comments and prints for visualization — [`Solution0675_CutOffTreesForGolfEvent_Approach2.py`](./Solution0675_CutOffTreesForGolfEvent_Approach2.py)

#### 📝 Explanation

**Approach**

Have priority queue that stores (height,x,y) for each tree in order of min to max.
Use BFS to find the next available smallest height in priority queue.

**Complexity**

Let m=len(forest), n=len(forest[0]), N=m*n

Time: O(N^2) - 692ms (45.50%)
- N^2: N for each BFS search between two elements. The priority queue can have N elements. In total, this is N^2.
- NlogN for building the priority queue, but it gets dominated by N^2.

Space: O(N) - 14.9MB (56.88%)
For storing elements in the priority queue.

_Explanation source: [original post](https://leetcode.com/problems/cut-off-trees-for-golf-event/solutions/1033258/)_

```python
from typing import List 
import heapq
import collections
import numpy as np #for printing
class Solution0675_CutOffTreesForGolfEvent_Approach2:
    def cutOffTree(self, forest: List[List[int]]) -> int:
        #print("forest at start: \n{}".format(np.array(forest)))
        m = len(forest)
        n = len(forest[0])

        # Store all trees in priority queue in (height,x,y) format
        pq = []
        for x in range(m):
            for y in range(n):
                height = forest[x][y]
                if height > 1:
                    heapq.heappush(pq,(height,x,y))
        #print("heap: {}".format(pq))

        # Takes in starting position and next tree position, returns min steps to get to that next tree position
        def bfs(x,y,nextX,nextY) -> int:
            queue = collections.deque([(x,y,0)])
            seen = {(x,y)}
            #print("starting at: ({},{})".format(x,y))
            # Keep BFS searching until we find target tree or tried all paths
            while queue:
                x,y,steps = queue.popleft()

                if x == nextX and y == nextY:
                    # Found the next tree, chop it down and return depth
                    forest[x][y] = 1
                    #print("ending at: ({},{}) after {} steps".format(x,y,steps))
                    return steps

                # Append adjacent nodes (if they are a valid position i.e. height >= 1, within bounds of forest, and not already used)
                for dx,dy in [(-1,0),(0,1),(0,-1),(1,0)]:
                    adjX,adjY = x+dx, y+dy
                    if (0 <= adjX < m and 0 <= adjY < n) and (forest[adjX][adjY] >= 1) and ((adjX,adjY) not in seen):
                        # if (nextX,nextY) == (0,0):
                        #     #print("seen for reaching {},{}: {}".format(nextX,nextY,seen))
                        #     print("queue: {}".format(queue))
                        queue.append((adjX,adjY,steps+1))
                        seen.add((adjX,adjY))
                #print("seen: {}".format(seen))

            # No such path exists
            return -1

        # Start from 0,0 and have next be the first smallest tree, and use BFS for the others
        x,y = 0,0
        steps = 0
        # While there are still trees to cut
        while pq:
            _,nextX,nextY = heapq.heappop(pq)

            # Find the shortest path to the next tree
            shortestPath = bfs(x,y,nextX,nextY)
            if shortestPath == -1:
                #print("forest: \n{}".format(np.array(forest)))
                return -1
            steps += shortestPath
            #print("total steps taken: {}".format(steps))
            x,y = nextX,nextY

        #print("forest at end: \n{}".format(np.array(forest)))
        return steps
```

### 🐍 Python 3: BFS  + MinHeap  — [`Solution0675_CutOffTreesForGolfEvent_Approach3.py`](./Solution0675_CutOffTreesForGolfEvent_Approach3.py)

#### 📝 Explanation

**Intuition**

The key insight is that we need to cut trees in order from shortest to tallest, and we need to calculate the minimum walking distance between each tree. This becomes a pathfinding problem where we use BFS to find the shortest path between consecutive trees.

Think of it as a delivery route optimization: we have a specific order we must visit locations (trees by height), and we want to minimize the total walking distance. Since we can't walk through obstacles (cells with 0), we need to find valid paths using BFS.

**Approach**

1. **Collect and Sort Trees**: First, we scan the entire forest to find all trees (cells > 1) and store them in a min-heap sorted by height. This ensures we process trees from shortest to tallest.

2. **BFS Pathfinding**: For each pair of consecutive locations (current position → next tree), we use BFS to find the shortest path. BFS guarantees the minimum number of steps since each step has equal weight.

3. **Validate Reachability**: If we can't reach any tree in our sequence, return -1. Otherwise, accumulate the total steps needed.

4. **Track Position**: After cutting each tree, update our current position to that tree's location for the next pathfinding iteration.

The algorithm essentially becomes: "Find shortest path from start to first tree, then from first tree to second tree, and so on..."

**Complexity**

- Time complexity: $$O(m^2 \cdot n^2 \cdot \log(k))$$
  - We have k trees to process, sorting them takes O(k log k)
  - For each tree, BFS takes O(m × n) in worst case
  - Total: O(k × m × n + k log k) ≈ O(m^2 × n^2) since k ≤ m × n

- Space complexity: $$O(m \cdot n)$$
  - BFS queue and visited set can contain up to m × n cells
  - Min-heap stores at most m × n trees
  - Overall space is dominated by O(m × n)

**Key Insights**

• **Order Matters**: The constraint to cut trees from shortest to tallest transforms this from a simple pathfinding problem into a traveling salesman variant with a fixed order.

• **BFS for Shortest Path**: Since all moves have equal cost (1 step), BFS naturally finds the minimum steps between any two points in an unweighted grid.

• **Early Termination**: If any tree is unreachable, we can immediately return -1 without processing remaining trees, saving computation time.

• **Heap Efficiency**: Using a min-heap to sort trees by height is more efficient than sorting a full array, especially when we might terminate early due to unreachable trees.

_Explanation source: [original post](https://leetcode.com/problems/cut-off-trees-for-golf-event/solutions/6815292/)_

```python
class Solution0675_CutOffTreesForGolfEvent_Approach3:
    def cutOffTree(self, forest: List[List[int]]) -> int:
        rows, cols = len(forest), len(forest[0])

        # Check if starting position is blocked
        if forest[0][0] == 0:
            return -1

        def findShortestPath(startRow, startCol, targetRow, targetCol):
            """Use BFS to find minimum steps between two points"""
            queue = deque([(startRow, startCol, 0)])
            visited = set()
            visited.add((startRow, startCol))
            directions = [(-1, 0), (0, -1), (0, 1), (1, 0)]  # up, left, right, down

            while queue:
                currentRow, currentCol, steps = queue.popleft()

                # Found target location
                if currentRow == targetRow and currentCol == targetCol:
                    return steps

                # Explore all 4 directions
                for deltaRow, deltaCol in directions:
                    newRow, newCol = currentRow + deltaRow, currentCol + deltaCol

                    # Check bounds, walkability, and if not visited
                    if (0 <= newRow < rows and 0 <= newCol < cols and 
                        forest[newRow][newCol] > 0 and (newRow, newCol) not in visited):
                        queue.append((newRow, newCol, steps + 1))
                        visited.add((newRow, newCol))

            return -1  # Target unreachable

        # Collect all trees and sort by height using min-heap
        treeHeap = []
        for row in range(rows):
            for col in range(cols):
                if forest[row][col] > 1:
                    heapq.heappush(treeHeap, (forest[row][col], row, col))

        totalSteps = 0
        currentRow, currentCol = 0, 0  # Start at top-left corner

        # Process trees in order from shortest to tallest
        while treeHeap:
            treeHeight, targetRow, targetCol = heapq.heappop(treeHeap)
            stepsToTree = findShortestPath(currentRow, currentCol, targetRow, targetCol)

            if stepsToTree == -1:
                return -1  # Cannot reach this tree

            totalSteps += stepsToTree
            currentRow, currentCol = targetRow, targetCol  # Update position after cutting tree

        return totalSteps
```
