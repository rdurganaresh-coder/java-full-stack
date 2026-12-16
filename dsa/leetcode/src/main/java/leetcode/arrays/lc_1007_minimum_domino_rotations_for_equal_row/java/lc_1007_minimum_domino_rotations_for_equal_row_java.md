<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1007 — Minimum Domino Rotations For Equal Row

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1007** | 🟡 Medium | Array, Greedy | [`Solution1007_MinimumDominoRotationsForEqualRow_Approach1.java`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach1.java) · [`Solution1007_MinimumDominoRotationsForEqualRow_Approach2.java`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach2.java) · [`Solution1007_MinimumDominoRotationsForEqualRow_Approach3.java`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a row of dominoes, `tops[i]` and `bottoms[i]` represent the top and bottom halves of the `i^th` domino. (A domino is a tile with two numbers from 1 to 6 - one on each half of the tile.)

We may rotate the `i^th` domino, so that `tops[i]` and `bottoms[i]` swap values.

Return the minimum number of rotations so that all the values in `tops` are the same, or all the values in `bottoms` are the same.

If it cannot be done, return `-1`.

**Example 1:**

![](./images/lc_1007_minimum_domino_rotations_for_equal_row_img1.png)
    
    
    **Input:** tops = [2,1,2,4,2,2], bottoms = [5,2,6,2,3,2]
    **Output:** 2
    **Explanation:** 
    The first figure represents the dominoes as given by tops and bottoms: before we do any rotations.
    If we rotate the second and fourth dominoes, we can make every value in the top row equal to 2, as indicated by the second figure.
    

**Example 2:**
    
    
    **Input:** tops = [3,5,1,2,3], bottoms = [3,6,3,3,4]
    **Output:** -1
    **Explanation:** 
    In this case, it is not possible to rotate the dominoes to make one row of values equal.
    

**Constraints:**

  * `2 <= tops.length <= 2 * 10^4`
  * `bottoms.length == tops.length`
  * `1 <= tops[i], bottoms[i] <= 6`

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy / Hashmap |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution1007_MinimumDominoRotationsForEqualRow_Approach1.java`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach1.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given a row dominoes in two arrays `tops` and `bottoms` and we many rotate any value in them.
- We need to find whether its possible to make all the values same in `tops` / `bottoms`.
- If yes then we've to return the **minimum number of moves** to do so, else we've to simply return `-1`.
- **For example :** In the image given in test case 1

- If here we rotate the dominoes at 2nd and 4th place then all the `tops[i]` will have the same value, 2.
---
**💡 Approach 1 → Greedy**

- As the value on each domino can be between `1 - 6` or in the range `[1, 6]` only so we can simply **check for each number from 1 to 6** whether it is possible for all `tops` or `bottoms` to be that number and count the number of operations needed for the same.
- At the end we return the **minimum** such operation count.
- **🕒 Time Complexity →** $$O(12n) ≈ O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**🚶‍♂️Example Walkthrough**

- For `tops = [2, 1, 2, 4, 2, 2]`, `bottoms = [5, 2, 6, 2, 3, 2]`
- The initial setup looks like :

- Now we check for numbers from `1 - 6` one by one,
- At `i = 1`,

- We terminate as neither of `tops[0]` or `bottoms[0]` is equal to `1`.
- At `i = 2`,
- We can maintain both `top` and `bottom` here so we take the minimum of operations here,
- For `top`,

- For `bottom`,

- So our current `res` is the minimum of `top`, `bottom`.
- `res = min(maintaing on top, maintaining on bottom) = min(2, 4) = 2`
- As `3, 4, 5` and `6` only appear once so all of these will terminate as soon as the search starts.
- So the final answer is **res = 2**.
---
**🚀 Approach 2 → Using Hashmap**

**1️⃣ Step 1 → Storing dominoes occurrences**

- We first store the occurrence of each number in the `tops` and its occurrence in the bottoms as well only if it isn't in the same domino face to avoid `tops[i] == bottoms[i]` case.
- After this our `face[i]` stores how many times `i` appears across both rows.
---
**2️⃣ Step 2 → Starting Traversal**

- Now we start with the loop for dominoes values from `[1, 6]` using a variable `x` and check that if there are `(face[x] < tops.size())` number of dominoes or the **number of dominoes is less than the length of the row of dominoes,** then its not possible to fill the row with the dominoes of that value so we simply skip this iteration.
---
**3️⃣ Step 3 → Counting Flips Required**

- We then count the numbers of flips required to make all dominoes in `tops` or `bottoms` same.
- If there exists any case where neither the `top` can be converted to the value nor the `bottoms`, we consider this case invalid and terminate the loop.
- We use :
    - **maintainTop →** To count the number of flips to keep the value `x` **same on tops**.
    - **maintainBottom →** To count the number of flips to keep the value `x` **same on bottoms**.
- So simply for each value of `x` from `1` to `6` we count the number of flips required and maintain the `x` on `tops` or `bottoms`.
---
**4️⃣ Step 4 → Tracking Minimum Flips**

- As the question states that we need to determine the **minimum number of flips** so we store the **minimum of count of flips** from `tops` and `bottoms`.
---
**5️⃣ Step 5 → Returning the answer**

- Lastly we check that if there was any number which could be all same on `tops` or `bottoms` then we return the **minimum number of flips** else we return `-1`.
- **🕒 Time Complexity →** $$O(7n) ≈ O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**💻 Hashmap Implementation**

_Explanation source: [original post](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/solutions/6709013/)_

```java
import java.util.*;

public class Solution1007_MinimumDominoRotationsForEqualRow_Approach1 {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int res = getRotation(tops, bottoms, tops[0]);
        if (bottoms[0] != tops[0]) {
            res = Math.min(res, getRotation(tops, bottoms, bottoms[0]));
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }

    private int getRotation(int[] tops, int[] bottoms, int target) {
        int rotateTop = 0, rotateBottom = 0;
        for (int i = 0; i < tops.length; i++) {
            if (tops[i] != target && bottoms[i] != target) {
                return Integer.MAX_VALUE;
            }
            if (tops[i] != target) rotateTop++;
            if (bottoms[i] != target) rotateBottom++;
        }
        return Math.min(rotateTop, rotateBottom);
    }
}
```

### 💡 Approach 2: [Java/Python 3] one pass counting, O(A + B) w/ brief explanation and analysis. — [`Solution1007_MinimumDominoRotationsForEqualRow_Approach2.java`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach2.java)

#### 📝 Explanation

1. Count the frequency of each number in A and B, respectively;
2. Count the frequency of A[i] if A[i] == B[i];
3. If countA[i] + countB[i] - same[i] == A.length, we find a solution; otherwise, return -1;
4. min(countA[i], countB[i]) - same[i] is the answer. `countA[i] + countB[i] - same[i]` is like finding the union of two set `A` and set `B` <=> `A + B - (A & B)` -- credit to **@StarInTheNight**

_Explanation source: [original post](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/solutions/252633/)_

```java
import java.util.*;

public class Solution1007_MinimumDominoRotationsForEqualRow_Approach2 {
    public int minDominoRotations(int[] A, int[] B) {
        int[] countA = new int[7]; // countA[i] records the occurrence of i in A.
        int[] countB = new int[7]; // countB[i] records the occurrence of i in B.
        int[] same = new int[7]; // same[k] records the occurrence of k, where k == A[i] == B[i].
        for (int i = 0; i < A.length; ++i) {
            ++countA[A[i]];
            ++countB[B[i]];
            if (A[i] == B[i]) { 
                ++same[A[i]]; 
            }
        }
        for (int i = 1; i < 7; ++i) {
            if (countA[i] + countB[i] - same[i] == A.length) {
                return Math.min(countA[i], countB[i]) - same[i];
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: ☕100% efficient ||🎲 Minimum Domino Rotations — Make a Row Uniform! — [`Solution1007_MinimumDominoRotationsForEqualRow_Approach3.java`](./Solution1007_MinimumDominoRotationsForEqualRow_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

To make either the top or bottom row of dominoes uniform, the target value must be present in **every domino** (either on top or bottom). So we test every possible value from 1 to 6 as a candidate and check how many rotations are needed.

---

**⚙️ Approach**

We iterate through all 6 possible domino values (1 to 6) and for each, we try to make every domino show that value either on the top or bottom. For each candidate:
- Count how many rotations are required to make all **top** values equal.
- Count how many rotations are required to make all **bottom** values equal.
- If at any index, neither top nor bottom has the candidate, this number is invalid.

At the end, return the minimum number of rotations across all valid candidates.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$ — We go through all 6 values and for each, scan the dominoes once.
- **Space complexity:** $$O(1)$$ — Only constant space used for counters.

---

---
**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/solutions/6709418/)_

```java
import java.util.*;

public class Solution1007_MinimumDominoRotationsForEqualRow_Approach3 {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int res = Integer.MAX_VALUE;
        for (int val = 1; val <= 6; val++) {
            int topSwaps = 0, bottomSwaps = 0;
            boolean valid = true;
            for (int i = 0; i < tops.length; i++) {
                if (tops[i] != val && bottoms[i] != val) {
                    valid = false;
                    break;
                }
                if (tops[i] != val) topSwaps++;
                if (bottoms[i] != val) bottomSwaps++;
            }
            if (valid)
                res = Math.min(res, Math.min(topSwaps, bottomSwaps));
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1007_MinimumDominoRotationsForEqualRow_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1007_minimum_domino_rotations_for_equal_row/java/Solution1007_MinimumDominoRotationsForEqualRow_Approach1Test.java)
- [`Solution1007_MinimumDominoRotationsForEqualRow_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1007_minimum_domino_rotations_for_equal_row/java/Solution1007_MinimumDominoRotationsForEqualRow_Approach2Test.java)
- [`Solution1007_MinimumDominoRotationsForEqualRow_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1007_minimum_domino_rotations_for_equal_row/java/Solution1007_MinimumDominoRotationsForEqualRow_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
