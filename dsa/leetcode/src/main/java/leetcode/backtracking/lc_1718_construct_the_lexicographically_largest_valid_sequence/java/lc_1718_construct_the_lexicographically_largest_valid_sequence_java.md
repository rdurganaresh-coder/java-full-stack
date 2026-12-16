<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1718 — Construct the Lexicographically Largest Valid Sequence

### *Backtracking · Array, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1718** | 🟡 Medium | Array, Backtracking | [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1.java`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1.java) · [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2.java`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2.java) · [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3.java`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, find a sequence with elements in the range `[1, n]` that satisfies all of the following:

  * The integer `1` occurs once in the sequence.
  * Each integer between `2` and `n` occurs twice in the sequence.
  * For every integer `i` between `2` and `n`, the **distance** between the two occurrences of `i` is exactly `i`.



The **distance** between two numbers on the sequence, `a[i]` and `a[j]`, is the absolute difference of their indices, `|j - i|`.

Return _the**lexicographically largest** sequence_ _. It is guaranteed that under the given constraints, there is always a solution._

A sequence `a` is lexicographically larger than a sequence `b` (of the same length) if in the first position where `a` and `b` differ, sequence `a` has a number greater than the corresponding number in `b`. For example, `[0,1,9,0]` is lexicographically larger than `[0,1,5,6]` because the first position they differ is at the third number, and `9` is greater than `5`.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** [3,1,2,3,2]
    **Explanation:** [2,3,2,1,3] is also a valid sequence, but [3,1,2,3,2] is the lexicographically largest valid sequence.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** [5,3,1,4,3,5,2,4,2]
    

**Constraints:**

  * `1 <= n <= 20`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1.java`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1.java)

```java
import java.util.*;

public class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1 {

    public int[] constructDistancedSequence(int targetNumber) {
        // Initialize the result sequence with size 2*n - 1 filled with 0s
        int[] resultSequence = new int[targetNumber * 2 - 1];

        // Keep track of which numbers are already placed in the sequence
        boolean[] isNumberUsed = new boolean[targetNumber + 1];

        // Start recursive backtracking to construct the sequence
        findLexicographicallyLargestSequence(
            0,
            resultSequence,
            isNumberUsed,
            targetNumber
        );

        return resultSequence;
    }

    // Recursive function to generate the desired sequence
    private boolean findLexicographicallyLargestSequence(
        int currentIndex,
        int[] resultSequence,
        boolean[] isNumberUsed,
        int targetNumber
    ) {
        // If we have filled all positions, return true indicating success
        if (currentIndex == resultSequence.length) {
            return true;
        }

        // If the current position is already filled, move to the next index
        if (resultSequence[currentIndex] != 0) {
            return findLexicographicallyLargestSequence(
                currentIndex + 1,
                resultSequence,
                isNumberUsed,
                targetNumber
            );
        }

        // Attempt to place numbers from targetNumber to 1 for a
        // lexicographically largest result
        for (
            int numberToPlace = targetNumber;
            numberToPlace >= 1;
            numberToPlace--
        ) {
            if (isNumberUsed[numberToPlace]) continue;

            isNumberUsed[numberToPlace] = true;
            resultSequence[currentIndex] = numberToPlace;

            // If placing number 1, move to the next index directly
            if (numberToPlace == 1) {
                if (
                    findLexicographicallyLargestSequence(
                        currentIndex + 1,
                        resultSequence,
                        isNumberUsed,
                        targetNumber
                    )
                ) {
                    return true;
                }
            }
            // Place larger numbers at two positions if valid
            else if (
                currentIndex + numberToPlace < resultSequence.length &&
                resultSequence[currentIndex + numberToPlace] == 0
            ) {
                resultSequence[currentIndex + numberToPlace] = numberToPlace;

                if (
                    findLexicographicallyLargestSequence(
                        currentIndex + 1,
                        resultSequence,
                        isNumberUsed,
                        targetNumber
                    )
                ) {
                    return true;
                }

                // Undo the placement for backtracking
                resultSequence[currentIndex + numberToPlace] = 0;
            }

            // Undo current placement and mark the number as unused
            resultSequence[currentIndex] = 0;
            isNumberUsed[numberToPlace] = false;
        }

        return false;
    }
}
```

### 💡 Approach 2: Beats 100% | 🔥Lexicographically Largest Sequence with Backtracking 💡 | Explanation & Code — [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2.java`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2.java)

#### 📝 Explanation

**Youtube**

---

**🚀 **Lexicographically Largest Sequence with Backtracking 💡 | Explanation & Code**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Given an integer `n`, construct a sequence of size `2 * n - 1` that satisfies the following:
1️⃣ The number `1` occurs exactly once.
2️⃣ Each number from `2` to `n` occurs twice.
3️⃣ The two occurrences of a number `i` must be placed exactly `i` indices apart.

