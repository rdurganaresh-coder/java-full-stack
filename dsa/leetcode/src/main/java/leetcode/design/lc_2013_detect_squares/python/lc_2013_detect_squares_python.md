[← Back to Design & Data Structures](../../README.md)

# 🧩 #2013 — Detect Squares (Python)

## 📖 Problem Statement

You are given a stream of points on the X-Y plane. Design an algorithm that:

  * **Adds** new points from the stream into a data structure. **Duplicate** points are allowed and should be treated as different points.
  * Given a query point, **counts** the number of ways to choose three points from the data structure such that the three points and the query point form an **axis-aligned square** with **positive area**.



An **axis-aligned square** is a square whose edges are all the same length and are either parallel or perpendicular to the x-axis and y-axis.

Implement the `DetectSquares` class:

  * `DetectSquares()` Initializes the object with an empty data structure.
  * `void add(int[] point)` Adds a new point `point = [x, y]` to the data structure.
  * `int count(int[] point)` Counts the number of ways to form **axis-aligned squares** with point `point = [x, y]` as described above.



**Example 1:**

![](../java/images/lc_2013_detect_squares_img1.png)
    
    
    **Input**
    ["DetectSquares", "add", "add", "add", "count", "count", "add", "count"]
    [[], [[3, 10]], [[11, 2]], [[3, 2]], [[11, 10]], [[14, 8]], [[11, 2]], [[11, 10]]]
    **Output**
    [null, null, null, null, 1, 0, null, 2]
    
    **Explanation**
    DetectSquares detectSquares = new DetectSquares();
    detectSquares.add([3, 10]);
    detectSquares.add([11, 2]);
    detectSquares.add([3, 2]);
    detectSquares.count([11, 10]); // return 1. You can choose:
                                   //   - The first, second, and third points
    detectSquares.count([14, 8]);  // return 0. The query point cannot form a square with any points in the data structure.
    detectSquares.add([11, 2]);    // Adding duplicate points is allowed.
    detectSquares.count([11, 10]); // return 2. You can choose:
                                   //   - The first, second, and third points
                                   //   - The first, third, and fourth points
    

**Constraints:**

  * `point.length == 2`
  * `0 <= x, y <= 1000`
  * At most `3000` calls **in total** will be made to `add` and `count`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2013_DetectSquares_Approach1_test.py`](../../../../../../test/python/design/lc_2013_detect_squares/Solution2013_DetectSquares_Approach1_test.py) · [`Solution2013_DetectSquares_Approach2_test.py`](../../../../../../test/python/design/lc_2013_detect_squares/Solution2013_DetectSquares_Approach2_test.py) · [`Solution2013_DetectSquares_Approach3_test.py`](../../../../../../test/python/design/lc_2013_detect_squares/Solution2013_DetectSquares_Approach3_test.py)

### 🐍 Python 1: Concise 12-line Python Solution | 75ms | Clean & Efficient — [`Solution2013_DetectSquares_Approach1.py`](./Solution2013_DetectSquares_Approach1.py)

#### 📝 Explanation

**Intuition**

We want to detect all axis-aligned squares efficiently. For that, we only need to store the frequency of every point added. When querying, the diagonal condition (abs(px - x) == abs(py - y)) guarantees we’re looking at valid corners, and we can multiply frequencies of the remaining two sides.
**Approach**

Use defaultdict(int) to store point frequencies.

For every query (px, py):

Iterate through all points (x, y) in self.squares.

Check if (x, y) forms a diagonal with (px, py).

If yes, count squares using:
freq[(x, y)] * freq[(x, py)] * freq[(px, y)].

Optimization: directly iterate over self.squares.items() (safe since no mutation inside loop).
**Complexity**

- Time complexity:
add → O(1)
count → O(N) where N = number of unique points stored.
- Space complexity:
O(N) for storing point frequencies.

_Explanation source: [original post](https://leetcode.com/problems/detect-squares/solutions/7142221/)_

```python
from collections import defaultdict

class DetectSquares:
    def __init__(self):
        self.squares = defaultdict(int)

    def add(self, point: List[int]) -> None:
        self.squares[tuple(point)] += 1

    def count(self, point: List[int]) -> int:
        result = 0
        px, py = point
        for (x, y), cnt in self.squares.items():
            if abs(py - y) == abs(px - x) and (py != y and px != x):
                result += cnt * self.squares.get((x, py), 0) * self.squares.get((px, y), 0)
        return result
```

### 🐍 Python 2: Notes for myself — [`Solution2013_DetectSquares_Approach2.py`](./Solution2013_DetectSquares_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We can solve this by checking in count() if the difference between diagonal points length and height is same or not. Later, we can update output variable res by multiplying the counts for the rest of the points to get the number of squares.

**Approach**

<!-- Describe your approach to solving the problem. -->
In the constructor function, Initialize self.pts = []. Initialize self.ptsCount = defaultdict(int).

In the add(), Append point to self.pts. Update self.ptsCount[tuple(point)] += 1.

In the count(), Initialize output variable res to 0. Initialize px, py to values from point. Iterate for x, y in self.pts. Check if(abs(py - y) != abs(px - x) or x == px or y == py). This checks if the diagonal points can't be of a square (difference in length and height is different, should be same for squares) and if they aren't the same point. If true, continue. After checking, Update res += self.ptsCount[(x, py)] * self.ptsCount[(px, y)]. This works because if theres duplicate points it will reflect on that formula. After iterating, return res.

**Complexity**

- Time complexity: O(1) for add(), O(n) for count()
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/detect-squares/solutions/6601450/)_

```python
class DetectSquares:

    def __init__(self):
        #Initialize self.pts = []
        self.pts = []
        #Initialize self.ptsCount = defaultdict(int)
        self.ptsCount = defaultdict(int)

    def add(self, point: List[int]) -> None:
        #Append point to self.pts
        self.pts.append(point)
        #Update self.ptsCount[tuple(point)] += 1
        self.ptsCount[tuple(point)] += 1

    def count(self, point: List[int]) -> int:
        #Initialize output variable res to 0
        res = 0
        #Initialize px, py to values from point
        px, py = point

        #Iterate for x, y in self.pts
        for x, y in self.pts:
            #Check if(abs(py - y) != abs(px - x) or x == px or y == py). This checks if the diagonal points can't be of a square (difference in length and height is different, should be same for squares) and if they aren't the same point
            if(abs(py - y) != abs(px - x) or x == px or y == py):
                #continue
                continue
            #Update res += self.ptsCount[(x, py)] * self.ptsCount[(px, y)]. This works because if theres duplicate points it will reflect on that formula
            res += self.ptsCount[(x, py)] * self.ptsCount[(px, y)]

        #return res
        return res


# Your DetectSquares object will be instantiated and called as such:
# obj = DetectSquares()
# obj.add(point)
# param_2 = obj.count(point)
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution2013_DetectSquares_Approach3.py`](./Solution2013_DetectSquares_Approach3.py)

```python
from collections import defaultdict, Counter

class DetectSquares:

    def __init__(self):
        self.rows = defaultdict(Counter)

    def add(self, point: List[int]) -> None:
        x, y = point
        self.rows[y][x] += 1

    def count(self, point: List[int]) -> int:
        qx, qy = point
        cnt = 0
        row = self.rows[qy]
        for x2, c in row.items():
            if x2 == qx:
                continue
            d = x2 - qx
            cnt += c * self.rows[qy + d][qx] * self.rows[qy + d][x2]
            cnt += c * self.rows[qy - d][qx] * self.rows[qy - d][x2]
        return cnt
```
