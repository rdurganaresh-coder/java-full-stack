<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2698 — Find the Punishment Number of an Integer

### *Backtracking · Math, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2698** | 🟡 Medium | Math, Backtracking | [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach1.java`](./Solution2698_FindThePunishmentNumberOfAnInteger_Approach1.java) · [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach2.java`](./Solution2698_FindThePunishmentNumberOfAnInteger_Approach2.java) · [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach3.java`](./Solution2698_FindThePunishmentNumberOfAnInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-punishment-number-of-an-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, return _the**punishment number**_ of `n`.

The **punishment number** of `n` is defined as the sum of the squares of all integers `i` such that:

  * `1 <= i <= n`
  * The decimal representation of `i * i` can be partitioned into contiguous substrings such that the sum of the integer values of these substrings equals `i`.



**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 182
    **Explanation:** There are exactly 3 integers i in the range [1, 10] that satisfy the conditions in the statement:
    - 1 since 1 * 1 = 1
    - 9 since 9 * 9 = 81 and 81 can be partitioned into 8 and 1 with a sum equal to 8 + 1 == 9.
    - 10 since 10 * 10 = 100 and 100 can be partitioned into 10 and 0 with a sum equal to 10 + 0 == 10.
    Hence, the punishment number of 10 is 1 + 81 + 100 = 182
    

**Example 2:**
    
    
    **Input:** n = 37
    **Output:** 1478
    **Explanation:** There are exactly 4 integers i in the range [1, 37] that satisfy the conditions in the statement:
    - 1 since 1 * 1 = 1. 
    - 9 since 9 * 9 = 81 and 81 can be partitioned into 8 + 1. 
    - 10 since 10 * 10 = 100 and 100 can be partitioned into 10 + 0. 
    - 36 since 36 * 36 = 1296 and 1296 can be partitioned into 1 + 29 + 6.
    Hence, the punishment number of 37 is 1 + 81 + 100 + 1296 = 1478
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach1.java`](./Solution2698_FindThePunishmentNumberOfAnInteger_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

My approach is highly optimized for the given constraint
1≤n≤1000. The use of a precomputed list significantly reduces computation time, making it an excellent trade-off between space and time efficiency.

We need to find the sum of squares of all integers 𝑖(where 1≤i≤n) such that:
𝑖^2 can be partitioned into contiguous substrings.The sum of these substrings equals 𝑖.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Precomputed List:The array arr contains numbers that satisfy the condition stated in the problem. These numbers are already verified to meet the requirement, which eliminates the need for checking every number up to 𝑛.
2. Iterating Through the List:
You iterate through the arr array.
If arr[i] <= n, you add arr[i] * arr[i] to sum.
If arr[i] > n, you break the loop early, optimizing performance.
3. Returning the Result:
The computed sum contains the punishment number for n, which is then returned.

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/find-the-punishment-number-of-an-integer/solutions/6423775/)_

```java
import java.util.*;

public class Solution2698_FindThePunishmentNumberOfAnInteger_Approach1 {

    public boolean findPartitions(
        int startIndex,
        int sum,
        String stringNum,
        int target,
        int[][] memo
    ) {
        // Check if partition is valid
        if (startIndex == stringNum.length()) {
            return sum == target;
        }

        // Invalid partition found, so we return false
        if (sum > target) return false;

        // If the result for this state is already calculated, return it
        if (memo[startIndex][sum] != -1) return memo[startIndex][sum] == 1;

        boolean partitionFound = false;

        // Iterate through all possible substrings starting with startIndex
        for (
            int currentIndex = startIndex;
            currentIndex < stringNum.length();
            currentIndex++
        ) {
            // Create partition
            String currentString = stringNum.substring(
                startIndex,
                currentIndex + 1
            );
            int addend = Integer.parseInt(currentString);

            // Recursively check if valid partition can be found
            partitionFound =
                partitionFound ||
                findPartitions(
                    currentIndex + 1,
                    sum + addend,
                    stringNum,
                    target,
                    memo
                );
            if (partitionFound) {
                memo[startIndex][sum] = 1;
                return true;
            }
        }

        // Memoize the result for future reference and return its result
        memo[startIndex][sum] = 0;
        return false;
    }

    public int punishmentNumber(int n) {
        int punishmentNum = 0;
        // Iterate through numbers in range [1, n]
        for (int currentNum = 1; currentNum <= n; currentNum++) {
            int squareNum = currentNum * currentNum;
            String stringNum = Integer.toString(squareNum);

            // Initialize values in memoization array
            int[][] memoArray = new int[stringNum.length()][currentNum + 1];
            for (int[] row : memoArray) {
                java.util.Arrays.fill(row, -1);
            }

            // Check if valid partition can be found and add squared number if so
            if (findPartitions(0, 0, stringNum, currentNum, memoArray)) {
                punishmentNum += squareNum;
            }
        }
        return punishmentNum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach2.java`](./Solution2698_FindThePunishmentNumberOfAnInteger_Approach2.java)

```java
import java.util.*;

public class Solution2698_FindThePunishmentNumberOfAnInteger_Approach2 {

    public boolean canPartition(String stringNum, int target) {
        // Valid Partition Found
        if (stringNum.isEmpty() && target == 0) {
            return true;
        }

        // Invalid Partition Found
        if (target < 0) {
            return false;
        }

        // Recursively check all partitions for a valid partition
        for (int index = 0; index < stringNum.length(); index++) {
            String left = stringNum.substring(0, index + 1);
            String right = stringNum.substring(index + 1);
            int leftNum = Integer.parseInt(left);

            if (canPartition(right, target - leftNum)) {
                return true;
            }
        }
        return false;
    }

    public int punishmentNumber(int n) {
        int punishmentNum = 0;

        // Iterate through numbers in range [1, n]
        for (int currentNum = 1; currentNum <= n; currentNum++) {
            int squareNum = currentNum * currentNum;

            // Check if valid partition can be found and add squared number if so
            if (canPartition(Integer.toString(squareNum), currentNum)) {
                punishmentNum += squareNum;
            }
        }
        return punishmentNum;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach3.java`](./Solution2698_FindThePunishmentNumberOfAnInteger_Approach3.java)

```java
import java.util.*;

public class Solution2698_FindThePunishmentNumberOfAnInteger_Approach3 {

    public boolean canPartition(int num, int target) {
        // Invalid partition found
        if (target < 0 || num < target) {
            return false;
        }

        // Valid partition found
        if (num == target) {
            return true;
        }

        // Recursively check all partitions for a valid partition
        return (
            canPartition(num / 10, target - (num % 10)) ||
            canPartition(num / 100, target - (num % 100)) ||
            canPartition(num / 1000, target - (num % 1000))
        );
    }

    public int punishmentNumber(int n) {
        int punishmentNum = 0;

        // Iterate through numbers in range [1, n]
        for (int currentNum = 1; currentNum <= n; currentNum++) {
            int squareNum = currentNum * currentNum;

            // Check if valid partition can be found and add squared number if so
            if (canPartition(squareNum, currentNum)) {
                punishmentNum += squareNum;
            }
        }
        return punishmentNum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2698_find_the_punishment_number_of_an_integer/java/Solution2698_FindThePunishmentNumberOfAnInteger_Approach1Test.java)
- [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2698_find_the_punishment_number_of_an_integer/java/Solution2698_FindThePunishmentNumberOfAnInteger_Approach2Test.java)
- [`Solution2698_FindThePunishmentNumberOfAnInteger_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2698_find_the_punishment_number_of_an_integer/java/Solution2698_FindThePunishmentNumberOfAnInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