Our goal is to generate the lexicographically largest valid sequence.

---

**Example**

**Input**

**Output**

**Explanation**

Two possible valid sequences are `[3,1,2,3,2]` and `[2,3,2,1,3]`. Since `3` appears earlier in `[3,1,2,3,2]`, it is lexicographically larger.

---

**📝 Approach**

We will use **Backtracking** to try all valid placements for each number from `n` to `1`.

1️⃣ **Backtracking:** Recursively attempt to place numbers and backtrack if invalid.
2️⃣ **Used Array:** Track placed numbers to avoid duplication.
3️⃣ **Lexicographical Priority:** Place larger numbers first for the largest sequence.

---

**🚀 Code Implementations**

**🟡 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python Solution**

---

**🔵 JavaScript Solution**

---

**⚡ Complexity**

- **Time Complexity:** `O(n!)` due to backtracking.
- **Space Complexity:** `O(n)` for the result and `used` arrays.

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/solutions/6427658/)_

```java
import java.util.*;

public class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2 {
    public int[] constructDistancedSequence(int n) {
        int[] result = new int[2 * n - 1];
        boolean[] used = new boolean[n + 1];
        backtrack(result, used, n, 0);
        return result;
    }
    private boolean backtrack(int[] result, boolean[] used, int n, int index){
        while(index < result.length && result[index] != 0){
            index++;
        }
        if(index == result.length){
            return true;
        }
        for(int i = n; i >= 1; i--){
            if(used[i]) continue;

            if(i == 1){
                result[index] = 1;
                used[1] = true;
                if(backtrack(result, used, n, index + 1)) return true;
                result[index] = 0;
                used[1] = false;
            }
            else{
                if(index + i < result.length && result[index + i] == 0){
                    result[index] = i;
                    result[index + i] = i;
                    used[i] = true;
                    if(backtrack(result, used, n, index + 1)) return true;
                    result[index] = 0;
                    result[index + i] = 0;
                    used[i] = false;
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 | O(n!) | ✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3.java`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3.java)

#### 📝 Explanation

----

----

**Intuition**

The problem requires constructing the **lexicographically largest** sequence using numbers from `1` to `n`, ensuring that:
1. Each number `x > 1` appears exactly twice, separated by `x` distance.
2. `1` appears once.
3. The sequence should be the largest possible in lexicographical order.

**Key Observations**

- We should **place the largest available number first** to maintain lexicographical order.
- Use **backtracking** with pruning to efficiently search for a valid sequence.

---

**Approach**

1. **Backtracking with pruning:**
   - Start placing numbers from `n` down to `1`.
   - If a number `x > 1` is placed at index `i`, its second occurrence must be at `i + x`.
   - If `x = 1`, place it only once.
   - If a number is already used, skip it.

2. **Optimizations:**
   - **Early termination:** If a solution is found, return immediately.
   - **Pruning:** Skip invalid placements to reduce search space.

---

**Complexity Analysis**

- **Time Complexity:**
  - **O(n!) in the worst case** (since we are generating permutations).
  - Pruning makes it much faster than brute-force.

- **Space Complexity:**
  - **O(n)** for recursion stack and `used` array.

---

---

**Summary**

| Language  | Time Complexity | Space Complexity |
|-----------|----------------|----------------|
| **Dart**  | **O(n!)** | **O(n)** |
| **Java**  | **O(n!)** | **O(n)** |
| **Python** | **O(n!)** | **O(n)** |
| **C++**   | **O(n!)** | **O(n)** |
| **JavaScript** | **O(n!)** | **O(n)** |

By implementing **backtracking with pruning**, we efficiently generate the lexicographically largest valid sequence. 🚀

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/solutions/6428874/)_

```java
import java.util.*;

public class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3 {
    private int[] res;

    public int[] constructDistancedSequence(int n) {
        res = null;
        int[] arr = new int[2 * n - 1];
        boolean[] used = new boolean[n + 1];
        backtrack(n, 0, arr, used);
        return res;
    }

    private boolean backtrack(int n, int l, int[] arr, boolean[] used) {
        if (l == arr.length) {
            res = arr.clone();
            return true;
        }

        if (arr[l] != 0) return backtrack(n, l + 1, arr, used); // Skip occupied

        for (int num = n; num >= 1; num--) {
            if (used[num]) continue;

            int r = (num == 1) ? l : l + num;
            if (r < arr.length && arr[r] == 0) {
                arr[l] = num;
                arr[r] = num;
                used[num] = true;

                if (backtrack(n, l + 1, arr, used)) return true;

                arr[l] = 0;
                arr[r] = 0;
                used[num] = false;
            }
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/java/Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1Test.java)
- [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/java/Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2Test.java)
- [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/java/Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
