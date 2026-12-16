<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1320 — Minimum Distance to Type a Word Using Two Fingers

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1320** | 🔴 Hard | String, Dynamic Programming | [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1.java`](./Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1.java) · [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2.java`](./Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2.java) · [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3.java`](./Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-fingers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

![](./images/lc_1320_minimum_distance_to_type_a_word_using_two_fingers_img1.png)

You have a keyboard layout as shown above in the **X-Y** plane, where each English uppercase letter is located at some coordinate.

  * For example, the letter `'A'` is located at coordinate `(0, 0)`, the letter `'B'` is located at coordinate `(0, 1)`, the letter `'P'` is located at coordinate `(2, 3)` and the letter `'Z'` is located at coordinate `(4, 1)`.



Given the string `word`, return _the minimum total**distance** to type such string using only two fingers_.

The **distance** between coordinates `(x_1, y_1)` and `(x_2, y_2)` is `|x_1 - x_2| + |y_1 - y_2|`.

**Note** that the initial positions of your two fingers are considered free so do not count towards your total distance, also your two fingers do not have to start at the first letter or the first two letters.

**Example 1:**
    
    
    **Input:** word = "CAKE"
    **Output:** 3
    **Explanation:** Using two fingers, one optimal way to type "CAKE" is: 
    Finger 1 on letter 'C' -> cost = 0 
    Finger 1 on letter 'A' -> cost = Distance from letter 'C' to letter 'A' = 2 
    Finger 2 on letter 'K' -> cost = 0 
    Finger 2 on letter 'E' -> cost = Distance from letter 'K' to letter 'E' = 1 
    Total distance = 3
    

**Example 2:**
    
    
    **Input:** word = "HAPPY"
    **Output:** 6
    **Explanation:** Using two fingers, one optimal way to type "HAPPY" is:
    Finger 1 on letter 'H' -> cost = 0
    Finger 1 on letter 'A' -> cost = Distance from letter 'H' to letter 'A' = 2
    Finger 2 on letter 'P' -> cost = 0
    Finger 2 on letter 'P' -> cost = Distance from letter 'P' to letter 'P' = 0
    Finger 1 on letter 'Y' -> cost = Distance from letter 'A' to letter 'Y' = 4
    Total distance = 6
    

**Constraints:**

  * `2 <= word.length <= 300`
  * `word` consists of uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1.java`](./Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1.java)

```java
import java.util.*;

public class Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1 {

    private int getDistance(int p, int q) {
        int x1 = p / 6;
        int y1 = p % 6;
        int x2 = q / 6;
        int y2 = q % 6;
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    public int minimumDistance(String word) {
        int n = word.length();
        int[][][] dp = new int[n][26][26];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < 26; ++j) {
                for (int k = 0; k < 26; ++k) {
                    dp[i][j][k] = Integer.MAX_VALUE / 2;
                }
            }
        }

        for (int i = 0; i < 26; ++i) {
            dp[0][i][word.charAt(0) - 'A'] = 0;
            dp[0][word.charAt(0) - 'A'][i] = 0;
        }

        for (int i = 1; i < n; ++i) {
            int cur = word.charAt(i) - 'A';
            int prev = word.charAt(i - 1) - 'A';
            int d = getDistance(prev, cur);

            for (int j = 0; j < 26; ++j) {
                dp[i][cur][j] = Math.min(dp[i][cur][j], dp[i - 1][prev][j] + d);
                dp[i][j][cur] = Math.min(dp[i][j][cur], dp[i - 1][j][prev] + d);

                if (prev == j) {
                    for (int k = 0; k < 26; ++k) {
                        int d0 = getDistance(k, cur);
                        dp[i][cur][j] = Math.min(
                            dp[i][cur][j],
                            dp[i - 1][k][j] + d0
                        );
                        dp[i][j][cur] = Math.min(
                            dp[i][j][cur],
                            dp[i - 1][j][k] + d0
                        );
                    }
                }
            }
        }

        int ans = Integer.MAX_VALUE / 2;
        for (int i = 0; i < 26; ++i) {
            for (int j = 0; j < 26; ++j) {
                ans = Math.min(ans, dp[n - 1][i][j]);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2.java`](./Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2.java)

