<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #514 — Freedom Trail

### *Dynamic Programming · String, Dynamic Programming, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#514** | 🔴 Hard | String, Dynamic Programming, Depth-First Search, Breadth-First Search | [`Solution0514_FreedomTrail_Approach1.java`](./Solution0514_FreedomTrail_Approach1.java) · [`Solution0514_FreedomTrail_Approach2.java`](./Solution0514_FreedomTrail_Approach2.java) · [`Solution0514_FreedomTrail_Approach3.java`](./Solution0514_FreedomTrail_Approach3.java) | [Open Problem](https://leetcode.com/problems/freedom-trail/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In the video game Fallout 4, the quest **"Road to Freedom"** requires players to reach a metal dial called the **"Freedom Trail Ring"** and use the dial to spell a specific keyword to open the door.

Given a string `ring` that represents the code engraved on the outer ring and another string `key` that represents the keyword that needs to be spelled, return _the minimum number of steps to spell all the characters in the keyword_.

Initially, the first character of the ring is aligned at the `"12:00"` direction. You should spell all the characters in `key` one by one by rotating `ring` clockwise or anticlockwise to make each character of the string key aligned at the `"12:00"` direction and then by pressing the center button.

At the stage of rotating the ring to spell the key character `key[i]`:

  1. You can rotate the ring clockwise or anticlockwise by one place, which counts as **one step**. The final purpose of the rotation is to align one of `ring`'s characters at the `"12:00"` direction, where this character must equal `key[i]`.
  2. If the character `key[i]` has been aligned at the `"12:00"` direction, press the center button to spell, which also counts as **one step**. After the pressing, you could begin to spell the next character in the key (next stage). Otherwise, you have finished all the spelling.



**Example 1:**

![](./images/lc_0514_freedom_trail_img1.jpg)
    
    
    **Input:** ring = "godding", key = "gd"
    **Output:** 4
    **Explanation:**
    For the first key character 'g', since it is already in place, we just need 1 step to spell this character. 
    For the second key character 'd', we need to rotate the ring "godding" anticlockwise by two steps to make it become "ddinggo".
    Also, we need 1 more step for spelling.
    So the final output is 4.
    

**Example 2:**
    
    
    **Input:** ring = "godding", key = "godding"
    **Output:** 13
    

**Constraints:**

  * `1 <= ring.length, key.length <= 100`
  * `ring` and `key` consist of only lower case English letters.
  * It is guaranteed that `key` could always be spelled by rotating `ring`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0514_FreedomTrail_Approach1.java`](./Solution0514_FreedomTrail_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Explanation:
This code implements a dynamic programming approach with memoization to solve the problem of finding the minimum number of steps needed to spell out a given key on a ring. The ring consists of characters arranged in a circular manner. The algorithm initializes a memoization array to store previously calculated results to avoid redundant computations.

Approach:

Convert the ring string into a character array and store the positions of each character in a list of arrays.
Initialize a memoization array to store the minimum steps required to reach each position for each character index in the key.
Use a recursive function (helper) to explore all possible transitions from the current character to the next character in the key.
Within the helper function, calculate the minimum steps needed to transition to each possible position for the current character in the ring.
Update the memoization array with the minimum steps calculated.
Return the minimum steps needed to spell out the entire key.
Optimization:
Utilizing dynamic programming with memoization optimizes the solution by avoiding redundant calculations. Storing the positions of each character in the ring allows for efficient lookup during the recursion process. Additionally, the use of memoization ensures that previously calculated results are reused, reducing the overall time complexity of the algorithm.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/freedom-trail/solutions/5077455/)_

```java
import java.util.*;

public class Solution0514_FreedomTrail_Approach1 {
    private static final int MAX = Integer.MAX_VALUE;

    public int findRotateSteps(String ring, String key) {
        return tryLock(0, 0, ring, key, MAX);
    }

    // Find the minimum steps between two indexes of ring
    private int countSteps(int curr, int next, int ringLength) {
        int stepsBetween = Math.abs(curr - next);
        int stepsAround = ringLength - stepsBetween;
        return Math.min(stepsBetween, stepsAround);
    }

