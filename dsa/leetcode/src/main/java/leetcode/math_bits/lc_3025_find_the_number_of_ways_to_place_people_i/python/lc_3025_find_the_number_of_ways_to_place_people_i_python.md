[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3025 — Find the Number of Ways to Place People I (Python)

## 📖 Problem Statement

You are given a 2D array `points` of size `n x 2` representing integer coordinates of some points on a 2D plane, where `points[i] = [x_i, y_i]`.

Count the number of pairs of points `(A, B)`, where

  * `A` is on the **upper left** side of `B`, and
  * there are no other points in the rectangle (or line) they make (**including the border**), except for the points `A` and `B`.



Return the count.

**Example 1:**

**Input:** points = [[1,1],[2,2],[3,3]]

**Output:** 0

**Explanation:**

![](../java/images/lc_3025_find_the_number_of_ways_to_place_people_i_img1.png)

There is no way to choose `A` and `B` such that `A` is on the upper left side of `B`.

**Example 2:**

**Input:** points = [[6,2],[4,4],[2,6]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3025_find_the_number_of_ways_to_place_people_i_img2.jpg)

  * The left one is the pair `(points[1], points[0])`, where `points[1]` is on the upper left side of `points[0]` and the rectangle is empty.
  * The middle one is the pair `(points[2], points[1])`, same as the left one it is a valid pair.
  * The right one is the pair `(points[2], points[0])`, where `points[2]` is on the upper left side of `points[0]`, but `points[1]` is inside the rectangle so it's not a valid pair.



**Example 3:**

**Input:** points = [[3,1],[1,3],[1,1]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3025_find_the_number_of_ways_to_place_people_i_img3.jpg)

  * The left one is the pair `(points[2], points[0])`, where `points[2]` is on the upper left side of `points[0]` and there are no other points on the line they form. Note that it is a valid state when the two points form a line.
  * The middle one is the pair `(points[1], points[2])`, it is a valid pair same as the left one.
  * The right one is the pair `(points[1], points[0])`, it is not a valid pair as `points[2]` is on the border of the rectangle.



**Constraints:**

  * `2 <= n <= 50`
  * `points[i].length == 2`
  * `0 <= points[i][0], points[i][1] <= 50`
  * All `points[i]` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3025_find_the_number_of_ways_to_place_people_i/Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1_test.py) · [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3025_find_the_number_of_ways_to_place_people_i/Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2_test.py) · [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3025_find_the_number_of_ways_to_place_people_i/Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1.py`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1.py)

```python
class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        ans = 0
        n = len(points)

        for i in range(n):
            pointA = points[i]
            for j in range(n):
                pointB = points[j]
                if i == j or not (
                    pointA[0] <= pointB[0] and pointA[1] >= pointB[1]
                ):
                    continue
                if n == 2:
                    ans += 1
                    continue

                illegal = False
                for k in range(n):
                    if k == i or k == j:
                        continue

                    pointTmp = points[k]
                    isXContained = (
                        pointTmp[0] >= pointA[0] and pointTmp[0] <= pointB[0]
                    )
                    isYContained = (
                        pointTmp[1] <= pointA[1] and pointTmp[1] >= pointB[1]
                    )
                    if isXContained and isYContained:
                        illegal = True
                        break
                if not illegal:
                    ans += 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2.py`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2.py)

```python
class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        # Sort points by x ascending, and for ties by y descending
        points.sort(key=lambda p: (p[0], -p[1]))

        n = len(points)
        ans = 0

        # For each left point
        for i in range(n - 1):
            pi2 = points[i][1]
            min_h = float("-inf")

            # Scan right-side points
            for j in range(i + 1, n):
                if points[j][1] > min_h and points[j][1] <= pi2:
                    ans += 1
                    min_h = points[j][1]

        return ans
```

### 🐍 Python 3: Same as the hard LC 3027||Beats 100% — [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3.py`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Same solution as solving [3027. Find the Number of Ways to Place People II](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-ii/solutions/7149707/sort-double-loop-beats-100-c-c-java-py3-rust/) which can pass the hard one, it passes this medium one with the elapsed time 0ms
[Solving LC 3027. Please turn on the English subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define the `bool cmp(vector<int>& p, vector<int>& q)` ordered by `(x, >)` , if p[0]==q[0], ordered by `(y, <`)
2. In `int numberOfPairs(vector<vector<int>>& P)` sort `P` according to `cmp`
3. let `n=|P|` `ans=0`
4. Proceed the double loop

5. Add a Python code

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$ for C++ it's $O(1)$ but for Python however different.
**Code|C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/solutions/7146299/)_

```python
class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3:
    def numberOfPairs(self, P: List[List[int]]) -> int:
        P.sort(key=lambda p: (-p[0], p[1]))
        n, ans=len(P), 0
        for i in range(n-1):
            y=1<<31
            for j in range(i+1, n):
                if y>P[j][1]>=P[i][1]:
                    ans+=1
                    y=P[j][1]
        return ans
```
