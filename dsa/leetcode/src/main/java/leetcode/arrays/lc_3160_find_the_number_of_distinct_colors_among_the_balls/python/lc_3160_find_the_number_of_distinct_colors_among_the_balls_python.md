[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3160 — Find the Number of Distinct Colors Among the Balls (Python)

## 📖 Problem Statement

You are given an integer `limit` and a 2D array `queries` of size `n x 2`.

There are `limit + 1` balls with **distinct** labels in the range `[0, limit]`. Initially, all balls are uncolored. For every query in `queries` that is of the form `[x, y]`, you mark ball `x` with the color `y`. After each query, you need to find the number of colors among the balls.

Return an array `result` of length `n`, where `result[i]` denotes the number of colors _after_ `i^th` query.

**Note** that when answering a query, lack of a color _will not_ be considered as a color.

**Example 1:**

**Input:** limit = 4, queries = [[1,4],[2,5],[1,3],[3,4]]

**Output:** [1,2,2,3]

**Explanation:**

![](../java/images/lc_3160_find_the_number_of_distinct_colors_among_the_balls_img1.gif)

  * After query 0, ball 1 has color 4.
  * After query 1, ball 1 has color 4, and ball 2 has color 5.
  * After query 2, ball 1 has color 3, and ball 2 has color 5.
  * After query 3, ball 1 has color 3, ball 2 has color 5, and ball 3 has color 4.



**Example 2:**

**Input:** limit = 4, queries = [[0,1],[1,2],[2,2],[3,4],[4,5]]

**Output:** [1,2,2,3,4]

**Explanation:**

**![](../java/images/lc_3160_find_the_number_of_distinct_colors_among_the_balls_img2.gif)**

  * After query 0, ball 0 has color 1.
  * After query 1, ball 0 has color 1, and ball 1 has color 2.
  * After query 2, ball 0 has color 1, and balls 1 and 2 have color 2.
  * After query 3, ball 0 has color 1, balls 1 and 2 have color 2, and ball 3 has color 4.
  * After query 4, ball 0 has color 1, balls 1 and 2 have color 2, ball 3 has color 4, and ball 4 has color 5.



**Constraints:**

  * `1 <= limit <= 10^9`
  * `1 <= n == queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= queries[i][0] <= limit`
  * `1 <= queries[i][1] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1_test.py`](../../../../../../test/python/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1_test.py) · [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2_test.py`](../../../../../../test/python/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2_test.py) · [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3_test.py`](../../../../../../test/python/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1.py`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1.py)

```python
class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1:
    def queryResults(self, limit: int, queries: List[List[int]]) -> List[int]:
        n = len(queries)
        result = []
        color_map = {}
        ball_array = [0] * (limit + 1)

        # Iterate through queries
        for i in range(n):
            # Extract ball label and color from query
            ball, color = queries[i]

            # Check if ball is already colored
            if ball_array[ball] != 0:
                # Decrement count of the previous color on the ball
                prev_color = ball_array[ball]
                color_map[prev_color] -= 1

                # If there are no balls with previous color left, remove color from color map
                if color_map[prev_color] == 0:
                    del color_map[prev_color]

            # Set color of ball to the new color
            ball_array[ball] = color

            # Increment the count of the new color
            color_map[color] = color_map.get(color, 0) + 1

            result.append(len(color_map))

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2.py`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2.py)

```python
class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2:
    def queryResults(self, limit: int, queries: List[List[int]]) -> List[int]:
        n = len(queries)
        result = []
        color_map = {}
        ball_map = {}

        # Iterate through queries
        for i in range(n):
            # Extract ball label and color from query
            ball, color = queries[i]

            # Check if ball is already colored
            if ball in ball_map:
                # Decrement count of the previous color on the ball
                prev_color = ball_map[ball]
                color_map[prev_color] -= 1

                # If there are no balls with previous color left, remove color from color map
                if color_map[prev_color] == 0:
                    del color_map[prev_color]

            # Set color of ball to the new color
            ball_map[ball] = color

            # Increment the count of the new color
            color_map[color] = color_map.get(color, 0) + 1

            result.append(len(color_map))

        return result
```

### 🐍 Python 3: 2 hash maps 1 pass||C++95.82% Python — [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3.py`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Try 2 hash maps to solve. Maybe it is not efficient enough but accepted.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn English subtitles if necessary]
1. let `n=|queries|`
2. Declare vector `ans` with size of `n` filled with `0`
3. Two hash maps (unordered_map) are declared :`mp[x]=`color of the ball `x` & `color[c]=` number of balls with color `c`
4. let `i=0`
5. Use a single loop to proceed

6. return `ans`
7.  Python code is made in the similar way which is much faster than C++
8. The revised C++ code is reducing the number of accessing hashmap color by changing

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(|queries|)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|queries|)$
**Code||C++ 99ms Beats 95.82%| Python 72ms Beats 59.02%**

**Remark on implementing C++ code**

Since the constraints:
> 1 <= limit <= 10^9
1 <= n == queries.length <= 10^5
queries[i].length == 2
0 <= queries[i][0] <= limit
1 <= queries[i][1] <= 10^9

Array method is impossible. For `1e5` relatively big, using reserving space may slow down the code.

Fast I/O may decrease the elapsed time, without it it will be 130ms.

If changing `unordered_map` to `map`(not a hash map but a red-black tree) it will have double the time, say 210ms.

The Python is much faster than C++. Python is not optimized written. It can be said, Python dict is much faster than C++ unordered_map

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-distinct-colors-among-the-balls/solutions/6387016/)_

```python
class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3:
    def queryResults(self, limit: int, queries: List[List[int]]) -> List[int]:
        n=len(queries)
        ans=[0]*n
        mp={}
        color=defaultdict(int)
        i=0
        for x, c in queries:
            if x in mp:
                c0=mp[x]
                color[c0]-=1
                if color[c0]==0:
                    color.pop(c0)
            mp[x]=c
            color[c]+=1
            ans[i]=len(color)
            i+=1
        return ans
```
