<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #552 — Student Attendance Record II

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#552** | 🔴 Hard | Dynamic Programming | [`Solution0552_StudentAttendanceRecordIi_Approach1.java`](./Solution0552_StudentAttendanceRecordIi_Approach1.java) · [`Solution0552_StudentAttendanceRecordIi_Approach2.java`](./Solution0552_StudentAttendanceRecordIi_Approach2.java) · [`Solution0552_StudentAttendanceRecordIi_Approach3.java`](./Solution0552_StudentAttendanceRecordIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/student-attendance-record-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An attendance record for a student can be represented as a string where each character signifies whether the student was absent, late, or present on that day. The record only contains the following three characters:

  * `'A'`: Absent.
  * `'L'`: Late.
  * `'P'`: Present.



Any student is eligible for an attendance award if they meet **both** of the following criteria:

  * The student was absent (`'A'`) for **strictly** fewer than 2 days **total**.
  * The student was **never** late (`'L'`) for 3 or more **consecutive** days.



Given an integer `n`, return _the**number** of possible attendance records of length_ `n` _that make a student eligible for an attendance award. The answer may be very large, so return it**modulo** _`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 8
    **Explanation:** There are 8 records with length 2 that are eligible for an award:
    "PP", "AP", "PA", "LP", "PL", "AL", "LA", "LL"
    Only "AA" is not eligible because there are 2 absences (there need to be fewer than 2).
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** n = 10101
    **Output:** 183236316
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0552_StudentAttendanceRecordIi_Approach1.java`](./Solution0552_StudentAttendanceRecordIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Let `f[i][j][k]` denote the # of valid sequences of length `i` where:
1) There can be at most `j` A's in the entire sequence.
2) There can be at most `k` **trailing** L's.

We give the recurrence in the following code, which should be self-explanatory, and the final answer is `f[n][1][2]`.

The runtime of this solution is clearly O(n), using linear space (which can be easily optimized to O(1) though). Now, let's see how to further improve the runtime.

In fact, if we treat `f[i][][]` and `f[i-1][][]` as two vectors, we can represent the recurrence of `f[i][j][k]` as follows:

Let `A` be the matrix above, then `f[n][][] = A^n * f[0][][]`, where `f[0][][] = [1 1 1 1 1 1]`. The point of this approach is that we can compute `A^n` using [exponentiating by squaring](https://en.wikipedia.org/wiki/Exponentiation_by_squaring) (thanks to @StefanPochmann for the name correction), which will take O(6^3 * log n) = O(log n) time. Therefore, the runtime improves to O(log n), which suffices to handle the case for much larger `n`, say 10^18.
***Update:*** The final answer is `f[n][1][2]`, which involves multiplying the last row of `A^n` and the column vector `[1 1 1 1 1 1]`. Interestingly, it is also equal to `A^(n+1)[5][2]` as the third column of `A` is just that vector. Credit to @StefanPochmann.

Java Code:

_Explanation source: [original post](https://leetcode.com/problems/student-attendance-record-ii/solutions/101633/)_

```java
import java.util.*;

public class Solution0552_StudentAttendanceRecordIi_Approach1 {

    private final int MOD = 1000000007;
    // Cache to store sub-problem results.
    private int[][][] memo;

    // Recursive function to return the count of combinations of length 'n' eligible for the award.
    private int eligibleCombinations(
        int n,
        int totalAbsences,
        int consecutiveLates
    ) {
        // If the combination has become not eligible for the award,
        // then we will not count any combinations that can be made using it.
        if (totalAbsences >= 2 || consecutiveLates >= 3) {
            return 0;
        }
        // If we have generated a combination of length 'n' we will count it.
        if (n == 0) {
            return 1;
        }
        // If we have already seen this sub-problem earlier, we return the stored result.
        if (memo[n][totalAbsences][consecutiveLates] != -1) {
            return memo[n][totalAbsences][consecutiveLates];
        }

        int count = 0;
        // We choose 'P' for the current position.
        count = eligibleCombinations(n - 1, totalAbsences, 0) % MOD;
        // We choose 'A' for the current position.
        count = (count + eligibleCombinations(n - 1, totalAbsences + 1, 0)) %
        MOD;
        // We choose 'L' for the current position.
        count = (count +
            eligibleCombinations(n - 1, totalAbsences, consecutiveLates + 1)) %
        MOD;

        // Return and store the current sub-problem result in the cache.
        return memo[n][totalAbsences][consecutiveLates] = count;
    }

    public int checkRecord(int n) {
        // Initialize the cache.
        memo = new int[n + 1][2][3];
        for (int[][] array2D : memo) {
            for (int[] array1D : array2D) {
                Arrays.fill(array1D, -1);
            }
        }
        // Return count of combinations of length 'n' eligible for the award.
        return eligibleCombinations(n, 0, 0);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0552_StudentAttendanceRecordIi_Approach2.java`](./Solution0552_StudentAttendanceRecordIi_Approach2.java)

```java
import java.util.*;

public class Solution0552_StudentAttendanceRecordIi_Approach2 {

    public int checkRecord(int n) {
        int MOD = 1000000007;
        // Cache to store sub-problem results.
        int[][][] dp = new int[n + 1][2][3];

        // Base case: there is 1 string of length 0 with zero 'A' and zero 'L'.
        dp[0][0][0] = 1;

        // Iterate on smaller sub-problems and use the current smaller sub-problem
        // to generate results for bigger sub-problems.
        for (int len = 0; len < n; ++len) {
            for (int totalAbsences = 0; totalAbsences <= 1; ++totalAbsences) {
                for (
                    int consecutiveLates = 0;
                    consecutiveLates <= 2;
                    ++consecutiveLates
                ) {
                    // Store the count when 'P' is chosen.
                    dp[len + 1][totalAbsences][0] = (dp[len +
                            1][totalAbsences][0] +
                        dp[len][totalAbsences][consecutiveLates]) %
                    MOD;
                    // Store the count when 'A' is chosen.
                    if (totalAbsences < 1) {
                        dp[len + 1][totalAbsences + 1][0] = (dp[len +
                                1][totalAbsences + 1][0] +
                            dp[len][totalAbsences][consecutiveLates]) %
                        MOD;
                    }
                    // Store the count when 'L' is chosen.
                    if (consecutiveLates < 2) {
                        dp[len + 1][totalAbsences][consecutiveLates + 1] =
                            (dp[len + 1][totalAbsences][consecutiveLates + 1] +
                                dp[len][totalAbsences][consecutiveLates]) %
                            MOD;
                    }
                }
            }
        }

        // Sum up the counts for all combinations of length 'n' with different absent and late counts.
        int count = 0;
        for (int totalAbsences = 0; totalAbsences <= 1; ++totalAbsences) {
            for (
                int consecutiveLates = 0;
                consecutiveLates <= 2;
                ++consecutiveLates
            ) {
                count = (count + dp[n][totalAbsences][consecutiveLates]) % MOD;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0552_StudentAttendanceRecordIi_Approach3.java`](./Solution0552_StudentAttendanceRecordIi_Approach3.java)