    // Find the minimum number of steps to spell the keyword
    public int tryLock(int ringIndex, int keyIndex, String ring, String key, int minSteps) {
        // If we reach the end of the key, it has been spelled
        if (keyIndex == key.length()) {
            return 0;
        }
        // For each occurrence of the character at key_index of key in ring
        // Calculate the minimum steps to that character from the ringIndex of ring
        for (int i = 0; i < ring.length(); i++) {
            if (ring.charAt(i) == key.charAt(keyIndex)) {
                int totalSteps = countSteps(ringIndex, i, ring.length()) + 1 + 
                                            tryLock(i, keyIndex + 1, ring, key, MAX);
                minSteps = Math.min(minSteps, totalSteps);
            }
        }
        return minSteps;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0514_FreedomTrail_Approach2.java`](./Solution0514_FreedomTrail_Approach2.java)

```java
import java.util.*;

public class Solution0514_FreedomTrail_Approach2 {
    private static final int MAX = Integer.MAX_VALUE;

    public int findRotateSteps(String ring, String key) {
        Map<Pair<Integer, Integer>, Integer> bestSteps = new HashMap<>();
        return tryLock(0, 0, ring, key, MAX, bestSteps);
    }

    // Find the minimum steps between two indexes of ring
    private int countSteps(int curr, int next, int ringLength) {
        int stepsBetween = Math.abs(curr - next);
        int stepsAround = ringLength - stepsBetween;
        return Math.min(stepsBetween, stepsAround);
    }

    public int tryLock(int ringIndex, int keyIndex, String ring, String key, int minSteps,
            Map<Pair<Integer, Integer>, Integer> bestSteps) {
        // If we have already calculated this sub-problem, return the result
        if (bestSteps.containsKey(new Pair<>(ringIndex, keyIndex))) {
            return bestSteps.get(new Pair<>(ringIndex, keyIndex));
        }
        // If we reach the end of the key, it has been spelled
        if (keyIndex == key.length()) {
            return 0;
        }
        // For each occurrence of the character at keyIndex of key in ring
        // Calculate and save the minimum steps to that character from the ringIndex of ring
        for (int charIndex = 0; charIndex < ring.length(); charIndex++) {
            if (ring.charAt(charIndex) == key.charAt(keyIndex)) {
                int totalSteps = countSteps(ringIndex, charIndex, ring.length()) + 1
                                            + tryLock(charIndex, keyIndex + 1, ring, key, MAX, bestSteps);
                minSteps = Math.min(minSteps, totalSteps);
                bestSteps.put(new Pair<>(ringIndex, keyIndex), minSteps);
            }
        }
        return minSteps;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0514_FreedomTrail_Approach3.java`](./Solution0514_FreedomTrail_Approach3.java)

```java
import java.util.*;

public class Solution0514_FreedomTrail_Approach3 {
    public int findRotateSteps(String ring, String key) {
        int ringLen = ring.length();
        int keyLen = key.length();
        int[][] bestSteps = new int[ringLen][keyLen + 1];
        // Initialize values of best_steps to largest integer
        for (int[] row : bestSteps) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        // Initialize last column to zero to represent the word has been spelled 
        for (int i = 0; i < ring.length(); i++) {
            bestSteps[i][keyLen] = 0;
        }
        // For each occurrence of the character at keyIndex of key in ring
        // Stores minimum steps to the character from ringIndex of ring
        for (int keyIndex = keyLen - 1; keyIndex >= 0; keyIndex--) {
            for (int ringIndex = 0; ringIndex < ringLen; ringIndex++) {
                for (int charIndex = 0; charIndex < ringLen; charIndex++) {
                    if (ring.charAt(charIndex) == key.charAt(keyIndex)) {
                        bestSteps[ringIndex][keyIndex] = Math.min(bestSteps[ringIndex][keyIndex],
                                1 + countSteps(ringIndex, charIndex, ringLen)
                                + bestSteps[charIndex][keyIndex + 1]);
                    }
                }
            }
        }
        return bestSteps[0][0];
    }

    // Find the minimum steps between two indexes of ring
    private int countSteps(int curr, int next, int ringLength) {
        int stepsBetween = Math.abs(curr - next);
        int stepsAround = ringLength - stepsBetween;
        return Math.min(stepsBetween, stepsAround);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0514_FreedomTrail_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0514_freedom_trail/java/Solution0514_FreedomTrail_Approach1Test.java)
- [`Solution0514_FreedomTrail_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0514_freedom_trail/java/Solution0514_FreedomTrail_Approach2Test.java)
- [`Solution0514_FreedomTrail_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0514_freedom_trail/java/Solution0514_FreedomTrail_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
