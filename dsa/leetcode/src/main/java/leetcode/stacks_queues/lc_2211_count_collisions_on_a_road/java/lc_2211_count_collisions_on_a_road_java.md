<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2211 — Count Collisions on a Road

### *Stacks & Queues · String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2211** | 🟡 Medium | String, Stack, Simulation | [`Solution2211_CountCollisionsOnARoad_Approach1.java`](./Solution2211_CountCollisionsOnARoad_Approach1.java) · [`Solution2211_CountCollisionsOnARoad_Approach2.java`](./Solution2211_CountCollisionsOnARoad_Approach2.java) · [`Solution2211_CountCollisionsOnARoad_Approach3.java`](./Solution2211_CountCollisionsOnARoad_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-collisions-on-a-road/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cars on an infinitely long road. The cars are numbered from `0` to `n - 1` from left to right and each car is present at a **unique** point.

You are given a **0-indexed** string `directions` of length `n`. `directions[i]` can be either `'L'`, `'R'`, or `'S'` denoting whether the `i^th` car is moving towards the **left** , towards the **right** , or **staying** at its current point respectively. Each moving car has the **same speed**.

The number of collisions can be calculated as follows:

  * When two cars moving in **opposite** directions collide with each other, the number of collisions increases by `2`.
  * When a moving car collides with a stationary car, the number of collisions increases by `1`.



After a collision, the cars involved can no longer move and will stay at the point where they collided. Other than that, cars cannot change their state or direction of motion.

Return _the**total number of collisions** that will happen on the road_.

**Example 1:**
    
    
    **Input:** directions = "RLRSLL"
    **Output:** 5
    **Explanation:**
    The collisions that will happen on the road are:
    - Cars 0 and 1 will collide with each other. Since they are moving in opposite directions, the number of collisions becomes 0 + 2 = 2.
    - Cars 2 and 3 will collide with each other. Since car 3 is stationary, the number of collisions becomes 2 + 1 = 3.
    - Cars 3 and 4 will collide with each other. Since car 3 is stationary, the number of collisions becomes 3 + 1 = 4.
    - Cars 4 and 5 will collide with each other. After car 4 collides with car 3, it will stay at the point of collision and get hit by car 5. The number of collisions becomes 4 + 1 = 5.
    Thus, the total number of collisions that will happen on the road is 5. 
    

**Example 2:**
    
    
    **Input:** directions = "LLRR"
    **Output:** 0
    **Explanation:**
    No cars will collide with each other. Thus, the total number of collisions that will happen on the road is 0.

**Constraints:**

  * `1 <= directions.length <= 10^5`
  * `directions[i]` is either `'L'`, `'R'`, or `'S'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2211_CountCollisionsOnARoad_Approach1.java`](./Solution2211_CountCollisionsOnARoad_Approach1.java)

```java
import java.util.*;

public class Solution2211_CountCollisionsOnARoad_Approach1 {

    public int countCollisions(String directions) {
        int res = 0;
        int flag = -1;
        for (char c : directions.toCharArray()) {
            if (c == 'L') {
                if (flag >= 0) {
                    res += flag + 1;
                    flag = 0;
                }
            } else if (c == 'S') {
                if (flag > 0) {
                    res += flag;
                }
                flag = 0;
            } else {
                if (flag >= 0) {
                    flag++;
                } else {
                    flag = 1;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2211_CountCollisionsOnARoad_Approach2.java`](./Solution2211_CountCollisionsOnARoad_Approach2.java)

```java
import java.util.*;

public class Solution2211_CountCollisionsOnARoad_Approach2 {

    public int countCollisions(String directions) {
        int n = directions.length();
        int l = 0;
        int r = n - 1;

        while (l < n && directions.charAt(l) == 'L') {
            l++;
        }

        while (r >= l && directions.charAt(r) == 'R') {
            r--;
        }

        int res = 0;
        for (int i = l; i <= r; i++) {
            if (directions.charAt(i) != 'S') {
                res++;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: 2-pointer is good|beats 100% — [`Solution2211_CountCollisionsOnARoad_Approach3.java`](./Solution2211_CountCollisionsOnARoad_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use 2 pointers to solve
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|D|`
2. if `n==1` return 0 as an early stop
3. Initialize `l=0, r=n-1`
4. `while (l<r && D[l]=='L') l++;` no collision; C. c+ can drop off `l<r`
5. `while (l<r && D[r]=='R') r--;` no collision
6. if `l>=r` return 0
7. Set `col=0`
8. Proceed a nested loop as follows:

9. The previous nested loop can be simplied to a single loop; a simple version is done. +2 increment happens only when there exist the substring "RL", but they contribute exactly 2 chars !='S'. After the collision, they become 'S'. So counting `D[i]!='S'` in beween is correct.
10. Add a Python code
11. Add C++ with `std::count_if`
12. Add a Java code.
13. Add a C code.
14. Add a C++ variant
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms**

**Simple Variants|C,C++0ms**

**C++ using count_if|0ms**

**C++ variant**

_Explanation source: [original post](https://leetcode.com/problems/count-collisions-on-a-road/solutions/7390219/)_

```java
import java.util.*;

public class Solution2211_CountCollisionsOnARoad_Approach3 {
    public int countCollisions(String D) {
        final int n=D.length();
        if (n==1) return 0;
        int l=0, r=n-1;
        while (l<r && D.charAt(l)=='L') l++;
        while (l<r && D.charAt(r)=='R') r--;
        if (l>=r) return 0;
        int col=0;
        for( ; l<=r; l++){
           col+=(D.charAt(l)!='S'?1:0);
        }
        return col;  
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2211_CountCollisionsOnARoad_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2211_count_collisions_on_a_road/java/Solution2211_CountCollisionsOnARoad_Approach1Test.java)
- [`Solution2211_CountCollisionsOnARoad_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2211_count_collisions_on_a_road/java/Solution2211_CountCollisionsOnARoad_Approach2Test.java)
- [`Solution2211_CountCollisionsOnARoad_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2211_count_collisions_on_a_road/java/Solution2211_CountCollisionsOnARoad_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
