<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1033 — Moving Stones Until Consecutive

### *Bit Manipulation & Math · Math, Brainteaser*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1033** | 🟡 Medium | Math, Brainteaser | [`Solution1033_MovingStonesUntilConsecutive.java`](./Solution1033_MovingStonesUntilConsecutive.java) | [Open Problem](https://leetcode.com/problems/moving-stones-until-consecutive/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are three stones in different positions on the X-axis. You are given three integers `a`, `b`, and `c`, the positions of the stones.

In one move, you pick up a stone at an endpoint (i.e., either the lowest or highest position stone), and move it to an unoccupied position between those endpoints. Formally, let's say the stones are currently at positions `x`, `y`, and `z` with `x < y < z`. You pick up the stone at either position `x` or position `z`, and move that stone to an integer position `k`, with `x < k < z` and `k != y`.

The game ends when you cannot make any more moves (i.e., the stones are in three consecutive positions).

Return _an integer array_`answer` _of length_`2` _where_ :

  * `answer[0]` _is the minimum number of moves you can play, and_
  * `answer[1]` _is the maximum number of moves you can play_.



**Example 1:**
    
    
    **Input:** a = 1, b = 2, c = 5
    **Output:** [1,2]
    **Explanation:** Move the stone from 5 to 3, or move the stone from 5 to 4 to 3.
    

**Example 2:**
    
    
    **Input:** a = 4, b = 3, c = 2
    **Output:** [0,0]
    **Explanation:** We cannot make any moves.
    

**Example 3:**
    
    
    **Input:** a = 3, b = 5, c = 1
    **Output:** [1,2]
    **Explanation:** Move the stone from 1 to 4; or move the stone from 1 to 2 to 4.
    

**Constraints:**

  * `1 <= a, b, c <= 100`
  * `a`, `b`, and `c` have different values.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Edgecases || Java || C++ — [`Solution1033_MovingStonesUntilConsecutive.java`](./Solution1033_MovingStonesUntilConsecutive.java)

#### 📝 Explanation

**Intuition**

- Intuition can be formed with the following hint
- For the minimum: We can always do it in at most 2 moves, by moving one stone next to another, then the third stone next to the other two. When can we do it in 1 move? 0 moves? For the maximum: Every move, the maximum position minus the minimum position must decrease by at least 1.
- Check the cases.

**Approach**

- If a,b,c are consecutive no need to move the stones. It implies `min=0` and `max=0`
- If not consecutive,minimum moves would be either 1 or 2
- If eiter of the pair has a gap less than or equal to 2 the other stone can be moved in between them. It implies `min=1` else `min=2`.
- If not consecutive, `max` can be the difference between 1st stone and last stone -1 (stone cannot be placed on the existing stone)
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(3) =>O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/moving-stones-until-consecutive/solutions/6294079/)_

```java
import java.util.*;

public class Solution1033_MovingStonesUntilConsecutive {
    public int[] numMovesStones(int a, int b, int c) {
        int [] arr = new int[3];
        arr[0]=a;
        arr[1]=b;
        arr[2]=c;
        Arrays.sort(arr);
        int min=0;
        int max=0;
        if(arr[2]-arr[0]==2){
            return new int[]{0,0};
        }
        if(Math.min(arr[1]-arr[0],arr[2]-arr[1])<=2){
            min=1;
        }
        else{
            min=2;
        }
        max=arr[2]-arr[0]-2;
        return new int[]{min,max};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1033_MovingStonesUntilConsecutiveTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1033_moving_stones_until_consecutive/java/Solution1033_MovingStonesUntilConsecutiveTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
