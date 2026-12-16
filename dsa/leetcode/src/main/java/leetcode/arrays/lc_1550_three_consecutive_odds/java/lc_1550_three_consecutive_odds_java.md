<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1550 — Three Consecutive Odds

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1550** | 🟢 Easy | Array | [`Solution1550_ThreeConsecutiveOdds_Approach1.java`](./Solution1550_ThreeConsecutiveOdds_Approach1.java) · [`Solution1550_ThreeConsecutiveOdds_Approach2.java`](./Solution1550_ThreeConsecutiveOdds_Approach2.java) · [`Solution1550_ThreeConsecutiveOdds_Approach3.java`](./Solution1550_ThreeConsecutiveOdds_Approach3.java) | [Open Problem](https://leetcode.com/problems/three-consecutive-odds/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, return `true` if there are three consecutive odd numbers in the array. Otherwise, return `false`. 

**Example 1:**
    
    
    **Input:** arr = [2,6,4,1]
    **Output:** false
    **Explanation:** There are no three consecutive odds.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,34,3,4,5,7,23,12]
    **Output:** true
    **Explanation:** [5,7,23] are three consecutive odds.
    

**Constraints:**

  * `1 <= arr.length <= 1000`
  * `1 <= arr[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1550_ThreeConsecutiveOdds_Approach1.java`](./Solution1550_ThreeConsecutiveOdds_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**If you want a video for this question please write in the comments**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires checking if there are any three consecutive odd numbers in the given array. This can be solved by iterating through the array and maintaining a count of consecutive odd numbers. When the count reaches three, we return `true`. If we encounter an even number, we reset the count.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize a counter `count` to 0.
2. Iterate through each element in the array.
3. For each element, check if it is odd:
   - If it is odd and `count` is less than 2, increment the count.
   - If it is odd and `count` is 2, return `true` since we have found three consecutive odd numbers.
   - If it is even, reset the count to 0.
4. If the loop completes without finding three consecutive odd numbers, return `false`.

**Complexity**

- **Time Complexity**: \\(O(n)\\), where \\(n\\) is the length of the array. This is because we iterate through the array once.
- **Space Complexity**: \\(O(1)\\). No extra space is required except for a few variables.

**Step-by-Step Explanation**

1. **Initialization**:
    - We start with a counter `count` set to `0`. This counter will keep track of the number of consecutive odd numbers encountered.

2. **Iteration Through the Array**:
    - We iterate through each element in the array `arr`.
    - For each element, we check if it is odd (`num % 2 != 0`).
    - If the element is odd, we increment the counter `count`.
    - If the element is even, we reset the counter `count` to `0`.
    - If the counter `count` reaches `3`, we return `true` as we have found three consecutive odd numbers.
    - If we finish iterating through the array without the counter `count` reaching `3`, we return `false`.

**Example**

Input: `arr = [1, 2, 34, 3, 4, 5, 7, 23, 12]`

Output: `true` (Explanation: `[5, 7, 23]` are three consecutive odd numbers)

| Index | Element (num) | `num % 2 != 0` | `count` (Before) | `count` (After) | Action            |
|-------|----------------|----------------|-------------------|------------------|-------------------|
| 0     | 1              | True           | 0                 | 1                | Increment count   |
| 1     | 2              | False          | 1                 | 0                | Reset count       |
| 2     | 34             | False          | 0                 | 0                | Reset count       |
| 3     | 3              | True           | 0                 | 1                | Increment count   |
| 4     | 4              | False          | 1                 | 0                | Reset count       |
| 5     | 5              | True           | 0                 | 1                | Increment count   |
| 6     | 7              | True           | 1                 | 2                | Increment count   |
| 7     | 23             | True           | 2                 | 3                | Increment count, Return true |
| 8     | 12             | -              | -                 | -                | - (Not reached)   |

**Final State**

At index `7`, we found three consecutive odd numbers: `5, 7, 23`. Therefore, we return `true`.

_Explanation source: [original post](https://leetcode.com/problems/three-consecutive-odds/solutions/5393466/)_

```java
import java.util.*;

public class Solution1550_ThreeConsecutiveOdds_Approach1 {

    public boolean threeConsecutiveOdds(int[] arr) {
        // Loop through the array up to the third-to-last element
        for (int i = 0; i < arr.length - 2; i++) {
            // Check if the current element and the next two elements are all odd
            if (arr[i] % 2 == 1 && arr[i + 1] % 2 == 1 && arr[i + 2] % 2 == 1) {
                return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1550_ThreeConsecutiveOdds_Approach2.java`](./Solution1550_ThreeConsecutiveOdds_Approach2.java)

```java
import java.util.*;

public class Solution1550_ThreeConsecutiveOdds_Approach2 {

    public boolean threeConsecutiveOdds(int[] arr) {
        int consecutiveOdds = 0;

        // Loop through each element in the array
        for (int i = 0; i < arr.length; i++) {
            // Increment the counter if the number is odd,
            // else reset the counter
            if (arr[i] % 2 == 1) {
                consecutiveOdds++;
            } else {
                consecutiveOdds = 0;
            }

            // Check if there are three consecutive odd numbers
            if (consecutiveOdds == 3) {
                return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1550_ThreeConsecutiveOdds_Approach3.java`](./Solution1550_ThreeConsecutiveOdds_Approach3.java)

```java
import java.util.*;

public class Solution1550_ThreeConsecutiveOdds_Approach3 {

    public boolean threeConsecutiveOdds(int[] arr) {
        // Loop through the array up to the third-to-last element
        for (int i = 0; i < arr.length - 2; i++) {
            int product = arr[i] * arr[i + 1] * arr[i + 2];
            // Check if the product is odd
            if (product % 2 == 1) return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1550_ThreeConsecutiveOdds_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1550_three_consecutive_odds/java/Solution1550_ThreeConsecutiveOdds_Approach1Test.java)
- [`Solution1550_ThreeConsecutiveOdds_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1550_three_consecutive_odds/java/Solution1550_ThreeConsecutiveOdds_Approach2Test.java)
- [`Solution1550_ThreeConsecutiveOdds_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1550_three_consecutive_odds/java/Solution1550_ThreeConsecutiveOdds_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
