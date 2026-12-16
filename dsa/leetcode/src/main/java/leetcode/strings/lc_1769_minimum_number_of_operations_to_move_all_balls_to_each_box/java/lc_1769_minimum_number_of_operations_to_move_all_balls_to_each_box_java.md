<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1769 — Minimum Number of Operations to Move All Balls to Each Box

### *Strings · Array, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1769** | 🟡 Medium | Array, String, Prefix Sum | [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1.java`](./Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1.java) · [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2.java`](./Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2.java) · [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3.java`](./Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` boxes. You are given a binary string `boxes` of length `n`, where `boxes[i]` is `'0'` if the `i^th` box is **empty** , and `'1'` if it contains **one** ball.

In one operation, you can move **one** ball from a box to an adjacent box. Box `i` is adjacent to box `j` if `abs(i - j) == 1`. Note that after doing so, there may be more than one ball in some boxes.

Return an array `answer` of size `n`, where `answer[i]` is the **minimum** number of operations needed to move all the balls to the `i^th` box.

Each `answer[i]` is calculated considering the **initial** state of the boxes.

**Example 1:**
    
    
    **Input:** boxes = "110"
    **Output:** [1,1,3]
    **Explanation:** The answer for each box is as follows:
    1) First box: you will have to move one ball from the second box to the first box in one operation.
    2) Second box: you will have to move one ball from the first box to the second box in one operation.
    3) Third box: you will have to move one ball from the first box to the third box in two operations, and move one ball from the second box to the third box in one operation.
    

**Example 2:**
    
    
    **Input:** boxes = "001011"
    **Output:** [11,8,5,4,3,4]

**Constraints:**

  * `n == boxes.length`
  * `1 <= n <= 2000`
  * `boxes[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1.java`](./Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1.java)

```java
import java.util.*;

public class Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1 {

    public int[] minOperations(String boxes) {
        int[] answer = new int[boxes.length()];
        for (int currentBox = 0; currentBox < boxes.length(); currentBox++) {
            // If the current box contains a ball, calculate the number of moves for every box.
            if (boxes.charAt(currentBox) == '1') {
                for (
                    int newPosition = 0;
                    newPosition < boxes.length();
                    newPosition++
                ) {
                    answer[newPosition] += Math.abs(newPosition - currentBox);
                }
            }
        }
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2.java`](./Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2.java)

```java
import java.util.*;

public class Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2 {

    public int[] minOperations(String boxes) {
        int n = boxes.length();
        int[] answer = new int[n];

        int ballsToLeft = 0, movesToLeft = 0;
        int ballsToRight = 0, movesToRight = 0;

        // Single pass: calculate moves from both left and right
        for (int i = 0; i < n; i++) {
            // Left pass
            answer[i] += movesToLeft;
            ballsToLeft += Character.getNumericValue(boxes.charAt(i));
            movesToLeft += ballsToLeft;

            // Right pass
            int j = n - 1 - i;
            answer[j] += movesToRight;
            ballsToRight += Character.getNumericValue(boxes.charAt(j));
            movesToRight += ballsToRight;
        }

        return answer;
    }
}
```

### 💡 Approach 3: Beats 100% Prefix | Suffix Array Detailed Explanation  — [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3.java`](./Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3.java)

#### 📝 Explanation

**🧠 Problem Understanding and Intuition**

The problem is about calculating the minimum number of operations needed to move all balls to each box in a binary string, where:
- `1` indicates the presence of a ball in the box.
- `0` indicates the box is empty.

**🔑 Key Insight**

Instead of calculating the operations naively for every box (which would result in $$O(n^2)$$ time complexity), we can optimize by:
1. Splitting the calculation into **prefix traversal** (left-to-right) and **suffix traversal** (right-to-left).
2. Using cumulative counts and distances to compute the result in $$O(n)$$ time.
---
**Approach**

**Key Idea**

We can calculate the minimum operations for each box by summing:
1. **Operations to move balls from the left side (prefix traversal)**.
2. **Operations to move balls from the right side (suffix traversal)**.

**Steps**

