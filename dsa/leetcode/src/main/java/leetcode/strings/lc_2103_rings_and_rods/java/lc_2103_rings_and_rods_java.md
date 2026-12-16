<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2103 — Rings and Rods

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2103** | 🟢 Easy | Hash Table, String | [`Solution2103_RingsAndRods.java`](./Solution2103_RingsAndRods.java) | [Open Problem](https://leetcode.com/problems/rings-and-rods/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` rings and each ring is either red, green, or blue. The rings are distributed **across ten rods** labeled from `0` to `9`.

You are given a string `rings` of length `2n` that describes the `n` rings that are placed onto the rods. Every two characters in `rings` forms a **color-position pair** that is used to describe each ring where:

  * The **first** character of the `i^th` pair denotes the `i^th` ring's **color** (`'R'`, `'G'`, `'B'`).
  * The **second** character of the `i^th` pair denotes the **rod** that the `i^th` ring is placed on (`'0'` to `'9'`).



For example, `"R3G2B1"` describes `n == 3` rings: a red ring placed onto the rod labeled 3, a green ring placed onto the rod labeled 2, and a blue ring placed onto the rod labeled 1.

Return _the number of rods that have**all three colors** of rings on them._

**Example 1:**

![](./images/lc_2103_rings_and_rods_img1.png)
    
    
    **Input:** rings = "B0B6G0R6R0R6G9"
    **Output:** 1
    **Explanation:** 
    - The rod labeled 0 holds 3 rings with all colors: red, green, and blue.
    - The rod labeled 6 holds 3 rings, but it only has red and blue.
    - The rod labeled 9 holds only a green ring.
    Thus, the number of rods with all three colors is 1.
    

**Example 2:**

![](./images/lc_2103_rings_and_rods_img2.png)
    
    
    **Input:** rings = "B0R0G0R9R0B0G0"
    **Output:** 1
    **Explanation:** 
    - The rod labeled 0 holds 6 rings with all colors: red, green, and blue.
    - The rod labeled 9 holds only a red ring.
    Thus, the number of rods with all three colors is 1.
    

**Example 3:**
    
    
    **Input:** rings = "G4"
    **Output:** 0
    **Explanation:** 
    Only one ring is given. Thus, no rods have all three colors.
    

**Constraints:**

  * `rings.length == 2 * n`
  * `1 <= n <= 100`
  * `rings[i]` where `i` is **even** is either `'R'`, `'G'`, or `'B'` (**0-indexed**).
  * `rings[i]` where `i` is **odd** is a digit from `'0'` to `'9'` (**0-indexed**).

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution2103_RingsAndRods.java`](./Solution2103_RingsAndRods.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Gist of the Problem**

Imagine you have a set of 10 rods numbered 0 to 9. You also have a collection of rings that are either Red (R), Green (G), or Blue (B). You're given a string that tells you which rod each ring is placed on. The goal is to find out how many rods have rings of *all three* colors (R, G, and B).

**The Java Code Explained**

**Iteration Table (Example: rings = "B0R0G0R9")**

Here's a table showing how the `masks` array changes during the first loop:

| i   | color | rod | maskValue | masks[rod] (Before) | masks[rod] (After) | Explanation                                                                 |
|-----|-------|-----|-----------|-----------------------|----------------------|-----------------------------------------------------------------------------|
| 0   | 'B'   | 0   | 4         | 0                     | 4                    | First ring on rod 0 is Blue (mask 4)                                    |
| 2   | 'R'   | 0   | 1         | 4                     | 5                    | Second ring on rod 0 is Red (mask 1). `4 | 1 = 5`                          |
| 4   | 'G'   | 0   | 2         | 5                     | 7                    | Third ring on rod 0 is Green (mask 2). `5 | 2 = 7`                         |
| 6   | 'R'   | 9   | 1         | 0                     | 1                    | First ring on rod 9 is Red (mask 1)                                    |

After the first loop, `masks` will be `{7, 0, 0, 0, 0, 0, 0, 0, 0, 1}`

The second loop then iterates through this array and increments the count to 1 because `masks[0]` is 7.

**Time and Space Complexity**

*   **Time Complexity: O(N)** where N is the length of the `rings` string. The code iterates through the string once to process the rings and then iterates through the `masks` array (which has a fixed size of 10). The string iteration dominates.
*   **Space Complexity: O(1)** (Constant Space). The `masks` array has a fixed size of 10, and we use a few integer variables. The space used doesn't depend on the size of the input.

**High-Level Solution Architecture**

1.  **Represent Colors with Bits:** Use bit manipulation (bitmasks) to represent the presence of colors on each rod. Each color corresponds to a specific bit.
2.  **Process the Input String:** Iterate through the input string and update the bitmask for each rod based on the colors of the rings on that rod.
3.  **Count Rods with All Colors:** Iterate through the array of bitmasks and count the number of rods that have all three color bits set.

_Explanation source: [original post](https://leetcode.com/problems/rings-and-rods/solutions/6799587/)_

```java
import java.util.*;

public class Solution2103_RingsAndRods {
    public int countPoints(String rings) {
        // 1. Initialize an array to store color info for each rod (0-9)
        //    Each rod will have a bitmask to represent its colors
        int[] masks = new int[10];

        // 2. Get the length of the input string
        int n = rings.length();

        // 3. Iterate through the string, processing two characters at a time
        //    (color and rod number)
        for (int i = 0; i < n; i += 2) {
            // 4. Extract the color of the ring
            char color = rings.charAt(i);

            // 5. Extract the rod number and convert it from char to integer
            int rod = rings.charAt(i + 1) - '0';

            // 6. Determine the bitmask value based on the color
            int maskValue = 0;
            if (color == 'R') {
                maskValue = 1;  // Red is represented by the 1st bit (001)
            } else if (color == 'G') {
                maskValue = 2;  // Green is represented by the 2nd bit (010)
            } else if (color == 'B') {
                maskValue = 4;  // Blue is represented by the 3rd bit (100)
            }

            // 7. Update the rod's mask by setting the corresponding color bit
            //    The |= operator performs a bitwise OR and assignment
            masks[rod] |= maskValue;
        }

        // 8. Count the number of rods that have all three colors (R, G, and B)
        int count = 0;
        for (int i = 0; i < 10; i++) {
            // 9. Check if the rod's mask is equal to 7 (1 + 2 + 4 = 7, meaning all 3 bits are set)
            if (masks[i] == 7) {
                count++; // Increment the count if all three colors are present
            }
        }

        // 10. Return the total count of rods with all three colors
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2103_RingsAndRodsTest.java`](../../../../../../test/java/leetcode/strings/lc_2103_rings_and_rods/java/Solution2103_RingsAndRodsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
