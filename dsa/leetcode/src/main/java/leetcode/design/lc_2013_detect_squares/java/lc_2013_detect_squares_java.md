<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2013 — Detect Squares

### *Design & Data Structures · Array, Hash Table, Design, Counting, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2013** | 🟡 Medium | Array, Hash Table, Design, Counting, Data Stream | [`Solution2013_DetectSquares_Approach1.java`](./Solution2013_DetectSquares_Approach1.java) · [`Solution2013_DetectSquares_Approach2.java`](./Solution2013_DetectSquares_Approach2.java) | [Open Problem](https://leetcode.com/problems/detect-squares/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_2013_detect_squares_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Diagonal Corner + 3 Conditions | Simple & Explained — [`Solution2013_DetectSquares_Approach1.java`](./Solution2013_DetectSquares_Approach1.java)

#### 📝 Explanation

**Intuition**

When we are given a query point (`x, y`), consider it as **one corner of the square**.

Instead of trying to find the other 3 corners directly, we can make the problem easier:

- **Pick another existing point and check whether it can be the diagonally opposite corner of the query point.**

For two points to be opposite corners of an axis-aligned square, they must satisfy:

In other words:

For example:

Their distances are:

Therefore, they can be diagonal corners of a square.

The other two corners are then automatically determined:

So we simply check whether those two points exist.

**Approach**

**Step 1: Store unique points**

We maintain two structures:

`list`

Stores each **unique coordinate** only.

For example, if we add:

then:

list:

This prevents us from checking the same coordinate repeatedly.

`countMap`

Stores the frequency of every point:

This is important because **duplicate points count as different choices**.

**Step 2: For every unique point, treat it as the diagonal**

For query:

iterate through every point `P` in `list`.

Check:

This ensures the diagonal has positive width and height.

Then:

ensures the diagonal belongs to a square.

**Step 3: Calculate the other two corners**

If:

the remaining corners must be:

In our code:

**Step 4: Count the possible combinations**

If all three required points exist, multiply their frequencies:

Why multiply?

Suppose:

Then there are:

different ways to choose those three points.

**Example**

Suppose the query is:

and the stored point is:

We check:

So it is a valid diagonal.

The other corners are:

Therefore:

If all three points exist, we add their frequency product to the answer.

**The core idea to remember**

Don't memorize the code. Remember this:

- **For the query point, try every existing point as its diagonal. If the X-distance equals the Y-distance, calculate the other two corners and check whether they exist.**

So the mental formula is:

That's the entire algorithm behind your solution.

**Complexity**

- Time complexity: O(N)

- Space complexity: O(N)

_Explanation source: [original post](https://leetcode.com/problems/detect-squares/solutions/8513280/)_

```java
import java.util.*;

public class Solution2013_DetectSquares_Approach1 {
    class DetectSquares {
    
        List<int[]> list;
        Map<String, Integer> countMap;
    
        public DetectSquares() {
            list = new ArrayList<>();
            countMap = new HashMap<>();
        }
        
        public void add(int[] point) {
            String s = point[0] + "," + point[1];
            if (countMap.containsKey(s)) {
                countMap.put(s, countMap.get(s) + 1);
            } else {
                countMap.put(s, 1);
                list.add(point);
            }
        }
        
        public int count(int[] point) {
    
            int currentX = point[0];
            int currentY = point[1];
            int result = 0;
    
            for (int[] p : list) {
                if (p[0] != currentX && p[1] != currentY 
                    && Math.abs(p[0] - currentX) == Math.abs(p[1] - currentY)) {
    
                    String otherPoint1 = currentX + "," + p[1];
                    String otherPoint2 = p[0] + "," + currentY;
                    String currentPoint = p[0] + "," + p[1];
    
                    result += countMap.getOrDefault(otherPoint1, 0) 
                            * countMap.getOrDefault(otherPoint2, 0) 
                            * countMap.getOrDefault(currentPoint, 0);
                }
            }
            return result;
        }
    }
    
    /**
     * Your DetectSquares object will be instantiated and called as such:
     * DetectSquares obj = new DetectSquares();
     * obj.add(point);
     * int param_2 = obj.count(point);
     */
    
     ⭐ Please upvote if you found this solution helpful!
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2013_DetectSquares_Approach2.java`](./Solution2013_DetectSquares_Approach2.java)

```java
import java.util.*;

public class Solution2013_DetectSquares_Approach2 {
    // https://leetcode.com/submissions/detail/761120641/
    class DetectSquares {
    
        private Integer[][] matrix;
    
        public DetectSquares() {
            matrix = new Integer[1001][1001];
        }
    
        public void add(int[] point) {
            if (matrix[point[0]][point[1]] == null) {
                matrix[point[0]][point[1]] = 1;
            } else {
                matrix[point[0]][point[1]] = matrix[point[0]][point[1]] + 1;
            }
        }
    
        public int count(int[] point) {
            int currentSquareCount = 0;
            int currentPointCount = 1;
            int startRow = point[0];
            int startCol = point[1];
            int curRow = point[0];
            int curCol = point[1];
    
            while (curRow != 0 && curCol != 0) {
                curRow--;
                curCol--;
                if (
                    matrix[curRow][curCol] != null &&
                    matrix[startRow][curCol] != null &&
                    matrix[curRow][startCol] != null
                ) {
                    currentSquareCount =
                        currentSquareCount +
                        (
                            currentPointCount *
                            matrix[curRow][curCol] *
                            matrix[startRow][curCol] *
                            matrix[curRow][startCol]
                        );
                }
            }
    
            curRow = point[0];
            curCol = point[1];
            while (curRow != 1000 && curCol != 1000) {
                curRow++;
                curCol++;
                if (
                    matrix[curRow][curCol] != null &&
                    matrix[startRow][curCol] != null &&
                    matrix[curRow][startCol] != null
                ) {
                    currentSquareCount =
                        currentSquareCount +
                        (
                            currentPointCount *
                            matrix[curRow][curCol] *
                            matrix[startRow][curCol] *
                            matrix[curRow][startCol]
                        );
                }
            }
    
            curRow = point[0];
            curCol = point[1];
            while (curRow != 0 && curCol != 1000) {
                curRow--;
                curCol++;
                if (
                    matrix[curRow][curCol] != null &&
                    matrix[startRow][curCol] != null &&
                    matrix[curRow][startCol] != null
                ) {
                    currentSquareCount =
                        currentSquareCount +
                        (
                            currentPointCount *
                            matrix[curRow][curCol] *
                            matrix[startRow][curCol] *
                            matrix[curRow][startCol]
                        );
                }
            }
    
            curRow = point[0];
            curCol = point[1];
            while (curRow != 1000 && curCol != 0) {
                curRow++;
                curCol--;
                if (
                    matrix[curRow][curCol] != null &&
                    matrix[startRow][curCol] != null &&
                    matrix[curRow][startCol] != null
                ) {
                    currentSquareCount =
                        currentSquareCount +
                        (
                            currentPointCount *
                            matrix[curRow][curCol] *
                            matrix[startRow][curCol] *
                            matrix[curRow][startCol]
                        );
                }
            }
    
            return currentSquareCount;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2013_DetectSquares_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_2013_detect_squares/java/Solution2013_DetectSquares_Approach1Test.java)
- [`Solution2013_DetectSquares_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_2013_detect_squares/java/Solution2013_DetectSquares_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
