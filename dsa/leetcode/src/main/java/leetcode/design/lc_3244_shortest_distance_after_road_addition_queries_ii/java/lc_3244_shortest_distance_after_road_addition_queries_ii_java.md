<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #3244 — Shortest Distance After Road Addition Queries II

### *Design & Data Structures · Array, Greedy, Graph Theory, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3244** | 🔴 Hard | Array, Greedy, Graph Theory, Ordered Set | [`Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1.java`](./Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1.java) · [`Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2.java`](./Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and a 2D integer array `queries`.

There are `n` cities numbered from `0` to `n - 1`. Initially, there is a **unidirectional** road from city `i` to city `i + 1` for all `0 <= i < n - 1`.

`queries[i] = [u_i, v_i]` represents the addition of a new **unidirectional** road from city `u_i` to city `v_i`. After each query, you need to find the **length** of the **shortest path** from city `0` to city `n - 1`.

There are no two queries such that `queries[i][0] < queries[j][0] < queries[i][1] < queries[j][1]`.

Return an array `answer` where for each `i` in the range `[0, queries.length - 1]`, `answer[i]` is the _length of the shortest path_ from city `0` to city `n - 1` after processing the **first**`i + 1` queries.

**Example 1:**

**Input:** n = 5, queries = [[2,4],[0,2],[0,4]]

**Output:** [3,2,1]

**Explanation:**

![](./images/lc_3244_shortest_distance_after_road_addition_queries_ii_img1.jpg)

After the addition of the road from 2 to 4, the length of the shortest path from 0 to 4 is 3.

![](./images/lc_3244_shortest_distance_after_road_addition_queries_ii_img2.jpg)

After the addition of the road from 0 to 2, the length of the shortest path from 0 to 4 is 2.

![](./images/lc_3244_shortest_distance_after_road_addition_queries_ii_img3.jpg)

After the addition of the road from 0 to 4, the length of the shortest path from 0 to 4 is 1.

**Example 2:**

**Input:** n = 4, queries = [[0,3],[0,2]]

**Output:** [1,1]

**Explanation:**

![](./images/lc_3244_shortest_distance_after_road_addition_queries_ii_img4.jpg)

After the addition of the road from 0 to 3, the length of the shortest path from 0 to 3 is 1.

![](./images/lc_3244_shortest_distance_after_road_addition_queries_ii_img5.jpg)

After the addition of the road from 0 to 2, the length of the shortest path remains 1.

**Constraints:**

  * `3 <= n <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= queries[i][0] < queries[i][1] < n`
  * `1 < queries[i][1] - queries[i][0]`
  * There are no repeated roads among the queries.
  * There are no two queries such that `i != j` and `queries[i][0] < queries[j][0] < queries[i][1] < queries[j][1]`.

---

## ☕ Java Solutions

### 💡 Approach 1: java simple 100% beats solution  — [`Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1.java`](./Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-ii/solutions/7863371/)_

```java
import java.util.*;

public class Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1 {

    int[] map;
    int size = 0;

    void put(int key, int val) {
      if (map[key] == -1)
        size++;
      map[key] = val;
    }

    boolean containsKey(int key) {
      return map[key] != -1;
    }

    int get(int key) {
      return map[key];
    }

    int remove(int key) {
      var val = map[key];
      map[key] = -1;
      size--;
      return val;
    }

    int size() {
      return size;
    }

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
      map = new int[n];
      Arrays.fill(map, -1);

      for (int i = 0; i < n - 1; ++i) {
        put(i, i + 1);
      }
      int res[] = new int[queries.length], qi = 0;
      for (int[] q : queries) {
        int i = q[0], j = q[1];
        if (containsKey(i) && get(i) < j) {
          int v = i;
          while (v < j && containsKey(v)) {
            v = remove(v);
          }
          put(i, j);
        }
        res[qi++] = size();
      }
      return res;
    }
  }
```

### 💡 Approach 2: Solution Using TreeSet — [`Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2.java`](./Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Treat each road addition as a range, and do range operations.
**Approach**

See code with embedded comments.
**Complexity**

- Time complexity:
O(nlgn)
- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-ii/solutions/7338117/)_

```java
import java.util.*;

public class Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2 {
    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        int size = queries.length;
        int[] result = new int[size];


        // store ranges (intervals)
        TreeSet<Integer[]> list = new TreeSet<>(
            (A, B) -> A[0] - B[0]
        );

        // minimum distance from first city to last city so far
        int sf = n - 1;
        for (int i = 0; i < size; i++) {
            int[] query = queries[i];
            int f = query[0], t = query[1];
            Integer[] addMe = new Integer[]{ f, t };

            // prev range
            Integer[] prev = list.floor(addMe);
            boolean isCoveredByPrev = true;
            if (prev != null) {
                if (prev[1] < t) {
                    isCoveredByPrev = false;
                }
            } else {
                isCoveredByPrev = false;
            }

            if (!isCoveredByPrev) {
                // next range
                Integer[] next = list.ceiling(addMe);
                while (next != null && next[1] <= t) {
                    // remove the range `next` and apply its effect
                    sf += next[1] - next[0] - 1;
                    list.remove(next);
                    // go to the next range
                    next = list.ceiling(next);
                }

                // add `addMe` and apply its effect to sf
                sf -= t - f - 1;
                list.add(addMe);
            }

            result[i] = sf;
        }


        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_3244_shortest_distance_after_road_addition_queries_ii/java/Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1Test.java)
- [`Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_3244_shortest_distance_after_road_addition_queries_ii/java/Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
