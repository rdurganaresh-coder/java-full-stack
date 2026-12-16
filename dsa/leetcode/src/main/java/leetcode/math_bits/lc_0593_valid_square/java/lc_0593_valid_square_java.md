<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #593 — Valid Square

### *Bit Manipulation & Math · Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#593** | 🟡 Medium | Math, Geometry | [`Solution0593_ValidSquare_Approach1.java`](./Solution0593_ValidSquare_Approach1.java) · [`Solution0593_ValidSquare_Approach2.java`](./Solution0593_ValidSquare_Approach2.java) · [`Solution0593_ValidSquare_Approach3.java`](./Solution0593_ValidSquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the coordinates of four points in 2D space `p1`, `p2`, `p3` and `p4`, return `true` _if the four points construct a square_.

The coordinate of a point `p_i` is represented as `[x_i, y_i]`. The input is **not** given in any order.

A **valid square** has four equal sides with positive length and four equal angles (90-degree angles).

**Example 1:**
    
    
    **Input:** p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,1]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,12]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** p1 = [1,0], p2 = [-1,0], p3 = [0,1], p4 = [0,-1]
    **Output:** true
    

**Constraints:**

  * `p1.length == p2.length == p3.length == p4.length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0593_ValidSquare_Approach1.java`](./Solution0593_ValidSquare_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**If you found my answer helpful, please consider giving it an upvote\uD83D\uDE0A**

**#ReviseWithArsh #6Companies30Days Challenge 2023**
**Challenge Company 2 : Goldman Sachs**
**Q2. Valid Square**

**Complexity: O(1)**

,as it only performs a constant number of operations regardless of the size of the input. Specifically, it calculates the distance between 6 pairs of points and adds them to a set, which takes constant time.

_Explanation source: [original post](https://leetcode.com/problems/valid-square/solutions/3016027/)_

```java
import java.util.*;

public class Solution0593_ValidSquare_Approach1 {

    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        int[][] p = { p1, p2, p3, p4 };
        return checkAllPermutations(p, 0);
    }

    private double dist(int[] p1, int[] p2) {
        return (
            (p2[1] - p1[1]) * (p2[1] - p1[1]) +
            (p2[0] - p1[0]) * (p2[0] - p1[0])
        );
    }

    private boolean check(int[] p1, int[] p2, int[] p3, int[] p4) {
        double d1 = dist(p1, p2);
        double d2 = dist(p2, p3);
        double d3 = dist(p3, p4);
        double d4 = dist(p1, p4);
        double d5 = dist(p1, p3);
        double d6 = dist(p2, p4);

        return d1 > 0 && d1 == d2 && d2 == d3 && d3 == d4 && d5 == d6;
    }

    private void swap(int[][] p, int x, int y) {
        int[] temp = p[x];
        p[x] = p[y];
        p[y] = temp;
    }

    private boolean checkAllPermutations(int[][] p, int l) {
        if (l == 4) {
            if (
                Arrays.equals(p[0], p[1]) ||
                Arrays.equals(p[1], p[2]) ||
                Arrays.equals(p[2], p[3]) ||
                Arrays.equals(p[3], p[0]) ||
                Arrays.equals(p[0], p[2]) ||
                Arrays.equals(p[1], p[3])
            ) {
                return false;
            }
            return check(p[0], p[1], p[2], p[3]);
        } else {
            boolean res = false;
            for (int i = l; i < 4; i++) {
                swap(p, l, i);
                res |= checkAllPermutations(p, l + 1);
                swap(p, l, i);
                if (res) return true;
            }
            return res;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0593_ValidSquare_Approach2.java`](./Solution0593_ValidSquare_Approach2.java)

```java
import java.util.*;

public class Solution0593_ValidSquare_Approach2 {

    public double dist(int[] p1, int[] p2) {
        return (
            (p2[1] - p1[1]) * (p2[1] - p1[1]) +
            (p2[0] - p1[0]) * (p2[0] - p1[0])
        );
    }

    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        int[][] p = { p1, p2, p3, p4 };
        Arrays.sort(p, (l1, l2) ->
            l2[0] == l1[0] ? l1[1] - l2[1] : l1[0] - l2[0]
        );
        return (
            dist(p[0], p[1]) != 0 &&
            dist(p[0], p[1]) == dist(p[1], p[3]) &&
            dist(p[1], p[3]) == dist(p[3], p[2]) &&
            dist(p[3], p[2]) == dist(p[2], p[0]) &&
            dist(p[0], p[3]) == dist(p[1], p[2])
        );
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0593_ValidSquare_Approach3.java`](./Solution0593_ValidSquare_Approach3.java)

```java
import java.util.*;

public class Solution0593_ValidSquare_Approach3 {

    public double dist(int[] p1, int[] p2) {
        return (
            (p2[1] - p1[1]) * (p2[1] - p1[1]) +
            (p2[0] - p1[0]) * (p2[0] - p1[0])
        );
    }

    public boolean check(int[] p1, int[] p2, int[] p3, int[] p4) {
        return (
            dist(p1, p2) > 0 &&
            dist(p1, p3) > 0 &&
            dist(p1, p2) == dist(p2, p3) &&
            dist(p2, p3) == dist(p3, p4) &&
            dist(p3, p4) == dist(p4, p1) &&
            dist(p1, p3) == dist(p2, p4)
        );
    }

    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        return (
            check(p1, p2, p3, p4) ||
            check(p1, p3, p2, p4) ||
            check(p1, p2, p4, p3)
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0593_ValidSquare_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0593_valid_square/java/Solution0593_ValidSquare_Approach1Test.java)
- [`Solution0593_ValidSquare_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0593_valid_square/java/Solution0593_ValidSquare_Approach2Test.java)
- [`Solution0593_ValidSquare_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0593_valid_square/java/Solution0593_ValidSquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
