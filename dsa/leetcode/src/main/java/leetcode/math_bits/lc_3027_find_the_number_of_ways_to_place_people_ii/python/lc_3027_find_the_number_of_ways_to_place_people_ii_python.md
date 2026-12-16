[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3027 — Find the Number of Ways to Place People II (Python)

## 📖 Problem Statement

You are given a 2D array `points` of size `n x 2` representing integer coordinates of some points on a 2D-plane, where `points[i] = [x_i, y_i]`.

We define the **right** direction as positive x-axis (**increasing x-coordinate**) and the **left** direction as negative x-axis (**decreasing x-coordinate**). Similarly, we define the **up** direction as positive y-axis (**increasing y-coordinate**) and the **down** direction as negative y-axis (**decreasing y-coordinate**)

You have to place `n` people, including Alice and Bob, at these points such that there is **exactly one** person at every point. Alice wants to be alone with Bob, so Alice will build a rectangular fence with Alice's position as the **upper left corner** and Bob's position as the **lower right corner** of the fence (**Note** that the fence **might not** enclose any area, i.e. it can be a line). If any person other than Alice and Bob is either **inside** the fence or **on** the fence, Alice will be sad.

Return _the number of**pairs of points** where you can place Alice and Bob, such that Alice **does not** become sad on building the fence_.

**Note** that Alice can only build a fence with Alice's position as the upper left corner, and Bob's position as the lower right corner. For example, Alice cannot build either of the fences in the picture below with four corners `(1, 1)`, `(1, 3)`, `(3, 1)`, and `(3, 3)`, because:

  * With Alice at `(3, 3)` and Bob at `(1, 1)`, Alice's position is not the upper left corner and Bob's position is not the lower right corner of the fence.
  * With Alice at `(1, 3)` and Bob at `(1, 1)` (as the rectangle shown in the image instead of a line), Bob's position is not the lower right corner of the fence.

![](../java/images/lc_3027_find_the_number_of_ways_to_place_people_ii_img1.png)

**Example 1:**

![](../java/images/lc_3027_find_the_number_of_ways_to_place_people_ii_img2.png)
    
    
    **Input:** points = [[1,1],[2,2],[3,3]]
    **Output:** 0
    **Explanation:** There is no way to place Alice and Bob such that Alice can build a fence with Alice's position as the upper left corner and Bob's position as the lower right corner. Hence we return 0. 
    

**Example 2:**

![](../java/images/lc_3027_find_the_number_of_ways_to_place_people_ii_img3.png)
    
    
    **Input:** points = [[6,2],[4,4],[2,6]]
    **Output:** 2
    **Explanation:** There are two ways to place Alice and Bob such that Alice will not be sad:
    - Place Alice at (4, 4) and Bob at (6, 2).
    - Place Alice at (2, 6) and Bob at (4, 4).
    You cannot place Alice at (2, 6) and Bob at (6, 2) because the person at (4, 4) will be inside the fence.
    

**Example 3:**

![](../java/images/lc_3027_find_the_number_of_ways_to_place_people_ii_img4.png)
    
    
    **Input:** points = [[3,1],[1,3],[1,1]]
    **Output:** 2
    **Explanation:** There are two ways to place Alice and Bob such that Alice will not be sad:
    - Place Alice at (1, 1) and Bob at (3, 1).
    - Place Alice at (1, 3) and Bob at (1, 1).
    You cannot place Alice at (1, 3) and Bob at (3, 1) because the person at (1, 1) will be on the fence.
    Note that it does not matter if the fence encloses any area, the first and second fences in the image are valid.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `points[i].length == 2`
  * `-10^9 <= points[i][0], points[i][1] <= 10^9`
  * All `points[i]` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1_test.py) · [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2_test.py) · [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1.py`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1.py)

```python
class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        ans = 0
        points.sort(key=lambda x: (x[0], -x[1]))

        for i in range(len(points) - 1):
            pointA = points[i]
            xMin = pointA[0] - 1
            xMax = math.inf
            yMin = -math.inf
            yMax = pointA[1] + 1

            for j in range(i + 1, len(points)):
                pointB = points[j]
                if (
                    pointB[0] > xMin
                    and pointB[0] < xMax
                    and pointB[1] > yMin
                    and pointB[1] < yMax
                ):
                    ans += 1
                    xMin = pointB[0]
                    yMin = pointB[1]

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2.py`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2.py)

```python
class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        col = {}
        row = {}
        coordinates_map = {}

        for point in points:
            x, y = point
            col[x] = 0
            row[y] = 0

        def map_keys_to_order(m):
            sorted_keys = sorted(m.keys())
            for idx, key in enumerate(sorted_keys):
                m[key] = idx + 1

        map_keys_to_order(col)
        map_keys_to_order(row)
        nc = len(col) + 1
        nr = len(row) + 1
        m = [[0] * nr for _ in range(nc)]
        prefix_sum = [[0] * nr for _ in range(nc)]

        for point in points:
            x, y = point
            c = col[x]
            r = row[y]
            coordinates_map[tuple(point)] = (c, r)
            m[c][r] = 1

        for i in range(1, nc):
            for j in range(1, nr):
                prefix_sum[i][j] = (
                    prefix_sum[i - 1][j]
                    + prefix_sum[i][j - 1]
                    - prefix_sum[i - 1][j - 1]
                    + m[i][j]
                )

        ans = 0
        points.sort(key=lambda p: (p[0], -p[1]))
        n = len(points)
        for i in range(n - 1):
            for j in range(i + 1, n):
                if points[i][1] >= points[j][1]:
                    c1, r1 = coordinates_map[tuple(points[i])]
                    c2, r2 = coordinates_map[tuple(points[j])]
                    cnt = (
                        prefix_sum[c2][r1]
                        - prefix_sum[c1 - 1][r1]
                        - prefix_sum[c2][r2 - 1]
                        + prefix_sum[c1 - 1][r2 - 1]
                    )

                    if cnt == 2:
                        ans += 1

        return ans
```

### 🐍 Python 3: Sort+Double loop|beats 100%|C|C++|Java|Py3|Rust — [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3.py`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve it in $O(n^2)$, first sort $(-x, y)$, then do a double loop, and look for valid pairs from the bottom right to the top left.
Since it's solved ([Solution for LC 3025](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/solutions/7146299/same-as-the-hard-lc-3027beats-100-by-anw-8uxr/)); add more implementations in different languages, & rewrite it with a slight optimization.
[Solving LC 3027. Please turn on the English subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define the `bool cmp(vector<int>& p, vector<int>& q)` ordered by `(x, >)` , if p[0]==q[0], ordered by `(y, <)`
2. In `int numberOfPairs(vector<vector<int>>& P)` sort `P` according to `cmp`
3. let `n=|P|` `ans=0`
4. Proceed the double loop

5. Add C, Py3, Java, Rust codes. It's to mention with the early stop `if (yi==yj) break;` it makes all codes faster, for example the elapsed time for Python is from 1.4s reducing to 1s; the elapsed time for Rust is the smallest one which is from 40ms reducing to 36ms.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$ for C++ it's $O(1)$ but for Python however different.

**Code|C++ 76ms, 80ms 100%|C 125ms 100%|Java 46ms 100%| Rust 36ms 100%**

**Some notes**

Although, in C++ `qsort` is applicable, but it is not to suggest to use, it's  much slower than `std::sort`.
In Java, instead of `Arrays.sort` the method `Arrays.parallelSort` is in use which will speed up if the multithread parallelization is allowed to use.

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-ii/solutions/7149707/)_

```python
class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3:
    def numberOfPairs(self, P: List[List[int]]) -> int:
        P.sort(key=lambda p:(-p[0], p[1]))
        ans, n=0, len(P)
        for i in range(n-1):
            y, yi=1<<31, P[i][1]
            for j in range(i+1, n):
                yj=P[j][1]
                if y>yj>=yi:
                    ans+=1
                    y=yj
                    if yi==yj: break
        return ans
```