1. **Initialize Variables:**
   - A `distances` array to store the result for each box.
   - Two sets of counters:
     - `prefixCount` and `prefixSum` for the left-to-right traversal.
     - `suffixCount` and `suffixSum` for the right-to-left traversal.

2. **Prefix Traversal (Left to Right):**
   - Traverse the string from left to right.
   - Maintain `prefixCount` (number of balls encountered so far) and `prefixSum` (total operations for all balls encountered so far).
   - For each box:
     - Calculate the operations needed to bring all balls to this box based on `prefixCount` and `prefixSum`.
The prefix formula calculates the minimum number of moves to bring all balls to box `i`.
It uses the formula: `distances[i] = prefixCount * i - prefixSum`.
- `prefixCount` counts how many balls are to the left of box `i`.
- `prefixSum` accumulates the sum of the indices of boxes with balls to the left of `i`.
This formula efficiently computes the result by considering how far each ball needs to move.

3. **Suffix Traversal (Right to Left):**
   - Traverse the string from right to left.
   - Maintain `suffixCount` (number of balls encountered so far) and `suffixSum` (total operations for all balls encountered so far).
   - For each box:
     - Add the operations needed to bring all balls from the right to this box.

4. **Combine Results:**
   - The total operations for each box are the sum of operations from the prefix and suffix traversals.

---

**Complexity**

- **Time complexity:**
  $$O(n)$$
  - We perform two linear traversals of the string.

- **Space complexity:**
  $$O(n)$$
  - We use an auxiliary array (`distances`) to store the results.

---

**Example Walkthrough**

**Input**

`boxes = "110"`

---

**Prefix Traversal**

| Index | `prefixCount` | `prefixSum` | Operations at Index | Explanation                            |
|-------|---------------|-------------|----------------------|----------------------------------------|
|   0   |       0       |      0      |          0           | No balls encountered yet.              |
|   1   |       1       |      0      |          1           | One ball encountered at index 0.       |
|   2   |       2       |      1      |          3           | Two balls: one from index 0, one from 1.|

Result after prefix traversal: `[0, 1, 3]`.

---

**Suffix Traversal**

| Index | `suffixCount` | `suffixSum` | Operations at Index | Explanation                            |
|-------|---------------|-------------|----------------------|----------------------------------------|
|   2   |       0       |      0      |          0           | No balls encountered yet.              |
|   1   |       0       |      0      |          0           |No       |
|   0   |       1       |      1      |          1           | One balls: one from index 1|

Result after suffix traversal: `[1, 0, 0]`.

---

**Combine Results**

| Index | Prefix Operations | Suffix Operations | Total Operations |
|-------|-------------------|-------------------|------------------|
|   0   |         0         |         1         |        1         |
|   1   |         1         |         0         |        1         |
|   2   |         3         |         0         |        3         |

Final result: `[1, 2, 3]`.

---

---
**Join For detailed maths formula and intitutive code idea thinking And More Secret Solutions**

**[Telegram](https://t.me/leetmath)**

**This Method Is New So That Why It is Here**

**With Formula**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/solutions/6236487/)_

```java
import java.util.*;

public class Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3 {
    public int[] minOperations(String boxes) {
        int n = boxes.length();
        int[] distances = new int[n];

        int prefixCount = 0;
        int prefixSum = 0;

        for (int i = 0; i < n; ++i) {
            distances[i] = prefixCount * i - prefixSum;
            if (boxes.charAt(i) == '1') {
                ++prefixCount;
                prefixSum += i;
            }
        }

        int suffixCount = 0;
        int suffixSum = 0;

        for (int i = n - 1; i >= 0; --i) {
            distances[i] += suffixSum - suffixCount * i;
            if (boxes.charAt(i) == '1') {
                ++suffixCount;
                suffixSum += i;
            }
        }

        return distances;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1769_minimum_number_of_operations_to_move_all_balls_to_each_box/java/Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1Test.java)
- [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1769_minimum_number_of_operations_to_move_all_balls_to_each_box/java/Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach2Test.java)
- [`Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1769_minimum_number_of_operations_to_move_all_balls_to_each_box/java/Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
