<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2078 — Two Furthest Houses With Different Colors

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2078** | 🟢 Easy | Array, Greedy | [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach1.java`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach1.java) · [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach2.java`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach2.java) · [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach3.java`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach3.java) | [Open Problem](https://leetcode.com/problems/two-furthest-houses-with-different-colors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` houses evenly lined up on the street, and each house is beautifully painted. You are given a **0-indexed** integer array `colors` of length `n`, where `colors[i]` represents the color of the `i^th` house.

Return _the**maximum** distance between **two** houses with **different** colors_.

The distance between the `i^th` and `j^th` houses is `abs(i - j)`, where `abs(x)` is the **absolute value** of `x`.

**Example 1:**

![](./images/lc_2078_two_furthest_houses_with_different_colors_img1.png)
    
    
    **Input:** colors = [_**1**_ ,1,1,**_6_** ,1,1,1]
    **Output:** 3
    **Explanation:** In the above image, color 1 is blue, and color 6 is red.
    The furthest two houses with different colors are house 0 and house 3.
    House 0 has color 1, and house 3 has color 6. The distance between them is abs(0 - 3) = 3.
    Note that houses 3 and 6 can also produce the optimal answer.
    

**Example 2:**

![](./images/lc_2078_two_furthest_houses_with_different_colors_img2.png)
    
    
    **Input:** colors = [_**1**_ ,8,3,8,_**3**_]
    **Output:** 4
    **Explanation:** In the above image, color 1 is blue, color 8 is yellow, and color 3 is green.
    The furthest two houses with different colors are house 0 and house 4.
    House 0 has color 1, and house 4 has color 3. The distance between them is abs(0 - 4) = 4.
    

**Example 3:**
    
    
    **Input:** colors = [_**0**_ ,**_1_**]
    **Output:** 1
    **Explanation:** The furthest two houses with different colors are house 0 and house 1.
    House 0 has color 0, and house 1 has color 1. The distance between them is abs(0 - 1) = 1.
    

**Constraints:**

  * `n == colors.length`
  * `2 <= n <= 100`
  * `0 <= colors[i] <= 100`
  * Test data are generated such that **at least** two houses have different colors.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach1.java`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach1.java)

```java
import java.util.*;

public class Solution2078_TwoFurthestHousesWithDifferentColors_Approach1 {

    public int maxDistance(int[] colors) {
        int n = colors.length;
        int res = 0; // the maximum distance between two houses of different colors
        // traverse the indices of two houses and maintain the maximum distance
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (colors[i] != colors[j]) {
                    res = Math.max(res, j - i);
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach2.java`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach2.java)

```java
import java.util.*;

public class Solution2078_TwoFurthestHousesWithDifferentColors_Approach2 {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            if (colors[i] != colors[n - 1]) {
                ans = Math.max(ans, Math.max(i, n - 1 - i));
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Greedy loop-> branchless|beats 100% — [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach3.java`](./Solution2078_TwoFurthestHousesWithDifferentColors_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Maximize distance by checking endpoints against all other elements to find the furthest different color
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|colors|`
2. let `c0=colors[0], cN=colors[n-1]`
3. Initialize `lMax=0, rMax=0`
4. Proceed the loop:

5. return `max(lMax, rMax)`
6. Add a branchless loop version; the -1 mask is used; this trick is also applied for solving [3713. Longest Balanced Substring I](https://leetcode.com/problems/longest-balanced-substring-i/solutions/7572431/update-cnt-only-max-frequnique-count22-m-0q6p/)
[LC 3713. Please turn on the English subtitles if necessary]
7. Add Java code
8. Add Python code
9. Add C code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ C Java Py3 0ms**

**Branchless loop|0ms**

_Explanation source: [original post](https://leetcode.com/problems/two-furthest-houses-with-different-colors/solutions/7999876/)_

```java
import java.util.*;

public class Solution2078_TwoFurthestHousesWithDifferentColors_Approach3 {
    static public int maxDistance(int[] colors) {
        final int n=colors.length;
        final int c0=colors[0], cN=colors[n-1];
        int lMax=0, rMax=0;
        for(int i=0; i<n; i++){
            final int c=colors[i];
            if (c0!=c && i>lMax) lMax=i;
            if (cN!=c && n-1-i>rMax) rMax=n-1-i;
        }
        return Math.max(lMax, rMax);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2078_two_furthest_houses_with_different_colors/java/Solution2078_TwoFurthestHousesWithDifferentColors_Approach1Test.java)
- [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2078_two_furthest_houses_with_different_colors/java/Solution2078_TwoFurthestHousesWithDifferentColors_Approach2Test.java)
- [`Solution2078_TwoFurthestHousesWithDifferentColors_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2078_two_furthest_houses_with_different_colors/java/Solution2078_TwoFurthestHousesWithDifferentColors_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
