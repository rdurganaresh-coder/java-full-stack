<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3160 — Find the Number of Distinct Colors Among the Balls

### *Arrays, Hashing & Greedy · Array, Hash Table, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3160** | 🟡 Medium | Array, Hash Table, Simulation | [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1.java`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1.java) · [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2.java`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2.java) · [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3.java`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-distinct-colors-among-the-balls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `limit` and a 2D array `queries` of size `n x 2`.

There are `limit + 1` balls with **distinct** labels in the range `[0, limit]`. Initially, all balls are uncolored. For every query in `queries` that is of the form `[x, y]`, you mark ball `x` with the color `y`. After each query, you need to find the number of colors among the balls.

Return an array `result` of length `n`, where `result[i]` denotes the number of colors _after_ `i^th` query.

**Note** that when answering a query, lack of a color _will not_ be considered as a color.

**Example 1:**

**Input:** limit = 4, queries = [[1,4],[2,5],[1,3],[3,4]]

**Output:** [1,2,2,3]

**Explanation:**

![](./images/lc_3160_find_the_number_of_distinct_colors_among_the_balls_img1.gif)

  * After query 0, ball 1 has color 4.
  * After query 1, ball 1 has color 4, and ball 2 has color 5.
  * After query 2, ball 1 has color 3, and ball 2 has color 5.
  * After query 3, ball 1 has color 3, ball 2 has color 5, and ball 3 has color 4.



**Example 2:**

**Input:** limit = 4, queries = [[0,1],[1,2],[2,2],[3,4],[4,5]]

**Output:** [1,2,2,3,4]

**Explanation:**

**![](./images/lc_3160_find_the_number_of_distinct_colors_among_the_balls_img2.gif)**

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1.java`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1.java)

```java
import java.util.*;

public class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1 {

