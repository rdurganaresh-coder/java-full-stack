<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2833 — Furthest Point From Origin

### *Strings · String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2833** | 🟢 Easy | String, Counting | [`Solution2833_FurthestPointFromOrigin_Approach1.java`](./Solution2833_FurthestPointFromOrigin_Approach1.java) · [`Solution2833_FurthestPointFromOrigin_Approach2.java`](./Solution2833_FurthestPointFromOrigin_Approach2.java) · [`Solution2833_FurthestPointFromOrigin_Approach3.java`](./Solution2833_FurthestPointFromOrigin_Approach3.java) | [Open Problem](https://leetcode.com/problems/furthest-point-from-origin/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `moves` of length `n` consisting only of characters `'L'`, `'R'`, and `'_'`. The string represents your movement on a number line starting from the origin `0`.

In the `i^th` move, you can choose one of the following directions:

  * move to the left if `moves[i] = 'L'` or `moves[i] = '_'`
  * move to the right if `moves[i] = 'R'` or `moves[i] = '_'`



Return _the**distance from the origin** of the **furthest** point you can get to after _`n` _moves_.

**Example 1:**
    
    
    **Input:** moves = "L_RL__R"
    **Output:** 3
    **Explanation:** The furthest point we can reach from the origin 0 is point -3 through the following sequence of moves "LLRLLLR".
    

**Example 2:**
    
    
    **Input:** moves = "_R__LL_"
    **Output:** 5
    **Explanation:** The furthest point we can reach from the origin 0 is point -5 through the following sequence of moves "LRLLLLL".
    

**Example 3:**
    
    
    **Input:** moves = "_______"
    **Output:** 7
    **Explanation:** The furthest point we can reach from the origin 0 is point 7 through the following sequence of moves "RRRRRRR".
    

**Constraints:**

  * `1 <= moves.length == n <= 50`
  * `moves` consists only of characters `'L'`, `'R'` and `'_'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2833_FurthestPointFromOrigin_Approach1.java`](./Solution2833_FurthestPointFromOrigin_Approach1.java)

```java
import java.util.*;

public class Solution2833_FurthestPointFromOrigin_Approach1 {

    public int furthestDistanceFromOrigin(String moves) {
        int L = 0;
        int R = 0;
        int B = 0;
        for (char c : moves.toCharArray()) {
            if (c == 'L') {
                L++;
            } else if (c == 'R') {
                R++;
            } else {
                B++;
            }
        }
        return Math.abs(L - R) + B;
    }
}
```

### 💡 Approach 2: Beats 100%! 🚀| EASY💀| SIMPLE FOR LOOP 🥶 — [`Solution2833_FurthestPointFromOrigin_Approach2.java`](./Solution2833_FurthestPointFromOrigin_Approach2.java)

#### 📝 Explanation

**Intuition**

The `'_'` moves are wildcards — we can assign them freely as either `'L'` or `'R'`. To maximize distance, we should assign all wildcards in whichever direction already has more fixed moves. If `L` and `R` counts are equal, it doesn't matter — all wildcards go the same way.

**Approach**

1. Count the number of `'L'`, `'R'`, and `'_'` in the string.
2. The fixed moves partially cancel each other out: `abs(L - R)` is the net displacement from fixed moves.
3. All `'_'` wildcards should be added in the dominant direction (or either direction if tied).
4. The answer is simply `abs(L - R) + blanks`.

**Complexity**

- **Time complexity:** O(n)
- **Space complexity:** O(1)

_Explanation source: [original post](https://leetcode.com/problems/furthest-point-from-origin/solutions/8086451/)_

```java
import java.util.*;

public class Solution2833_FurthestPointFromOrigin_Approach2 {
    public int furthestDistanceFromOrigin(String moves) {
        int left = 0, right = 0, blanks = 0;

        for (char c : moves.toCharArray()) {
            if (c == 'L') left++;
            else if (c == 'R') right++;
            else blanks++;
        }

        return Math.abs(left - right) + blanks;
    }
}
```

### 💡 Approach 3: 🔥Beginner Friendly | Beats 100% — [`Solution2833_FurthestPointFromOrigin_Approach3.java`](./Solution2833_FurthestPointFromOrigin_Approach3.java)

#### 📝 Explanation

**Intuition**

We are given a string consisting of 'L', 'R', and '_'.
Each 'L' moves us left, each 'R' moves us right, and each '_' can be chosen as either 'L' or 'R'.

To maximize the distance from the origin, we need to maximize:

| L - R |

The key observation is that every '_' acts as a flexible move. To maximize the final distance, we should assign all '_' moves in the direction that increases the imbalance between left and right.

**Approach**

1. Traverse the string and count:
    - Number of 'L' → l
    - Number of 'R' → r
    - Number of '_' → blank

1. The current distance without blanks is:

    ∣l−r∣

1. To maximize the distance:
    - Assign all '_' to the direction which already has more moves.
    - This increases the difference by blank.

1. Final answer:

    ∣l−r∣+blank

**Complexity**

- Time complexity:
O(n) — we traverse the string once.

- Space complexity:
O(1) — only a few variables are used.

_Explanation source: [original post](https://leetcode.com/problems/furthest-point-from-origin/solutions/8086473/)_

```java
import java.util.*;

public class Solution2833_FurthestPointFromOrigin_Approach3 {
    public int furthestDistanceFromOrigin(String moves) {
        int l = 0, r = 0, blank = 0;
        for(int i = 0; i < moves.length(); i++){
            if(moves.charAt(i) == 'L') l++;
            else if(moves.charAt(i) == 'R') r++;
            else blank++;
        }
        return Math.abs(l-r) + blank;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2833_FurthestPointFromOrigin_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2833_furthest_point_from_origin/java/Solution2833_FurthestPointFromOrigin_Approach1Test.java)
- [`Solution2833_FurthestPointFromOrigin_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2833_furthest_point_from_origin/java/Solution2833_FurthestPointFromOrigin_Approach2Test.java)
- [`Solution2833_FurthestPointFromOrigin_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2833_furthest_point_from_origin/java/Solution2833_FurthestPointFromOrigin_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