```java
import java.util.*;

public class Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2 {

    private int getDistance(int p, int q) {
        int x1 = p / 6;
        int y1 = p % 6;
        int x2 = q / 6;
        int y2 = q % 6;
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    public int minimumDistance(String word) {
        int n = word.length();
        int[][] dp = new int[n][26];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], Integer.MAX_VALUE / 2);
        }
        Arrays.fill(dp[0], 0);

        for (int i = 1; i < n; i++) {
            int cur = word.charAt(i) - 'A';
            int prev = word.charAt(i - 1) - 'A';
            int d = getDistance(prev, cur);

            for (int j = 0; j < 26; j++) {
                dp[i][j] = Math.min(dp[i][j], dp[i - 1][j] + d);
                if (prev == j) {
                    for (int k = 0; k < 26; k++) {
                        int d0 = getDistance(k, cur);
                        dp[i][j] = Math.min(dp[i][j], dp[i - 1][k] + d0);
                    }
                }
            }
        }

        int ans = Integer.MAX_VALUE / 2;
        for (int value : dp[n - 1]) {
            ans = Math.min(ans, value);
        }
        return ans;
    }
}
```

### 💡 Approach 3: ✅ Using DP | Visualization + Explanation [C++/Python/Java] — [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3.java`](./Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3.java)

#### 📝 Explanation

**💡 Approach**

- While typing the characters one by one, when moving to a new character, we only care about
    1. The **positions** of our **two fingers**
    2. The **cost so far**, inorder to compute the new cost after typing the new character.
- **For eg:** Suppose we have already typed some letters, and now one finger is at `A` and the other is at `J`, with total cost `5` so far.
* If the next character to type is `F`, then we have only 2 choices:
    * move finger `A` → `F`
    * move finger `J` → `F`
* We try both choices, add their movement cost to `5`, and store the **smaller result** in the corresponding new state.
---
**🧐 Visualization of What DP Tries To Do**

---
**🧠 DP State**

- `dp[i][j][k]` = **Minimum** cost after typing the first `i` letters, with our two fingers currently at positions `j` and `k`.
---
**♟️ Moves**

- From every `dp[i][j][k]` we have exactly 2 moves possible :
    * Move **first finger** from `j` → next letter
    * Move **second finger** from `k` → next letter
---
**🎯 Crux of DP**

- For every state, we try the two possible moves mentioned above to type the **new character** and pick the one with the **minimum cost**.

---
**✅ Final Answer**

- After typing all `n` letters, the two fingers can end up at any two positions.
- So the answer is the **minimum value** among all `dp[n][j][k]`.
---
**🛠️ Implementation**

**1️⃣ Using DP Array**

- **Space Complexity:** $$O(300 * 26 * 26)$$

---
**2️⃣ Using Space Optimized DP**

- **Space Complexity:** $$O(1)$$

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-fingers/solutions/7876605/)_

```java
import java.util.*;

public class Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3 {
    int cal(int a, int b) {
        return Math.abs(a / 6 - b / 6) + Math.abs(a % 6 - b % 6);
    }

    public int minimumDistance(String word) {
        int n = word.length();
        int[][][] dp = new int[n + 1][26][26];

        for (int i = 0; i < n; i++) {
            int t = word.charAt(i) - 'A';

            for (int j = 0; j < 26; j++) {
                for (int k = 0; k < 26; k++) {
                    dp[i + 1][j][k] = 1000000;
                }
            }

            for (int j = 0; j < 26; j++) {
                for (int k = 0; k < 26; k++) {
                    dp[i + 1][j][t] = Math.min(dp[i + 1][j][t], dp[i][j][k] + cal(k, t));
                    dp[i + 1][t][k] = Math.min(dp[i + 1][t][k], dp[i][j][k] + cal(j, t));
                }
            }
        }

        int ans = 1000000;
        for (int j = 0; j < 26; j++) {
            for (int k = 0; k < 26; k++) {
                ans = Math.min(ans, dp[n][j][k]);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1320_minimum_distance_to_type_a_word_using_two_fingers/java/Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1Test.java)
- [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1320_minimum_distance_to_type_a_word_using_two_fingers/java/Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2Test.java)
- [`Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1320_minimum_distance_to_type_a_word_using_two_fingers/java/Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