```java
import java.util.*;

public class Solution0552_StudentAttendanceRecordIi_Approach3 {

    public int checkRecord(int n) {
        int MOD = 1000000007;
        // Cache to store current sub-problem results.
        int[][] dpCurrState = new int[2][3];
        // Cache to store next sub-problem results.
        int[][] dpNextState = new int[2][3];

        // Base case: there is 1 string of length 0 with zero 'A' and zero 'L'.
        dpCurrState[0][0] = 1;

        // Iterate on smaller sub-problems and use the current smaller sub-problem
        // to generate results for bigger sub-problems.
        for (int len = 0; len < n; ++len) {
            for (int totalAbsences = 0; totalAbsences <= 1; ++totalAbsences) {
                for (
                    int consecutiveLates = 0;
                    consecutiveLates <= 2;
                    ++consecutiveLates
                ) {
                    // Store the count when 'P' is chosen.
                    dpNextState[totalAbsences][0] =
                        (dpNextState[totalAbsences][0] +
                            dpCurrState[totalAbsences][consecutiveLates]) %
                        MOD;
                    // Store the count when 'A' is chosen.
                    if (totalAbsences < 1) {
                        dpNextState[totalAbsences + 1][0] =
                            (dpNextState[totalAbsences + 1][0] +
                                dpCurrState[totalAbsences][consecutiveLates]) %
                            MOD;
                    }
                    // Store the count when 'L' is chosen.
                    if (consecutiveLates < 2) {
                        dpNextState[totalAbsences][consecutiveLates + 1] =
                            (dpNextState[totalAbsences][consecutiveLates + 1] +
                                dpCurrState[totalAbsences][consecutiveLates]) %
                            MOD;
                    }
                }
            }

            // Next state sub-problems will become current state sub-problems in the next iteration.
            System.arraycopy(
                dpNextState,
                0,
                dpCurrState,
                0,
                dpCurrState.length
            );
            // Next state sub-problem results will reset to zero.
            dpNextState = new int[2][3];
        }

        // Sum up the counts for all combinations of length 'n' with different absent and late counts.
        int count = 0;
        for (int totalAbsences = 0; totalAbsences <= 1; ++totalAbsences) {
            for (
                int consecutiveLates = 0;
                consecutiveLates <= 2;
                ++consecutiveLates
            ) {
                count = (count + dpCurrState[totalAbsences][consecutiveLates]) %
                MOD;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0552_StudentAttendanceRecordIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0552_student_attendance_record_ii/java/Solution0552_StudentAttendanceRecordIi_Approach1Test.java)
- [`Solution0552_StudentAttendanceRecordIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0552_student_attendance_record_ii/java/Solution0552_StudentAttendanceRecordIi_Approach2Test.java)
- [`Solution0552_StudentAttendanceRecordIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0552_student_attendance_record_ii/java/Solution0552_StudentAttendanceRecordIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