    public int[] queryResults(int limit, int[][] queries) {
        int n = queries.length;
        int[] result = new int[n];
        Map<Integer, Integer> colorMap = new HashMap<>();
        int[] ballArray = new int[limit + 1];

        // Iterate through queries
        for (int i = 0; i < n; i++) {
            // Extract ball label and color from query
            int ball = queries[i][0];
            int color = queries[i][1];

            // Check if ball is already colored
            if (ballArray[ball] != 0) {
                // Decrement count of the previous color on the ball
                int prevColor = ballArray[ball];
                colorMap.put(prevColor, colorMap.get(prevColor) - 1);

                // If there are no balls with previous color left, remove color from color map
                if (colorMap.get(prevColor) == 0) {
                    colorMap.remove(prevColor);
                }
            }
            // Set color of ball to the new color
            ballArray[ball] = color;

            // Increment the count of the new color
            colorMap.put(color, colorMap.getOrDefault(color, 0) + 1);

            result[i] = colorMap.size();
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2.java`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2.java)

```java
import java.util.*;

public class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2 {

    public int[] queryResults(int limit, int[][] queries) {
        int n = queries.length;
        int[] result = new int[n];
        Map<Integer, Integer> colorMap = new HashMap<>();
        Map<Integer, Integer> ballMap = new HashMap<>();

        // Iterate through queries
        for (int i = 0; i < n; i++) {
            // Extract ball label and color from query
            int ball = queries[i][0];
            int color = queries[i][1];

            // Check if ball is already colored
            if (ballMap.containsKey(ball)) {
                // Decrement count of the previous color on the ball
                int prevColor = ballMap.get(ball);
                colorMap.put(prevColor, colorMap.get(prevColor) - 1);

                // If there are no balls with previous color left, remove color from color map
                if (colorMap.get(prevColor) == 0) {
                    colorMap.remove(prevColor);
                }
            }
            // Set color of ball to the new color
            ballMap.put(ball, color);

            // Increment the count of the new color
            colorMap.put(color, colorMap.getOrDefault(color, 0) + 1);

            result[i] = colorMap.size();
        }
        return result;
    }
}
```

### 💡 Approach 3: Explained with Colored Balls | 100 % BEATS | HashMap  — [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3.java`](./Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3.java)

#### 📝 Explanation

**Intuition**

- **Track Colors:** Maintain a map recording each ball’s current color.
- **Count Frequencies:** Keep a frequency map for how many balls have each color.
- **Update on Repaint:** For every query, if a ball is repainted, decrement the count of its old color (removing it if zero) and increment the new color’s count.

---

**Example**

| **Query Index** | **Query**   | **Operation**                                              | **Mapping (Ball: Color)**                   | **Distinct Colors**  |
|-----------------|-------------|------------------------------------------------------------|---------------------------------------------|----------------------|
| 1               | [1, 🔴]    | Paint ball 1 with 🔴                                       | 1: 🔴                                      | {🔴} → **1**         |
| 2               | [2, 🟢]    | Paint ball 2 with 🟢                                       | 1: 🔴, 2: 🟢                               | {🔴, 🟢} → **2**      |
| 3               | [3, 🔵]    | Paint ball 3 with 🔵                                       | 1: 🔴, 2: 🟢, 3: 🔵                         | {🔴, 🟢, 🔵} → **3**   |
| 4               | [1, 🟡]    | Repaint ball 1 from 🔴 to 🟡                                | 1: 🟡, 2: 🟢, 3: 🔵                         | {🟡, 🟢, 🔵} → **3**   |
| 5               | [4, 🔴]    | Paint ball 4 with 🔴                                       | 1: 🟡, 2: 🟢, 3: 🔵, 4: 🔴                   | {🟡, 🟢, 🔵, 🔴} → **4**|
| 6               | [2, 🔵]    | Repaint ball 2 from 🟢 to 🔵                                | 1: 🟡, 2: 🔵, 3: 🔵, 4: 🔴                   | {🟡, 🔵, 🔴} → **3**   |
| 7               | [3, 🟢]    | Repaint ball 3 from 🔵 to 🟢                                | 1: 🟡, 2: 🔵, 3: 🟢, 4: 🔴                   | {🟡, 🔵, 🟢, 🔴} → **4**|
| 8               | [5, 🟣]    | Paint ball 5 with 🟣                                       | 1: 🟡, 2: 🔵, 3: 🟢, 4: 🔴, 5: 🟣             | {🟡, 🔵, 🟢, 🔴, 🟣} → **5**|
| 9               | [1, 🔴]    | Repaint ball 1 from 🟡 to 🔴                                | 1: 🔴, 2: 🔵, 3: 🟢, 4: 🔴, 5: 🟣             | {🔴, 🔵, 🟢, 🟣} → **4**|
| 10              | [2, 🟡]    | Repaint ball 2 from 🔵 to 🟡                                | 1: 🔴, 2: 🟡, 3: 🟢, 4: 🔴, 5: 🟣             | {🔴, 🟡, 🟢, 🟣} → **4**|

---

**Complexity:**
- **Time:** \(O(n)\) on average for processing \(n\) queries.
- **Space:** \(O(n)\) in the worst case for the maps.

---

**Code**

</details>

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-distinct-colors-among-the-balls/solutions/6387175/)_

```java
import java.util.*;

public class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3 {
    public int[] queryResults(int limit, int[][] queries) {
        Map<Integer,Integer> ball = new HashMap<>(), color = new HashMap<>();
        int n = queries.length, distinct = 0;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++){
            int pos = queries[i][0], c = queries[i][1];
            if(ball.containsKey(pos)){
                int cnt = color.get(ball.get(pos)) - 1;
                if(cnt == 0){ color.remove(ball.get(pos)); distinct--; }
                else color.put(ball.get(pos), cnt);
            }
            ball.put(pos, c);
            int cnt = color.getOrDefault(c, 0) + 1;
            color.put(c, cnt);
            if(cnt == 1) distinct++;
            ans[i] = distinct;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/java/Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach1Test.java)
- [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/java/Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2Test.java)
- [`Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3160_find_the_number_of_distinct_colors_among_the_balls/java/Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
