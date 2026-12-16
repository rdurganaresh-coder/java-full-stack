<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2582 — Pass the Pillow

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2582** | 🟢 Easy | Math, Simulation | [`Solution2582_PassThePillow_Approach1.java`](./Solution2582_PassThePillow_Approach1.java) · [`Solution2582_PassThePillow_Approach2.java`](./Solution2582_PassThePillow_Approach2.java) | [Open Problem](https://leetcode.com/problems/pass-the-pillow/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` people standing in a line labeled from `1` to `n`. The first person in the line is holding a pillow initially. Every second, the person holding the pillow passes it to the next person standing in the line. Once the pillow reaches the end of the line, the direction changes, and people continue passing the pillow in the opposite direction.

  * For example, once the pillow reaches the `n^th` person they pass it to the `n - 1^th` person, then to the `n - 2^th` person and so on.



Given the two positive integers `n` and `time`, return _the index of the person holding the pillow after_`time` _seconds_.

**Example 1:**
    
    
    **Input:** n = 4, time = 5
    **Output:** 2
    **Explanation:** People pass the pillow in the following way: 1 -> 2 -> 3 -> 4 -> 3 -> 2.
    After five seconds, the 2^nd person is holding the pillow.
    

**Example 2:**
    
    
    **Input:** n = 3, time = 2
    **Output:** 3
    **Explanation:** People pass the pillow in the following way: 1 -> 2 -> 3.
    After two seconds, the 3^r^d person is holding the pillow.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `1 <= time <= 1000`



**Note:** This question is the same as [ 3178: Find the Child Who Has the Ball After K Seconds.](https://leetcode.com/problems/find-the-child-who-has-the-ball-after-k-seconds/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2582_PassThePillow_Approach1.java`](./Solution2582_PassThePillow_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Going forward and back to the original position,
take `n * 2 - 2` steps.
<br>

**Explanation**

One loop take `n * 2 - 2` steps,
so we can first do `time %= (n * 2 - 2)` to save the `time`.

Now we are still at position `1`
and it takes `n - 1` steps from `1` to `n`.

If `times < n - 1`, not reach `n` yet.
If `times > n - 1`, will go back from `n`.

We calculate the distance from `n`,
which `abs(n - 1 - time)`,
and return `n - abs(n - 1 - time)`.
<br>

**Complexity**

Time `O(1)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/pass-the-pillow/solutions/3258156/)_

```java
import java.util.*;

public class Solution2582_PassThePillow_Approach1 {

    public int passThePillow(int n, int time) {
        int currentPillowPosition = 1;
        int currentTime = 0;
        int direction = 1;
        while (currentTime < time) {
            if (
                0 < currentPillowPosition + direction &&
                currentPillowPosition + direction <= n
            ) {
                currentPillowPosition += direction;
                currentTime++;
            } else {
                // Reverse the direction if the next position is out of bounds
                direction *= -1;
            }
        }
        return currentPillowPosition;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2582_PassThePillow_Approach2.java`](./Solution2582_PassThePillow_Approach2.java)

```java
import java.util.*;

public class Solution2582_PassThePillow_Approach2 {

    public int passThePillow(int n, int time) {
        // Calculate the number of complete rounds of pillow passing
        int fullRounds = time / (n - 1);

        // Calculate the remaining time after complete rounds
        int extraTime = time % (n - 1);

        // Determine the position of the person holding the pillow
        // If fullRounds is even, the pillow is moving forward.
        // If fullRounds is odd, the pillow is moving backward.
        if (fullRounds % 2 == 0) {
            return extraTime + 1; // Position when moving forward
        } else {
            return n - extraTime; // Position when moving backward
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2582_PassThePillow_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2582_pass_the_pillow/java/Solution2582_PassThePillow_Approach1Test.java)
- [`Solution2582_PassThePillow_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2582_pass_the_pillow/java/Solution2582_PassThePillow_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
